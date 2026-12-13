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
