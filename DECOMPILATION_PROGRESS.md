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

At the latest checkpoint on 2026-12-12 21:04 local time, Java PID 36480 remained active, using approximately 0.8 GB of working memory and accumulating CPU time. The Ghidra application log still reports the missing matching PDB. No completed decompilation output has been written yet; the post-script runs only after the analysis stage completes. The analysis has been left running rather than interrupted.

## Export strategy

The post-script scans defined data for game-domain strings (e.g. `DatacenterCard`, `ContractsCard`, cooling fields, AI-platform and contract terms), plus function labels observed in live profiling (`Infrastructure_Simulate`, `CableTool_Tick`, `CableWallPass_Tick`, and save routines). It finds code references to those data items, selects containing non-thunk functions, and asks Ghidra's decompiler for up to 30 C-like pseudocode bodies. The output is approximate decompiler output, not recovered original C++ source. The script was updated before the post-analysis script stage to include the newly observed live function labels.

## Validation still required

- Confirm the analysis process exits successfully.
- Confirm the Java post-script compiles and runs.
- Confirm `DECOMPILED_SAMPLES.c` exists and contains emitted functions.
- Inspect each selected function and distinguish gameplay functions from generic Unreal Engine/runtime code.
- If full analysis again times out, use the partially analyzed database or a narrower, explicitly scoped function-selection pass rather than describing the whole executable as decompiled.
