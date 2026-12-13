# Roblox implementation plan and acceptance criteria

## Product defaults

- World model: a shared Roblox server with one private, bounded datacenter plot per player. This gives tycoon-style ownership while allowing players to see one another. Keep the plot allocator replaceable so a shared-facility mode can be added later.
- Character layer: Roblox player avatars and Roblox NPC rigs. Do not extract original character bodies, skeletons, or animation assets.
- Authority: all money, construction validation, cable graph state, simulation, progression, incidents and saving are server-authoritative. Clients send intents and render previews/UI.
- Simulation: fixed-step server simulation at a configurable interval; do not run one Heartbeat connection per device. Aggregate demand by plot and graph component.
- Data: use versioned DataStore records with schema migration, bounded retry/backoff, autosave and BindToClose flush. Persist stable IDs and coordinates, never Instances.

## System architecture

| Module | Server responsibility | Client responsibility | Acceptance test |
|---|---|---|---|
| PlotService | Allocate/release plot, owner and bounds | Plot labels and ownership visuals | Two players receive isolated plots; neither can edit the other's plot |
| BuildingCatalog | Load validated definitions from `BUILD_CATALOG.json`-derived ModuleScript | Build-menu display metadata | All 17 known IDs load; null values remain explicitly unknown/configurable |
| BuildingService | Validate placement, grid, rotation, collision, purchase, move, sell and upgrade | Ghost preview, rotate, confirm/cancel | Reject out-of-bounds, overlap, invalid tier and unaffordable placement |
| SocketService | Define typed sockets and compatibility | Socket highlights | Incompatible service types cannot connect |
| CableService | Typed graph, route validation, length, capacity and distribution | Route preview, waypoint editing, cable visuals | Reject occupied sockets, invalid cells, excessive length and overloaded routes |
| PowerService | Source generation, line delivery, splitters, UPS and overload | Power-flow overlays and device panel | Unpowered racks stop; overload reduces downstream output |
| CoolingService | Heat demand, air/water supply, water demand, filters and coolant quality | Cooling overlay and temperatures | Rack throttles when cooling demand exceeds delivered cooling |
| NetworkService | Reachability, switch fan-out, interference and outages | Network overlay | Disconnected rack stops; adjacent power/network routing increases configured risk |
| RackService | Rack tier, slots, blades, running state and output | Rack panel and hardware inventory | Rack runs only with required power, cooling and network |
| StorageService | Capacity, drives, controller and RAID behavior | Storage capacity UI | Storage rack adds capacity only when required parts and services are present |
| ComputeService | Projects, training, token throughput and model selection | Project progress and model lab UI | Output is deterministic for identical inputs and server tick sequence |
| EconomyService | Income, operating cost, loans, product hype and ledger | HUD, income/expense charts | Ledger sums reconcile with balance change for a simulated minute |
| ContractService | Offers, expiry, assignment, SLA, payout and reputation | Contract board | Expiry, penalty and reputation changes follow configured rules |
| ResearchService | Research points, unlocks and AGI stages | Research tree | Locked definitions cannot be purchased before prerequisites |
| StaffService | Hiring, roles, wages and automation | Staff panel | Staff output and wages are applied once per simulation tick |
| IncidentService | Failure rolls, alerts, repairs and spare parts | Alert panel and repair prompts | Failures pause affected capacity; repair restores it |
| SaveService | Versioned serialization, migration, retries and ownership checks | Loading/saving status | Rejoin restores plot, structures, graph, economy and progression without duplicate purchases |

## Shared data contracts

Every building definition should contain:

`Id`, `DisplayName`, `Category`, `Footprint`, `RotationSteps`, `Price`, `UnlockLevel`, `Prerequisites`, `UpgradeTo`, `Sockets`, `Capacity`, `Demand`, `OperatingCost`, `FailureProfile`, `PlacementRules`, `Description`, `EvidenceSource`, `Confidence`.

Every placed building should persist:

`InstanceId`, `DefinitionId`, `OwnerUserId`, `GridX`, `GridZ`, `Rotation`, `Tier`, `Enabled`, `InstalledParts`, `Condition`, `CustomState`.

