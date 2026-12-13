# Targeted decompilation run — 2026-12-12

## Active job

A second Ghidra headless analysis was started against the already-imported Shipping executable using Ghidra 12.1.3:

- Project: `C:\Users\gio\dc_tycoon_ghidra\DataCenterTycoon`
- Executable: `AITycoonDemo-Win64-Shipping.exe`
- Analysis timeout: 3,600 seconds (increased from the earlier 600-second attempt)
- CPU limit: 4 workers
- Post-analysis script: `ghidra_scripts/ExportGameFunctions.java`
- Output target: `DECOMPILED_SAMPLES.c`
- Process ID at launch: 36480 (Java)

At the latest checkpoint, Java PID 36480 remained active and the Ghidra application log still reports the missing matching PDB. No completed decompilation output has been written yet; the post-script runs only after the analysis stage completes. The analysis has been left running rather than interrupted. A `jcmd` thread/heap inspection showed the main thread actively executing `FindNoReturnFunctionsAnalyzer.detectNoReturn` inside Ghidra's analysis scheduler. Heap usage was approximately 610 MB of 1.7 GB committed, so the observed delay is analyzer CPU work rather than heap exhaustion. The log also reports several malformed embedded PNG/GIF candidates as data-type errors; they have not stopped the process.

## Export strategy

The post-script scans defined data for game-domain strings (e.g. `DatacenterCard`, `ContractsCard`, cooling fields, AI-platform and contract terms), plus actual embedded cable/routing/build identifiers such as `CableTool_Tick`, `CableTool_Commit`, `CableRoute_PlanAutoRoute`, `CableWallPass_Tick`, `CoolingFactor`, and `BuildRackGrid`. It finds code references to those data items, selects containing non-thunk functions, and asks Ghidra's decompiler for up to 30 C-like pseudocode bodies. The output is approximate decompiler output, not recovered original C++ source. Function names shown only in runtime profiler telemetry (for example `Infrastructure_Simulate`) are not assumed to be strings in the executable.

## Validation still required

- Confirm the analysis process exits successfully.
- Confirm the Java post-script compiles and runs.
- Confirm `DECOMPILED_SAMPLES.c` exists and contains emitted functions.
- Inspect each selected function and distinguish gameplay functions from generic Unreal Engine/runtime code.
- If full analysis again times out, use the partially analyzed database or a narrower, explicitly scoped function-selection pass rather than describing the whole executable as decompiled.
- If the no-return analyzer consumes the full timeout, run a fresh targeted pass with that expensive analyzer disabled and preserve the same evidence-driven string-reference export; do not discard or overwrite the current project until its outcome is recorded.

## Updated checkpoint — 2026-12-13 02:15 UTC

PID 36480 is still active after approximately 2,442 seconds. A fresh `jcmd Thread.print` shows the main thread RUNNABLE inside `FindNoReturnFunctionsAnalyzer.repairDamagedLocations` (line 189), called from `added` and `HeadlessAnalyzer.analyzeProgram`. This is still the no-return analyzer stage; it has not reached the post-analysis export. The Ghidra log's last write was 21:05:34 local, and no `DECOMPILED_SAMPLES.c` exists. A pre-analysis script, `ghidra_scripts/DisableSlowNoReturn.java`, has been prepared in both the project script folder and the user's Ghidra script folder. It detects and disables any registered analysis option whose key contains `non-return` or `noreturn`; it has not yet been run. The current analysis project/process is being preserved until the 3,600-second timeout or successful completion. If it times out, the next run will use a separate project and this pre-script so the current database is not overwritten.

## Updated checkpoint — 2026-12-13 02:30 UTC

The original PID 36480 remains active (about 3,190 CPU seconds and 1.79 GB working set at the latest check). The separate fast-run PID 37304 also remains active (about 632 CPU seconds and 1.02 GB working set). The fast run imported the correct x64 PE executable into the separate `DataCenterTycoon_Fast` project, but its pre-script did not load: Ghidra reported that `DisableSlowNoReturn` could not be found as a compiled script class. The script compilation pass also reported Java source errors for the two export scripts (including a UTF-8 BOM in `ExportGameFunctionsFast.java`). The fast run therefore continued with default analysis options; the intended no-return analyzer disablement is not confirmed. Neither `DECOMPILED_SAMPLES.c` nor `DECOMPILED_SAMPLES_FAST.c` exists at this checkpoint. Do not treat either process as a successful decompilation; inspect its completion/timeout and correct script compilation before another attempt. The main analysis remains preserved and neither process was terminated.

## Updated checkpoint — 2026-12-13 02:45 UTC

