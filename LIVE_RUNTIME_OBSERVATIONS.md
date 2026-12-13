# Live runtime observations — 2026-12-12

## Evidence source

The installed demo was running during this inspection. Windows reported:

- Process: `AITycoonDemo-Win64-Shipping.exe` (PID 2720 at inspection)
- Window title: `DataCenter Tycoon`
- Process state: responding
- Observed working set: approximately 769 MB (varies over time)
- Local Unreal user data: `%LOCALAPPDATA%\AITycoon\Saved\`

The game window could not be captured independently through the available desktop capture path; the attempted desktop image showed the ChatGPT desktop rather than game pixels. No such image is presented as a game screenshot.

## Live telemetry log

The game-created file `%LOCALAPPDATA%\AITycoon\Saved\Logs\DCTHitches.log` contains structured runtime records. The inspected session header reports:

- Product/build label: `DataCenter Tycoon 1.0.0 Shipping demo`
- CPU: 12th Gen Intel Core i5-1235U (12 logical cores)
- GPU: Intel Iris Xe Graphics
- Display: 1280×800
- Frame cap: 60 FPS
- Hitch threshold: 120 ms

The session first appeared in `L_MainMenu`, with location actor `BP_DCT_Location_Garage_C_1`, level 0, and `solo` then `host` mode. The same running process subsequently transitioned through `L_Transition` into the playable `L_StarterDatacenter` map, with location actor `BP_DCT_Location_Garage_C_0` and level 1. In the latest inspected sample, the world reported `1 things` and `0 cables`. This confirms that a playable map was entered; it does not yet establish a populated build or complete simulation loop. A recorded input action was `CableEdit.Deselect`. Startup synchronously loaded `/Game/DCT/Maps/L_MainMenu`, `/Game/DCT/Input/IMC_Default`, and later `/Game/DCT/Data/DA_DCT_BuildCatalog` among other assets.

The playable-map telemetry exposes concrete instrumented function labels and timings:

- `Infrastructure_Simulate` — 3.2 ms in the map-transition sample.
- `Infrastructure_UpdateIncidents` — 0.6 ms in that sample.
- `Save_SaveNow` — 5.0 ms; `Save_WriteSlotBytes` — 2.1 ms; `Save_SaveGameToMemory` — 1.9 ms; `Save_CaptureWorld` — 0.8 ms during the same save/hitch sample.
- `CableTool_Tick` and `CableTool_ComputeAim` appear in later cable-tool coverage samples.
- `CableWallPass_Tick` appears during the transition.

These are observed profiling labels, not decompiled bodies. They provide high-value names for targeted native function selection.

The log contains hitch samples over 120 ms in both the menu and initial playable map. The transition sample is dominated by map loading, garbage collection, and save capture; it is not a representative steady-state performance benchmark.

## First playable save snapshot

The game wrote an Unreal `GVAS` save with class `/Script/AITycoon.DCTSaveGame` and engine marker `++UE5+Release-5.8`. The serialized property names expose a useful schema: `Money`, `Finance`, `ElapsedSeconds`, `XPMarks`, `Models`, `TutorialChainStep`, `Players`, `ParcelTray`, `Staff`, `Policy`, `Market`, `Cloud`, `Agi`, `Guide`, and `BuiltDefinitions`. The saved model list includes `OpenLlama Clone 8B` with an `Allround` focus. `BuiltDefinitions` includes `DA_Build_ParcelStation`. The tutorial log records `Welcome` opening and advancing from step 0 to step 1. Personal player-name data and the save payload itself are deliberately not copied into this repository.

The save was subsequently parsed with the UE5.8 property-tag layout. Its root has `Version`, `Info` (`DCTSaveInfo`), and `Data` (`DCTSaveData`). `DCTFinanceSaveData.History` is an array of per-minute records with separate product, investor bonus, sales, power, cooling, hardware, construction, location, other, platform, marketing, supplies, staff, mining, and cloud buckets. `DCTAIModel` records include quality, speed, viral, flop, benchmark, fine-tune and training-token fields. The schema is documented separately in `SAVE_SCHEMA.md`; no player-name, mail-body, or saved numeric values were exported.

## User-facing settings recovered from the live profile

`%LOCALAPPDATA%\AITycoon\Saved\Config\Windows\GameUserSettings.ini` identifies the Unreal settings class as `/Script/AITycoon.DCTUserSettings` and exposes these setting groups:

- Audio: master, music, effects, interface, ambience, and voice volume.
- Input: mouse/gamepad sensitivity, invert-Y options, sprint toggle, hold/tap preference, key overrides, and gamepad aim assist.
- View: field of view, view bobbing, and interface scale.
- HUD/accessibility: key hints, label density, cable points, subtitle size/background, color-vision mode, and line symbols.
- Guidance: tutorial guide, tutorial panel collapse, hints, and AI voice.
- AI information display: important-only and off toggles.
- Graphics: resolution, quality groups, VSync, dynamic resolution, and frame-rate limit.

The observed profile has tutorial guidance and hints enabled, full HUD labels, AI voice enabled, FOV 90, interface scale 1.0, and a 60 FPS cap. These are this machine's current settings, not necessarily the game's defaults.

## What this proves — and what it does not

| Target | Result | Confidence |
|---|---|---|
| Live executable launch | Confirmed responding process and game-created runtime log | High |
| Main-menu to playable-map transition | `L_MainMenu` → `L_Transition` → `L_StarterDatacenter`, level 1 | High |
| Playable world state | One thing, zero cables in latest inspected sample | High for that sample |
| Instrumented simulation/save/cable functions | `Infrastructure_Simulate`, `Infrastructure_UpdateIncidents`, `Save_*`, `CableTool_*`, `CableWallPass_Tick` | High for labels/timing; behavior not yet decompiled |
| Input/action naming | `CableEdit.Deselect` observed | High for the label; low for its full behavior |
| HUD/settings surface | Concrete serialized setting names and values | High |
| Save schema | GVAS property names, model entry, tutorial state and build-definition name | High for serialized names; partial value decoding |
| Active construction/cabling loop | Playable map entered; no cables yet and only one thing recorded | Partially established |
| Simulation formulas/balancing | No numeric gameplay samples yet | Not established |
| Full UI layout and interaction flow | Settings names only; no validated game-frame capture | Not established |
| 3D asset inventory | Map path observed, but no asset payload enumerated | Not established |

## Next live-session capture needed

The next useful sample should capture a populated playable state: place a rack/device, connect a cable, open a management panel, and advance simulation time. The telemetry log should then reveal increased world/cable counts, more action labels, and exposed simulation counters. A genuine game-window screenshot is still needed to document the visual UI and object appearance.

No save data, account identifiers, crash-report identifiers, or proprietary asset payloads are copied into this repository.

### Later background-session sample (2026-12-13 02:09–02:15 UTC)

The same process remained in `L_StarterDatacenter`, level 1, with `1 things` and `0 cables`. New background-marked hitch records ranged from 123 ms to 207 ms total frame time; the associated GPU timings ranged roughly 50–154 ms. Several records were also unmarked but still exceeded the configured 120 ms hitch threshold. These are sparse hitch-triggered samples, not a continuous frame-time trace, and the game was in a background state for many of them; they should not be treated as a controlled performance benchmark. No new player action or constructed object was recorded in this interval.

### Later background-session sample (2026-12-13 02:27–02:28 UTC)

Additional records still show `L_StarterDatacenter`, level 1, `1 things`, and `0 cables`. Hitch-triggered samples include 121–200 ms total frame times, with GPU timings varying substantially. One instrumented coverage sample names `Infrastructure_GetDeviceAlerts` at approximately 1.5 ms. The profiler label is evidence that an alert-query path ran; it does not establish alert rules or device-failure behavior. No construction or cable-edit action is recorded in this interval.

### Extended background-session sample (2026-12-13 03:55–04:06 UTC)

The running demo was re-checked without sending input or changing the save. The game remained responsive in `L_StarterDatacenter`, level 1, host mode. The hitch log continued to report `1 things` and `0 cables`; no recorded input actions appeared in the inspected interval. This remains an unpopulated session, so it cannot yield device or economy formulas.

New profiler coverage labels found in this log interval:

- `Infrastructure_DropOverstretchedCables` — observed in a coverage sample alongside `Infrastructure_Simulate` (approximately 0.5 ms and 1.0 ms respectively in that sample). The name establishes an instrumented path for dropping overstretched cables, but not the length threshold, cable selection policy, or whether it is a periodic cleanup pass.
- `CableTool_UpdateHover` — present in the full log's profiler-label inventory. This adds a hover-update path to the cable interaction target list; it does not establish its selection or highlighting behavior.
- `CableTool_Tick` and `Infrastructure_Simulate` continue to appear in sparse samples, with recorded examples around 0.5–1.0 ms. These are hitch-triggered coverage timings, not average per-frame costs.

The inspected log's profiler-label inventory now includes `CableTool_ComputeAim`, `CableTool_Tick`, `CableTool_UpdateHover`, `CableWallPass_Tick`, `Infrastructure_DropOverstretchedCables`, `Infrastructure_GetDeviceAlerts`, `Infrastructure_Simulate`, `Infrastructure_UpdateIncidents`, and the `Save_*` functions listed above. A later save file exists in the local SaveGames folder, but its timestamp and size alone do not establish new gameplay state; its contents were not copied or disclosed here.

The interval contains many background-marked hitch samples around 120–337 ms, with occasional higher grouped samples reported by the logger. Because the application was backgrounded and the logger records only threshold-triggered events, these values are not a controlled performance benchmark and must not be used as simulation tick rates or normal frame-time averages.
