# Roblox port requirements — evidence-led baseline

This document separates confirmed game rules from missing values. It is a porting specification, not a claim that the original source code has been recovered.

## Confirmed systems and rules from embedded game text

### Infrastructure graph

- A rack operates only when switched on and supplied with power, air/cooling, and network connectivity.
- A generator or air handler has one output; a distributor can feed multiple racks.
- A junction feeds up to three racks. Power strips split one feed into 3, 5, or 8 outputs.
- Every strip/junction has a kW carrying limit. Loads above the limit slow downstream racks; upgrades increase the limit.
- A network cable routed immediately beside a power cable causes interference and more frequent network loss.
- Network switches provide fan-out for network connections.
- A UPS between generator and racks bridges a generator breakdown using its battery; bridged use wears the battery.
- A power combiner joins two generator sources.
- Cable routing supports power, air/cooling, network and water/drain-like service lines. Exact topology and routing costs remain to be measured.

### Cooling and water

- Cooling is a delivered service with capacity and load; insufficient cooling slows rack operation.
- A clogged air filter reduces cooling and rack speed.
- A cooling tower increases the water main's available supply.
- A CDU example is rated 90 kW and 45 L/min in a sealed loop.
- An immersion-tank example is rated 600 kW and 300 L/min.
- A further liquid-rack cooling-stage example is 35 kW and 17.5 L/min shared by downstream liquid racks.
- A water softener supports automatic coolant changes for CDUs; some liquid-cooled equipment needs water and drain lines.
- A coolant/water-related service network is distinct from ordinary power/network connections.

### Storage and compute hardware

- Built-in token storage is 200,000; storage racks add capacity.
- A storage rack requires a controller, power supply, drives, power, and network to add capacity.
- A RAID controller can keep a storage rack online when a drive fails.
- A mainframe holds eight blades and requires its own power line and network connection.
- Mainframes count as two racks for projects (the value can vary by context according to another string).
- Blades have roles including Compute, Inference, Mining, and Storage; using a blade in the wrong role reduces output.
- Mainframe inference blades enable enterprise cloud contracts.

### Economy, products and market

- Generators and coolers incur a base fee plus a per-kW delivered cost while supplying a running rack.
- Distributors, hubs, and solar panels are described as free to operate.
- Products pay a launch-day amount, then recurring revenue fades with hype; updates restore revenue.
- The AI platform charges per token each minute and its revenue does not fade with product hype.
- Cloud rentals pay per minute while racks run, plus a completion bonus for meeting promised availability.
- Contract offers arrive every few minutes and expire after 2–5 minutes; competitors may take them first.
- SLA shortfall penalty is 2% of contract pay per missed SLA point. Fulfilment raises reputation; breaches/cancellations lower it.
- Reputation is represented as 1–5 stars; research contracts unlock from 2 stars and hot spares from 3 stars.
- One market day equals 24 company minutes. Events change cloud pay, AI demand, and coin prices.
- Coin-price events can cause a 40% drop followed by gradual recovery.
- Loan repayment occurs each minute and takes at most half of revenue; pausing company time pauses repayment.
- The game's save ledger separates per-minute totals into products, investor bonus, sales, power, cooling, hardware, construction, location, other, platform, marketing, supplies, staff, mining, and cloud. This is a confirmed accounting schema, not proof of the calculation behind each bucket.
- Product launches/updates pay an upfront amount plus a recurring component that fades over a hype duration; loyal customers remain longer than launch hype. An update's impact rises as hype decays and reaches 100% when hype is fully gone. The exact curve and displayed thresholds are runtime parameters.
- Mining UI defines net mining income as coin value per minute less the rack's allocated power and cooling costs. Cost allocation is not recovered.
- Generator/cooler running costs are a base fee plus a per-kW-delivered charge, only while supplying a running rack. Distributors, hubs and solar panels are described as free to operate.

### Progression and staffing

- Company progression has 12 levels.
- Working researchers generate research points per second; these also contribute to Project AGI.
- Model Lab training can be up to 2× faster; fine-tuning can raise the best own model's quality by up to 15%.
- Saved AI model records track `Quality`, `Speed`, `Viral`, `Flop`, `Benchmark`, `FineTune`, and `TrainingTokens`, plus generation, tier, focus/alignment settings and trainer metadata.
- Staff roles include researchers, developers, marketing, project managers, technicians, and ops management; their exact output/pay formulas remain unknown.
- Ops management can accept cloud offers, switch rack groups, and sell mined coins according to player rules.

### Automation and logistics