- Original PID 36480 has now elapsed about 3,972 seconds, exceeding its configured 3,600-second per-file timeout. Its main thread is parked in `DecompilerSwitchAnalyzer.runDecompilerAnalysis`; the project remains on disk and no `DECOMPILED_SAMPLES.c` exists. The process has been left running for now, but it has not delivered a post-script export.
- Fast PID 37304 has elapsed about 1,281 seconds. Its main thread is still actively disassembling in `EntryPointAnalyzer.doDisassembly`; its log has not advanced since 21:28:14 local. No `DECOMPILED_SAMPLES_FAST.c` exists. It was launched before the helper-script fixes, so its pre-script failure remains in effect for that run.
- Corrected the exporter API usage: Ghidra's `ReferenceManager.getReferencesTo()` returns a `ReferenceIterator`, not a `Reference[]`. Removed the UTF-8 BOM and made all Java script classes extend the imported `GhidraScript` type. Compiled `DisableSlowNoReturn.java`, `InspectAnalysisOptions.java`, `ExportGameFunctions.java`, and `ExportGameFunctionsFast.java` successfully with JDK 21 against the installed Ghidra JARs (`javac_exit=0`).
- Added `DisableSlowAnalyzers.java` to turn off three expensive analyzer enablement options if present: `Non-Returning Functions - Discovered`, `Decompiler Switch Analysis`, and `Disassemble Entry Points`. `javap` confirms the exact analyzer names; the script is intended for a fresh run. A small standalone Ghidra runtime smoke test was attempted but stopped during PE import processing before scripts ran; Java compilation is verified, Ghidra script-manager execution is not yet verified.
- Installed `uex` 0.1.0 and its Oodle/zlib-ng natives. The UE5.8 probe returned `needs_aes` for the main all-zero GUID and locked both main archives; no key was tried or guessed. See `PACKAGE_ANALYSIS.md`.

Next decompilation pass should use a new project and the corrected `DisableSlowAnalyzers.java` pre-script, then inspect its printed option matches before trusting any speedup. Do not overwrite either existing project. The exporter should only be called successful after a non-empty output file is inspected.

## Updated checkpoint — 2026-12-13 02:47 UTC

- Stopped original PID 36480 after its 3,972-second run remained parked in `DecompilerSwitchAnalyzer.runDecompilerAnalysis` with no export. Its original project directory is preserved; no output file was produced.
- Fast PID 37304 remains active in its separate project. At the latest sample it was still in `EntryPointAnalyzer.doDisassembly` after roughly 1,500 CPU seconds. It predates the corrected scripts and has no output yet.
- Started a third, isolated analysis: PID 25220, project `DataCenterTycoon_Quick`, with `DisableSlowAnalyzers.java` as pre-script and `InspectAnalysisOptions.java` plus `ExportGameFunctionsQuick.java` as post-scripts. It is currently in PE loader `markAsFunction`, before the pre-script; analyzer options have not yet been confirmed. Output is isolated to `DECOMPILED_SAMPLES_QUICK.c`.
- Expanded static target matching to include `CableLayout_Tick`, `CableLayout_UpdateLayout`, `CableRoute_BuildGeometry`, `CableRoute_BuildTube`, `CableRoute_TickComponent`, `CableTool_PlanAndShowPreview`, and additional cable interaction methods. Added `FUNCTION_TARGETS.md` to separate static identifiers from runtime profiler labels.
- All six local Java scripts (slow-analyzer helper, no-return helper, option inspector, and three exporters) now compile successfully against the installed Ghidra JARs with JDK 21 (`javac_exit=0`). This validates Java API signatures; the Ghidra script manager has not yet executed the helper on the game program.

## Updated checkpoint — 2026-12-13 02:58 UTC