Every cable should persist:

`CableId`, `CableType`, `SourceInstanceId`, `SourceSocketId`, `TargetInstanceId`, `TargetSocketId`, `Waypoints`, `Length`, `IsConnected`, `Condition`.

Every plot save should include:

`SchemaVersion`, `OwnerUserId`, `Cash`, `Tokens`, `CompanyLevel`, `Experience`, `Research`, `Buildings`, `Cables`, `Models`, `Products`, `Contracts`, `Staff`, `MarketState`, `TutorialState`, `LedgerSummary`, `LastSavedAt`.

## Simulation contracts

- Run infrastructure in dependency order: sources → distribution graph → delivered power → heat/cooling demand → network reachability → rack throttling → compute output → revenue/cost ledger → incidents.
- Treat all numeric values absent from the evidence as configuration parameters. Keep evidence-backed values separate from Roblox balance tuning.
- Known equations: water demand for described water-fed coolers = heat kW × 0.5 L/min; SLA shortfall penalty = contract pay × 0.02 × missed SLA points; mining net = coin value/min − allocated power cost − allocated cooling cost.
- Product revenue, user growth, temperature response, failure probability, staff output and overload curves are not known. Do not claim parity until measured.
- Store money in integer minor units; avoid floating-point currency drift. Use fixed precision for power, heat, flow and token rates.

## Multiplayer and security

- Every remote validates player ownership, plot bounds, distance, rate limit, definition ID, funds and state transition on the server.
- Never accept client-supplied price, capacity, output, income, ownership or cable validity.
- Keep plot state partitioned by UserId. Cross-player trading is disabled in the first release.
- Replicate compact state deltas; do not replicate per-tick internal simulation state if it can be derived locally for display.
- Add server-side caps for buildings, cable segments, staff and active contracts per plot.

## Delivery milestones

1. **Graybox foundation:** plot allocation, grid placement, save schema and a small set of placeholder equipment.
2. **Infrastructure:** sockets, cable graph, power, cooling, network and rack running conditions.
3. **Tycoon loop:** compute output, token storage, products, cash flow, contracts, progression and research.
4. **Operations:** failures, repairs, staff, automation and tutorial.
5. **Presentation:** Roblox avatars/NPCs, equipment models, HUD, management panels, placement previews, sound and effects.
6. **Hardening:** multiplayer abuse tests, persistence failure tests, load tests, balance tuning and release analytics.

## Required test scenarios

- Player A cannot place, move, sell, cable or inspect private state on Player B's plot.
- Rack with missing power, cooling or network does not produce compute output.
- Two sources combined by a valid combiner can feed downstream loads; disconnected/overloaded edges behave correctly.
- Junction fan-out never exceeds three rack outputs; power distributor variants expose the documented 3/5/8 output counts.
- Water demand follows the 0.5 L/min per kW evidence rule for the applicable cooler type.
- Adjacent power and network cables apply the configured interference risk without guaranteeing failure.
- UPS bridges only eligible outages and consumes battery condition over time.
- SLA penalty arithmetic is tested at 0, 1 and multiple missed points; unknown rounding/caps remain configurable.
- One simulated minute reconciles opening balance + income − expenses = closing balance.
- Save/load round-trip restores all persistent state; malformed/old schema migrates or safely recovers without wiping newer data.
- Load test with configured maximum plot buildings/cables stays within server CPU and memory budgets.

## Open evidence gates

- Extract serialized values from the build catalog and 17 definitions through authorized asset access, or measure each item in the game's build menu.
- Record grid spacing, footprint, rotation, socket offsets and max cable length by type/tier.
- Measure power generation, line capacities, cooling curves, rack output, device cost and failure rates in a populated session.
- Capture real in-game panels for every buildable and every service type. Steam images are references, not proof of demo defaults.
- Confirm exact persistence behavior with multiple saves and a rejoin test.

## Default decision

Use **one owned plot per player in a shared server** for the first Roblox release. It matches the familiar tycoon loop, avoids shared-state griefing and allows social visibility. A shared datacenter can be a later game mode without changing the underlying building/cable simulation modules.
