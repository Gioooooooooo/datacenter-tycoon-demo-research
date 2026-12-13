# Remaining evidence gaps and exact collection plan

## Status legend

- **Recovered:** supported by executable strings, a save schema, runtime telemetry or a clearly legible screenshot.
- **Partially recovered:** a concept or one operating point is known, but the full definition/curve is not.
- **Blocked:** source payload or a populated live session is required.
- **Roblox decision:** a deliberate implementation choice, not a claim about the original game.

## Build catalog field coverage

The machine-readable `BUILD_CATALOG.json` contains all 17 verified definition paths. The following values are still blocked for every definition unless otherwise noted:

| Field | Status | Collection method |
|---|---|---|
| Display name / category | Partial | Build-menu card and details panel for each item |
| Price / sell refund | Blocked | Record purchase and sell prompt; test upgrade/refund separately |
| Footprint / grid size | Blocked | Place preview against visible grid and record occupied cells |
| Rotation increments | Partial | Construction prompt exposes R/T rotate; measure snapped orientation count |
| Unlock level / prerequisites | Blocked | Record locked card tooltip and unlock tree state |
| Upgrade target / cost | Partial | Rack T1→T5 path named; record each tier transition and cost |
| Power generation / demand | Partial | Generator/transformer examples exist; capture each device panel under load |
| Cooling capacity / flow | Partial | CDU and immersion examples exist; capture all cooler tiers and water quality requirements |
| Network throughput | Blocked | Capture switch/hub panels and test multiple downstream racks |
| Socket types / offsets | Partial | Socket mesh paths and service types known; inspect actual connection points |
| Cable length / capacity | Partial | One 20 m / 145.5 kW cable sample; repeat for each type and tier |
| Failure profile / repair parts | Partial | Fuse replacement example; record each incident type, part and downtime |
| Model geometry / materials | Blocked | Authorized asset export or recreate from Steam visual reference |

## Numeric simulation coverage

| System | Recovered | Still required |
|---|---|---|
| Power | Transformer sample: HV→MV 96.3/900 kW at 99%; MV→LV 94.4/600 kW at 98%; source/strip/junction topology | Generator output, per-line limits, transformer loss curve, overload slowdown curve, power cost rates and billing interval |
| Cooling | 0.5 L/min per kW for described water-fed coolers; CDU 90 kW/45 L/min; immersion 600 kW/300 L/min; T4 filtered water, T5 softened water, mainframes pure water; CDUs/chillers need water + drain; buffer tank bridges CDU failure | Thermal balance, ambient temperature, air cooling curves, cooler efficiency, water-quality thresholds/penalties, pipe limits, buffer capacity and failure thresholds |
| Network | Switch fan-out, power-line interference and outage concept | Bandwidth, switch capacities, base loss probability, interference modifier and recovery timing |
| Compute | Model fields, blade roles, example rack output, project progress fields | Per-part throughput, role multipliers, rack tier multipliers, utilization and aggregation curves |
| Economy | Ledger buckets, SLA penalty, segment modifiers, operating-cost structure, product hype behavior | Price tables, base wages, power/cooling rates, tax/interest, hype curve, customer growth/churn and cost allocation |
| Mining | Net = coin value − allocated power − allocated cooling; three example coin cards | Hash/output formula, coin quantity, per-coin volatility, difficulty and cost allocation |
| Incidents | Incident update profiler, fuse repair, UPS wear | Failure probability, condition thresholds, repair duration, spares, outage penalty and cascading failures |
| Progression | 12 company levels, reputation stars, research/AGI stages | XP curve, exact unlock levels, research costs and staff productivity |
| Automation | Bot hubs, machine assignment, blade swaps, supply runs, coolant-valve operations and ops-manager rules | Hub capacity, drone count/speed, spare stock quantities, technician wages and automation priority |

## Save-data coverage

The game-created UE5.8 GVAS save schema is recovered at the top-level property/tag level. It identifies `DCTSaveInfo`, `DCTSaveData`, finance history, AI models, mail, players, item stacks, staff, market, cloud, AGI, guide and tutorial fields. Remaining work is to validate populated arrays and round-trip behavior using multiple legitimate saves, while continuing to omit names, balances, message bodies, outfits and raw payloads from the repository.

## UI and visual reference coverage

- 23 Steam reference images are retained and indexed. Screens 00–22 now have individual screen descriptions.
- Workbench GPU item cards are transcribed in `HARDWARE_PART_CATALOG.json`: GTX 1080, RTX 4070, RTX 4090, A100 and H100 with displayed throughput, memory and price. CPU/RAM catalog data remains incomplete.
- Several progression screens expose exact example readouts for rack output/power, project allocation, AI platform capacity/demand, mining margin and transformer operating points.
- These are full-game/Steam references and may not match the installed demo's unlocks or default balance.
- No valid live Unreal frame has been captured. `PrintWindow` returned false for the game's 1280×800 window. The official screenshots must remain clearly labelled external references.
- Original humanoid/mascot bodies are explicitly excluded; Roblox player/NPC rigs are the replacement.

## Live-session collection procedure

When the demo can be interacted with and a real frame can be captured, collect these observations in order:

1. Open the build menu and record every visible card, price, lock requirement and category.
2. For each of the 17 verified definitions, record the placement ghost's footprint, rotation, sockets, price and placement restrictions.
3. Place one rack, one generator, one cooling source and one network switch. Capture each detail panel before and after connections.
4. Add one cable of each service type; record endpoints, length, capacity, lane, socket type and rejection message.
5. Increase rack demand until power and cooling are overloaded; record output, temperature, delivered kW, water flow and operating cost at each step.
6. Run the facility for one company minute with a known configuration; reconcile the finance ledger and balance delta.
7. Trigger or wait for one incident per device family; record failure state, repair interaction, parts consumed and downtime.
8. Complete a contract and one product launch/update; record payout timing, SLA, reputation, hype and recurring income.
9. Save, exit, relaunch and load. Verify buildings, cables, installed parts, models, finance history, tutorial and progression.

## Access blockers

- The main PAK/IoStore packages require authorized key material to mount with the current UE5.8 asset tooling. Do not guess keys, bypass encryption or publish secrets. An official modding/export path or user-provided lawful asset export would unblock exact DataAsset fields and meshes.
- Native pseudocode remains unavailable: no matching PDB; Ghidra's fast pass and string-reference fallbacks found no confirmed game-specific call sites. A separate Ghidra pass is active in constant propagation but has not completed.
- Without an interactive populated session, numeric observations cannot be collected reliably from the running game. The current observed save/world was nearly empty (one thing, zero cables).

## Roblox defaults selected to avoid blocking development

- One owned plot per player in a shared server; social visibility, isolated edit rights.
- Roblox avatars and NPC rigs; no original character body extraction.
- Server-authoritative construction, cable graph, economy, simulation and saves.
- Unknown original values stay null in canonical evidence data; Roblox tuning values belong in a separate balance configuration and must be labelled estimates.
