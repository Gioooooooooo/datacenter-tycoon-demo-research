# Gameplay UI and visual reference catalog

## Provenance

The images in `Screenshots/Steam_Reference/` are Steam reference screenshots, not captures taken from the currently running demo. They are useful for visual layout and text evidence, but may show a later/full build or a different progression state. Do not treat their balances, equipment stats or unlocked content as demo defaults. The game process itself has been observed running in `L_StarterDatacenter`, but no valid live game-frame capture has been obtained yet.

## Reference screens indexed

| File | Visible screen / content | UI and gameplay evidence |
|---|---|---|
| `steam_00.jpg` | Facility placement view | Build preview ghost, grid, price, rotate/place/done controls; top HUD for progression, tokens, income and balance |
| `steam_01.jpg` | Rack detail / hardware panel | Rack tier/status, output tokens/s, power, balance, mode, group, slot count, hardware list and per-part purchase prices |
| `steam_02.jpg` | Garage / Agent Ops view | Tutorial task counter, Agent Ops board, project progress, tokens, compute, balance, rack panels and character/NPC placement |
| `steam_03.jpg` | Rack placement view | Rack equipment silhouettes, transparent placement preview, placement price and grid hint |
| `steam_04.jpg` | Power cable tool | Selected cable length, capacity, load, connection count and cable manipulation controls |
| `steam_05.jpg` | Agent Ops monitor close-up | Net income/min, token rate, compute utilization, balance, projects in development and progress |
| `steam_06.jpg` | Large datacenter overview | Equipment categories, dense cable routing, cooling plant, generators and facility zones |
| `steam_07.jpg` | Generator repair interaction | Generator service hatch, fuse replacement tutorial, broken status, move/sell/repair prompts |
| `steam_08.jpg` | Rack row and cable infrastructure | Cable shelf lanes, rack connections and service routing |
| `steam_09.jpg` | Facility overview / floor plan | Work areas, server rows, cable infrastructure, cooling equipment and character workstations |
| `steam_10.jpg` | Server workbench | Chassis/role/parts/build progression, CPU/GPU/RAM slots, part prices and output/power/balance summary |
| `steam_11.jpg` | Mainframe blade bay | Eight blade slots, blade role/status, insert/pull interaction, mainframe tier and cooling equipment nearby |
| `steam_12.jpg`–`steam_22.jpg` | Additional Steam screenshots | Retained in the repository for later screen-by-screen cataloguing; no detailed transcription asserted here |

## UI patterns to reproduce in Roblox

- Persistent top HUD: company level/name, token inventory/rate, net income per minute, cash balance and time/pause state.
- Contextual interaction prompt: selected object/action, price, key/mouse hints, current route/load or repair instruction.
- Equipment panel: status, power, cooling, network, output, balance, operating mode, group and hardware slots.
- Management monitor: income, token throughput, compute, project progress and active products/projects.
- Construction workflow: translucent placement ghost, grid, rotation and confirm/cancel controls.
- Workbench wizard: chassis → role → parts → build, with a slot-by-slot compatibility/purchase list.
- Tutorial panel: numbered task, progress fraction and action prompt.
- Incident panel: failed machine status and a step-by-step repair instruction.

## Visible example values (reference-state only)

- Rack detail (`steam_01.jpg`): T5 / Running, output 154 with a displayed `+19 tok/s`, power 2,006 W with `+450 W`, 8/10 hardware slots, Projects mode and RackPilot group. The panel also exposes the rack's current balance and a scrollable hardware list.
- Early Agent Ops (`steam_02.jpg`): net +$214/min, 2k tokens with +6/s, compute 6/6, and a Garage Startup tutorial task at 3/13.
- Advanced Agent Ops (`steam_05.jpg`): net +$22,637/min, 389.2k tokens with +3.8k/s, compute 3,850/3.8k, a balance readout and project-progress row.
- Generator repair (`steam_07.jpg`): broken Diesel Generator status, move/sell controls, and a contextual repair task instructing the player to replace a blown fuse.
- Workbench (`steam_10.jpg`): chassis/role/parts/build steps, output 4.7 tok/s, 1.0 kW, and five visible GPU options with token-rate/memory specs and prices.

These are UI layout and formatting references from different progression states, not a coherent save snapshot. Do not use them as default balance values or as proof that all shown devices are in the demo's starter build.

## Character art decision

The port will use Roblox player/NPC characters for people/mascots. The reference images are useful only as UI/layout and facility-equipment guidance. No Unreal character body, skeletal mesh, animation or player avatar asset needs to be extracted for the Roblox version.

## Important visual distinction

The game has two visual layers: (1) facility equipment and cable/cooling infrastructure, which the port still needs to model or source; and (2) humanoid/mascot characters, which will be replaced with Roblox characters. Do not spend extraction effort on character bodies. Preserve the gameplay-facing equipment panels and data instead.