- A bot hub requires power and network, then has machines explicitly assigned to it in its management window; the hub's drones service assigned machines side by side.
- Bot jobs include blade swaps and supply runs. With blade swaps enabled, drones replace a failed mainframe blade with a healthy spare from the hub magazine and move the failed blade to a bin.
- A replacement must match the failed blade's blueprint, or at minimum its role and size. The hub can maintain configurable spare quantities by blade size/kind.
- With supply runs enabled, drones move faulty blades from the bin/floor/workbench to a supply shelf; technicians take faulty blades to a free workbench, repurchase the failed part, repair the blade and return it to a shelf.
- Water softeners can automate coolant changes for CDUs/chillers and flushing of liquid-cooled racks, but only when the equipment has water and drain connections. Drones operate the valves; they do not carry coolant canisters.
- An ops manager can accept cloud contracts, switch rack groups and sell mined coins according to player-defined rules.
- Staff role descriptions: developers maintain AI-platform stability/features, marketing staff run campaigns, project managers keep products updated, researchers generate research points, technicians repair equipment/blades, and ops managers automate operations. Exact wages/productivity curves remain unknown.

## Roblox implementation modules

| Module | Responsibility | Source evidence / open work |
|---|---|---|
| `BuildingService` | Grid placement, rotation, collision, move/sell/upgrade/copy | Build definitions exist as named assets; grid and placement numbers unknown |
| `CableService` | Typed graph, socket validation, route planning, junctions, interference | Cable tool/route identifiers and socket mesh paths found; route algorithm still to recover |
| `PowerService` | Source capacity, delivered kW, splitters, overload slowdown, UPS | Rules above; generator outputs, line limits and costs unknown |
| `CoolingService` | Air/water graph, cooling demand/supply, temperature, filter failures | 90/45 and 600/300 examples; full formulas unknown |
| `NetworkService` | Network connectivity, switches, interference, outages | Qualitative rules found; throughput and failure probabilities unknown |
| `RackService` | Rack tier, blade slots, work rate, load and running state | Five rack tier definitions named; detailed stats missing |
| `StorageService` | Token storage and drive/RAID behavior | 200k built-in storage confirmed; per-drive capacity unknown |
| `ComputeService` | Projects, training, tokens/s, role multipliers | Role names and runtime status format found; work-rate curves unknown |
| `EconomyService` | Income, operating costs, product hype, loans | Some formula statements found; base values and curves incomplete |
| `ContractService` | Offers, expiry, assignment, SLA, payout, reputation | Offer expiry and SLA penalty known; generation/payout formulas incomplete |
| `ResearchService` | Research points, unlocks, model quality | Qualitative caps known; project costs and staff output unknown |
| `StaffService` | Hiring, role output, wages, mood and automation | Role identifiers found; complete behavior unknown |
| `IncidentService` | Breakdowns, alerts, repairs, spares and downtime | Incident/alert profiler labels found; probability and severity curves unknown |
| `SaveService` | Persist plot, buildings, cables, economy and progression | Save property names known; binary value decoding incomplete |

## Quantitative rules ready to implement

Keep the following as server-authoritative equations, with the unknown terms configurable:

- Water demand for the described water-fed coolers: `litresPerMinute = heatKW × 0.5`.
- SLA shortfall penalty: `contractPay × 0.02 × missedSLAPoints` (subject to unknown rounding/caps).
- Generator/cooler operating cost: `baseFee + deliveredKW × ratePerKW` for the period in which a running rack is supplied; exact billing interval and allocation are unknown.
- Mining net: `coinValuePerMinute − allocatedPowerCost − allocatedCoolingCost`.
- Product income: upfront launch/update payment plus a hype-dependent recurring component; do not invent a linear fade curve.
- AI platform income: usedTokensPerMinute × pricePerToken; user growth, churn, load stability and final token-price modifiers remain tunable.

## Exact build-definition paths found in executable strings

- `DA_Build_CableShelf`, `DA_Build_CableShelf_1x1`
- `DA_Build_CoolingPump`, `DA_Build_CoolingTower`
- `DA_Build_GasGenerator`
- `DA_Build_PowerCombiner`, `DA_Build_PowerDistributor8`, `DA_Build_PowerRepeater`
- `DA_Build_ServerRack`, `DA_Build_ServerRackT2` through `DA_Build_ServerRackT5`
- `DA_Build_ServerWorkbench`
- `DA_Build_StorageRackS1`, `DA_Build_StorageRackS2`
- `DA_Build_VendingMachine`

These are path identifiers only. Prices, dimensions, meshes, stats, upgrade graphs, and unlock conditions must be read from asset payloads or observed in-game.

## Validation checklist before calling the port faithful

1. Capture one real placed rack and one connected power/cooling/network graph.
2. Record device panel stats before/after each connection.
3. Measure rack output with no load, nominal load, and overloaded distribution.
4. Measure cooling shortfall and temperature/speed response.
5. Record a full minute of income and expenses with known active devices.
6. Accept one contract and verify offer expiry, payout cadence, SLA, and reputation changes.
7. Export or inspect the actual build-catalog and build-definition data assets.
8. Recover function bodies for cable routing, infrastructure simulation, incidents, and economy.

## Evidence gaps

- No original gameplay pseudocode has been successfully exported yet.
- The current runtime sample has one world thing and zero cables; it does not validate construction behavior.
- No IoStore asset payload has been successfully mounted/exported yet.
- Do not fill missing values with guesses in the canonical configuration. Keep estimated Roblox balance values separate and clearly labeled.
