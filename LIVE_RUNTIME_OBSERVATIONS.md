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

The observed records show the game in `L_MainMenu`, with location actor `BP_DCT_Location_Garage_C_1`, level 0, and initially `solo` then `host` mode. At the inspected points, the world reported `0 things` and `0 cables`; no placed equipment or cabling was observed. A recorded action was `CableEdit.Deselect`. Startup synchronously loaded `/Game/DCT/Maps/L_MainMenu` and `/Game/DCT/Input/IMC_Default` among other assets. These are runtime observations, not proof of the full playable simulation.

The log contains hitch samples over 120 ms while the main menu was active. Some samples identify game, render, and GPU timings; the samples are not representative of a populated data center and should not be used as gameplay performance benchmarks.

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
| Main-menu map and garage location actor | Explicit identifiers in runtime log | High |
| Input/action naming | `CableEdit.Deselect` observed once | High for the label; low for its full behavior |
| HUD/settings surface | Concrete serialized setting names and values | High |
| Active construction loop | Not observed; log reports zero things and zero cables | Not established |
| Simulation formulas/balancing | No numeric gameplay samples yet | Not established |
| Full UI layout and interaction flow | Settings names only; no validated game-frame capture | Not established |
| 3D asset inventory | Map path observed, but no asset payload enumerated | Not established |

## Next live-session capture needed

The next useful sample must be taken after entering an actual playable location and performing ordinary gameplay actions: place a rack/device, connect a cable, open a management panel, and advance simulation time. The telemetry log should then reveal non-zero world/cable counts, map/location changes, action labels, and any exposed simulation counters. A genuine game-window screenshot is still needed to document the visual UI and object appearance.

No save data, account identifiers, crash-report identifiers, or proprietary asset payloads are copied into this repository.
