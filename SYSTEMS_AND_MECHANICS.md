# Systems and Mechanics Evidence

This file collects concrete game-domain identifiers and help text recovered from the Shipping executable. It is evidence of terminology, UI labels, and documented mechanics, not a substitute for the original implementation.

## Strongly evidenced system areas

| System | Embedded evidence | What can be concluded |
|---|---|---|
| Company progression | 12 company levels; XP from projects, launches, updates, revenue | Company leveling exists |
| Compute racks | Compute / Inference / Mining / Storage roles; mainframe counts as 2 racks | Role-specific hardware workload assignment |
| Projects/products | Projects run on racks; products earn recurring revenue; updates alter revenue | Project-to-product economy |
| Cloud contracts | Offers, fixed-time rentals, per-minute pay, SLA bonus/penalty, reputation | Rack rental contract loop |
| Mining | Coin prices, mining racks, sale proceeds, power-cost comparison | Mining profitability loop |
| AI platform | Own model prerequisite, tokens/s capacity, per-minute token sales, campaigns/roadmap | In-house AI service business |
| Model training | Model Lab up to 2x training speed; fine-tuning up to +15% quality | Model quality progression |
| Staff automation | Ops manager, researchers, developers, marketers, project managers | Staff-based automation and support |
| Infrastructure | Cooling KW fields, CDUs, water/drain, UPS, batteries, cable/network | Facility operations and failure management |
| Project AGI | Data → training → alignment research → launch; endless mode after finale | Multi-stage endgame progression |
| Time control | Business simulation systems pause; building/cabling/selling continue | Simulation pause is not a total input lock |

## Project-specific reflected names

- `DatacenterCard`
- `DatacenterCell`
- `ContractsCard`
- `ContractsInfoBody`
- `ContractsInfoTitle`
- `ContractsTitle`
- `ContractsCount`
- `ContractsEmpty`
- `CoolingCapacityKW`
- `CoolingDemandKW`
- `CoolingSupplyKW`
- `CoolingCostPerSecond`
- `CoolingRoute`
- `CoolingSource`
- `CoolingSummary`
- `CoolingTable`
- `CpuMesh`
- `CpuMultiplier`
- `GpuPips`
- `ResearchBox`
- `ResearchRow`
- `ResearchTipBody`
- `ResearchTipTitle`
- `Kpi_Reputation`
- `CloudContracts`
- `MaxContracts`
- `MinReputation`
- `SpareMinReputation`

## Runtime status / diagnostic labels

The binary includes format strings exposing:

- Offers, active contracts, rented racks, reputation.
- Rack token throughput, power state, cooling state.
- Load in watts, PSU watts, operating cost per second.
- Income/expense per minute, automatic income, rewards, products.
- Machine condition, storage-rack modules, network links, cable routes.
- Tutorial, level-up, research, and upgrade mail counts.

## Numeric mechanics extracted from help text

The executable's help strings explicitly describe a 2% contract-pay penalty per SLA point missed, 2–5 minute offer expiry, a 1–5 star cloud reputation scale, hot spares from 3 stars, 0.5 L/min water per kW of cooler heat, and several customer-segment token-price modifiers. See `FORMULA_EVIDENCE.md` for the complete evidence table and unknown constants. These values are text evidence; they are not yet verified against live simulation output.

## Confidence boundary

The names are embedded in a native executable, so they are concrete. However, some names may belong to shared engine/plugin code, and strings may be unused in this demo build. Gameplay text provides stronger feature evidence than isolated identifiers. No exact formulas or class ownership should be asserted until asset metadata or decompiled call sites confirm them.
