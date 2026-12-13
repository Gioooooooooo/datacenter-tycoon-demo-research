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
| `steam_06.jpg` | Diesel generator repair interaction | Open service hatch, fuse replacement task, broken status, move/sell/repair prompts and a displayed +$1,000 sell quote |
| `steam_07.jpg` | Mixed-tier rack row | Rack-mounted status panels expose throughput, power, memory and throttling indicators |
| `steam_08.jpg` | Cable service infrastructure | Separate coloured service lines, rack sockets, distribution units and raised cable-tray lanes |
| `steam_09.jpg` | Facility overview / floor plan | Work areas, server rows, cable infrastructure, cooling equipment and character workstations |
| `steam_10.jpg` | Server workbench | Chassis/role/parts/build progression, CPU/GPU/RAM slots, five GPU options with throughput/memory/prices and output/power/balance summary |
| `steam_11.jpg` | Mainframe blade bay | Two T6 mainframes, eight numbered blade bays, blade role/status, insert/pull interaction and cooling equipment nearby |
| `steam_12.jpg` | Staff workstation area | Multiple staffed desk stations, per-desk monitors and visible service cabling; humanoid/mascot art is out of scope |
| `steam_13.jpg` | Electrical and cooling equipment | Transformer, cooling units, pipe runs and rack status displays in one service area |
| `steam_14.jpg` | Large facility overview | Multiple rack families, storage towers, cooling equipment, overhead cable tray, floor cable routing and equipment zones |
| `steam_15.jpg` | Rack close-up | Repeated rack faces with status displays and equipment-only modelling reference |
| `steam_16.jpg` | Agent Ops overview dashboard | Net income, token storage/rate, idle racks, compute utilization, attention alerts and links to business/development panels |
| `steam_17.jpg` | High-voltage transformer area | HV→MV transformer readout: 96.3/900 kW and 99% efficiency, safety floor markings and product notification; character models are not required |
| `steam_18.jpg` | Projects management panel | Project queue, progress, time remaining, rack allocation, auto-staffing, rush toggle, model and average-price summary |
| `steam_19.jpg` | Transformer / distribution equipment | MV→LV transformer display: 94.4/600 kW and 98% efficiency |
| `steam_20.jpg` | AI platform and marketing panel | Revenue, served tokens/s, stability, users, capacity/demand, developers, marketing staff, campaigns, reach and cost |
| `steam_21.jpg` | Datacenter aisle | Repeated rack banks, overhead service trays, floor cable/pipe runs and aisle spacing |
| `steam_22.jpg` | Mining dashboard | Per-coin price charts, assigned rack counts, after-power margin, wallet, sell percentage and rack-level mining output |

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
- AI pod placement (`steam_00.jpg`): placement ghost, grid overlay, LMB place, R/T rotate, RMB done; displayed AI pod price $75,000. This is a screenshot-state price, not a verified demo default.
- Generator repair (`steam_06.jpg`): Diesel Generator is Broken; repair task says to swap the blown fuse. Context controls include move, hold-to-sell and repair; the sell quote reads +$1,000.
- Rack row (`steam_07.jpg`): panels show individual token throughput, power, memory and throttling/loop indicators. Two visible T5 examples show 82.5/275.0 tok/s and 3,200/3,500 W with a 30% throttle marker.
- Early Agent Ops (`steam_02.jpg`): net +$214/min, 2k tokens with +6/s, compute 6/6, and a Garage Startup tutorial task at 3/13.
- Advanced Agent Ops (`steam_05.jpg`): net +$22,637/min, 389.2k tokens with +3.8k/s, compute 3,850/3.8k, a balance readout and project-progress row.
- Generator repair (`steam_07.jpg`): broken Diesel Generator status, move/sell controls, and a contextual repair task instructing the player to replace a blown fuse.
- Workbench (`steam_10.jpg`): chassis/role/parts/build steps, output 4.7 tok/s, 1.0 kW, and five visible GPU options with token-rate/memory specs and prices.
- Agent Ops overview (`steam_16.jpg`): net +$51,029/min, 2.7M/10M tokens at +12.2k/s, 0/33 idle racks, compute 13,169/13.2k tok/s, two updates ready (88%), and mining start prompt at $10,000. High-progression reference state only.
- Projects (`steam_18.jpg`): speed 13,040/13k tok/s, tokens 1.2M/10M at +12.1k/s, 1 idle rack of 33, 4/16 projects, selected product at 69% with 0:58 remaining, 16/16 racks assigned, auto-staffing enabled, rush disabled, and model/average-price summary.
- Transformer (`steam_17.jpg`): HV→MV shows 96.3/900 kW at 99% efficiency. MV→LV examples (`steam_13.jpg` and `steam_19.jpg`) show 94.4/600 kW at 98% efficiency. These are operating-point examples, not full efficiency curves.
- AI platform (`steam_20.jpg`): $24,392/min revenue, 928 tokens/s served, 100% stability, 106,334 users, 1,200 tok/s capacity against 1,063 tok/s demand, and 9% of production. Marketing shows one staff member, organic +107/min, a large influencer campaign at +44,651 and $7,000 campaign start cost.
- Mining (`steam_22.jpg`): $1,311,856/min revenue, 72/72 racks, +$1,310,285/min margin and $419,537 wallet. Three coin cards each allocate 24 racks and display after-power margins; progression-state examples only.
- Workbench GPU options (`steam_10.jpg`): GTX 1080 — 3.0 tok/s, 8 GB, $400; RTX 4070 — 6.0 tok/s, 16 GB, $1,200; RTX 4090 — 14.0 tok/s, 32 GB, $3,500; A100 — 28.0 tok/s, 64 GB, $9,000; H100 — 55.0 tok/s, 128 GB, $22,000. The panel shows output 4.7 tok/s, power 1.0 kW and a five-slot blade workbench. Values are visible item-card examples, not necessarily the installed demo's exact balance.
- Mainframes (`steam_11.jpg`): two T6 mainframes display 2,484.0 and 1,863.0 tok/s; each shows eight numbered bays. A healthy Compute Blade S is being inserted into bay 7. These are example populated mainframe states.

These are UI layout and formatting references from different progression states, not a coherent save snapshot. Do not use them as default balance values or as proof that all shown devices are in the demo's starter build. Some values describe aggregate player state, not individual device specifications.

## Character art decision

The port will use Roblox player/NPC characters for people/mascots. The reference images are useful only as UI/layout and facility-equipment guidance. No Unreal character body, skeletal mesh, animation or player avatar asset needs to be extracted for the Roblox version.

## Important visual distinction

The game has two visual layers: (1) facility equipment and cable/cooling infrastructure, which the port still needs to model or source; and (2) humanoid/mascot characters, which will be replaced with Roblox characters. Do not spend extraction effort on character bodies. Preserve the gameplay-facing equipment panels and data instead.