- PID 37304 is still active in `EntryPointAnalyzer.doDisassembly`; elapsed about 2,213 seconds and CPU about 2,371 seconds at the latest sample. It is the older fast run and still has its original pre-script class-load failure. No `DECOMPILED_SAMPLES_FAST.c` exists.
- PID 25220 is still active in `HeadlessAnalyzer.analyzeProgram`; elapsed about 860 seconds and CPU about 1,078 seconds at the latest sample. Its `DisableSlowAnalyzers.java` pre-script did execute. It disabled `Disassemble Entry Points`, `Non-Returning Functions - Discovered`, and `Decompiler Switch Analysis`, but attempted to set some numeric analyzer options to boolean false and logged conversion errors. The boolean disablements are logged; the numeric options were not changed. No `DECOMPILED_SAMPLES_QUICK.c` exists yet.
- The quick-run log shows PE import completion and entry into analysis, but no post-script execution or analysis completion. Keep the project intact and re-check before concluding.
- Added `BUILD_CATALOG.md`, `CONSTRUCTION_AND_CABLES.md`, and `GAMEPLAY_UI_REFERENCES.md`. The build catalog now indexes all 17 build-data asset names and other equipment concepts evidenced by help/reflection strings. Cable rules now include the Steam reference sample showing 16.4/20.0 m, 145.5 kW capacity, 66.2 kW in use and 2/5 connection indicator. UI references index placement, rack panel, Agent Ops, cable tool, repair, workbench and mainframe screenshots.
- Expanded formula evidence with the product hype/update behavior, AI platform recurring token income, generator/cooler base-plus-per-kW operating cost and mining net-income relationship. Unknown curves and allocations remain explicitly unset.
- The main asset package remains inaccessible to the current UEX probe (`needs_aes`). No body/character asset extraction will be pursued for the Roblox port; Roblox characters will be used instead.
- Corrected `DisableSlowAnalyzers.java` after this run so future passes change only exact boolean analyzer-enable options and no longer try to write `false` into numeric timeout/threshold fields. The corrected script compiled successfully with JDK 21 (`-proc:none`); the already-running quick process uses the earlier pre-script version.

## Updated checkpoint — 2026-12-13 03:00 UTC

- Fast PID 37304 passed its configured 1,800-second analysis timeout. Ghidra reports `Disassemble Entry Points` consumed about 1,833 seconds and then invoked `ExportGameFunctionsFast.java`. The exporter is now actively running at line 33 while iterating defined data and references. `DECOMPILED_SAMPLES_FAST.c` has been created but remains 0 bytes because the script's `PrintWriter` has not been closed/flushed; this is not yet a completed export.
- Quick PID 25220 remains in `HeadlessAnalyzer.analyzeProgram` after about 917 seconds elapsed and about 1,121 process CPU seconds. It has not reached its post-scripts. The log still has no `InspectAnalysisOptions` or `ExportGameFunctionsQuick` execution.
- Both Java processes are still active and their project databases are preserved. Do not stop them while the fast exporter is working. Inspect the output only after the process finishes or the file grows and is flushed.

## Updated checkpoint — 2026-12-13 03:07 UTC

- Fast PID 37304 has now completed. Ghidra's `ExportGameFunctionsFast.java` post-script ran successfully, but it found **319,357** functions and **zero** defined-data references to the target game strings, so it emitted **zero** pseudocode functions. `DECOMPILED_SAMPLES_FAST.c` is a 320-byte metadata-only report, not a source-code recovery.
- Ran `ExportGameFunctionsMemory.java` against the saved fast project with `-noanalysis`. It found 60 occurrences of the selected strings in `.rdata`/`.data`, but the existing project contains zero references to those addresses and therefore zero candidate functions. This confirms the fast timed-out analysis did not build useful cross-references; it is not evidence the strings are unreferenced in the original program.
- Added `ExportGameFunctionsRIP.java`, which scans executable blocks for x64 RIP-relative `LEA`/`MOV` references to the located game strings, then validates/disassembles candidate call sites and decompiles containing functions. The script compiles with JDK 21 and is currently running against the saved fast project. Its output currently contains only the header; no result is claimed yet.
- Quick PID 25220 remains in its isolated analysis pass; at the latest sample it had about 1,509 process CPU seconds and 1.3 GB working set. It has not yet reached the post-scripts.
- Removed the previously tracked `ghidra_fast_analysis.log` from the Git index while retaining the local log; `.gitignore` now prevents the volatile analysis log from being re-added.

## Updated checkpoint — 2026-12-13 03:08 UTC

- The RIP-relative fallback completed. It located 60 game-string targets and 132 raw x64 RIP-relative `LEA`/`MOV` opcode patterns in executable blocks, but none validated as a reference to the target strings after disassembly. Result: 0 candidate functions and 0 pseudocode. The 132 count is a raw-pattern count, not 132 verified code references.
- `DECOMPILED_SAMPLES_MEMORY.c` and `DECOMPILED_SAMPLES_RIP.c` are local diagnostic reports only and are now ignored by Git. Neither contains gameplay pseudocode.
- Quick PID 25220 remains active in its isolated analysis; the latest process sample was about 1,546 CPU seconds and 1.27 GB working set. Its post-scripts have not run.
- The current evidence-led gameplay port specification is therefore based on embedded help strings, the sanitized save schema, runtime profiler labels, asset-path names and official Steam reference screenshots—not recovered C++/Blueprint source.
