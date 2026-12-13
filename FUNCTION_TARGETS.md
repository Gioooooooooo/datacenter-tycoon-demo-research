# Native function-target candidates

The following names were recovered as embedded strings in the Shipping executable. They are high-value Ghidra search targets, but a string is not proof that a function body with exactly that name exists. Runtime profiler labels and static string identifiers are kept separate.

## Cable layout and routing — static embedded identifiers

- `CableLayout_Tick`
- `CableLayout_UpdateLayout`
- `CableRoute_BuildGeometry`
- `CableRoute_BuildTube`
- `CableRoute_PlanAutoRoute`
- `CableRoute_PlanManualRoute`
- `CableRoute_FindCellPath`
- `CableRoute_TickComponent`

## Cable interaction — static embedded identifiers

- `CableTool_Tick`
- `CableTool_Commit`
- `CableTool_ComputeAim`
- `CableTool_PlanAndShowPreview`
- `CableTool_UpdateCandidates`
- `CableTool_UpdateDrag`
- `CableTool_UpdateDragReach`
- `CableTool_UpdateHighlight`
- `CableTool_UpdateHover`
- `CableTool_UpdatePending`
- `CableTool_UpdateSelection`
- `CableTool_UpdateVisuals`
- `CableWallPass_Tick`

## Infrastructure/build/economy — static embedded identifiers

- `CoolingFactor`
- `CoolingLimiter`
- `BuildRackGrid`
- `BuildGenerator`
- `ServerUpgradeBuildable`
- `TokenOverflowPrice`
- `UpdateFlopRevenueLoss`
- `ResearchPoints`
- `UpdateReadyRevenueShare`
- `GetRevenuePerMinute`
- `GetRevenuePerSecond`
- `FastFixRevenueSeconds`
- `GigRevenueSeconds`
- `MaxRevenueShare`
- `CoolingFailureEffect`
- `CoolingCapacityKW`
- `CoolingDemandKW`
- `CoolingSupplyKW`
- `CoolingCostPerSecond`
- `BufferCapacity`

## Runtime profiler labels (observed in the live game log)

- `Infrastructure_Simulate`
- `Infrastructure_UpdateIncidents`
- `Infrastructure_GetDeviceAlerts`
- `Infrastructure_DropOverstretchedCables`
- `CableTool_Tick`
- `CableTool_ComputeAim`
- `CableTool_UpdateHover`
- `CableWallPass_Tick`
- `Save_SaveNow`
- `Save_WriteSlotBytes`
- `Save_SaveGameToMemory`
- `Save_CaptureWorld`

Profiler labels establish that instrumented code paths ran and sometimes provide timing. They are not assumed to be literal native symbol names. For example, `Infrastructure_Simulate` has not been found as an embedded static identifier and must be located through call sites or nearby strings.

## Decompilation selection strategy

The exporter scans defined data for the static string candidates, follows references into containing functions, excludes thunks, and asks Ghidra for C-like output. It currently selects up to 80 referenced functions and emits up to 30 bodies per run. Selection quality must be checked manually: references can lead to UI/localization or generic wrapper code rather than the gameplay implementation.
