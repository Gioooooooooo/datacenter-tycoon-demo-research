# Reconstructed Game Loop (evidence-based)

**Confidence:** High for the feature areas described below because the strings are embedded in the shipped executable. Exact formulas, timing constants, ordering, and all edge cases remain unverified without asset graphs or live gameplay.

## 1. Company / facility progression

- The executable contains text stating that the company has **12 levels** and that XP from projects, launches, updates, and revenue contributes to progression.
- Locations have minimum company levels.
- The facility is assembled from racks, mainframes, GPUs/blades, storage racks, power distribution, cooling equipment, network cabling, and support infrastructure.
- The executable contains a `DatacenterCard` and `DatacenterCell` identifier, plus text about a datacenter hall and larger locations.

## 2. Hardware role assignment

Embedded help text describes four blade roles:

- **Compute:** project workloads.
- **Inference:** the company's AI platform and cloud workloads.
- **Mining:** cryptocurrency mining.
- **Storage:** drives/storage.

The text says a blade in the wrong use computes less. Mainframes count as two racks for projects. The rack view displays role/factor information. Storage racks expand token storage; a shipped string says 200k tokens are built in before storage-rack expansion.

## 3. Projects, products, and training

- Racks perform project work; faster/more racks finish projects sooner.
- Tokens are described as the price/resource cost of a project, not the work unit; rack speed determines duration.
- Projects can launch products. Products earn recurring revenue; updates affect product revenue.
- Product hype decays, while loyal customers persist longer. The product screen at the flatscreen reports product revenue and update impact.
- Model Lab training can run up to 2x faster; between training runs it can fine-tune the best in-house model by up to +15% quality.
- Better models improve products and the company's own AI platform.

## 4. Cloud rentals / contracts

- Customers rent racks for a fixed time and pay per minute while racks are available/running.
- Contracts promise an availability target/SLA and can pay an end bonus when the target is met.
- Missing the SLA can incur a penalty (a string describes a 2% pay penalty per point below SLA) and lowers reputation.
- Fulfilled contracts pay their bonus and raise reputation; breached/cancelled contracts lower it.
- Reputation is represented as 1–5 stars. Better reputation unlocks more/larger offers, better pay, research contracts from 2 stars, enterprise customers, and hot-spare behavior from 3 stars.
- Offers appear every few minutes and expire after a stated 2–5 minute window; competitors may take them first. The exact timing may be difficulty/configuration dependent.
- A mainframe with Inference blades can open enterprise cloud contracts.

## 5. Mining and market events

- Mining racks produce coins which can be sold.
- Coin prices fluctuate through calm/bull/bear phases; market events push prices and large sales can depress them.
- Market events arrive every few minutes and can change cloud pay, AI-platform demand, or coin prices.
- A shipped hint explicitly says mining can earn less than the power cost of mining racks, so the player should switch racks back to Projects or choose another coin when unprofitable.

## 6. The company's AI platform

- An in-house model is a prerequisite for founding the company's own AI platform.
- The platform runs on the best in-house model.
- Users consume tokens; platform capacity controls how many tokens per second can be served. Users buy tokens every minute, creating recurring revenue.
- Platform demand can grow; more users increase load. Developers keep it stable; low stability reduces demand.
- Platform work can raise the price per token and build a roadmap with persistent boosts. Marketing staff run campaigns.
- Text distinguishes stored tokens used by the platform from project tokens in some situations; exact accounting should be confirmed in play.

## 7. Staff and automation

- **Ops manager:** accepts cloud offers, assigns/switches rack groups, and sells mined coins according to player rules.
- **Researchers:** generate research points per second; their output contributes to Project AGI research.
- **Developers:** maintain platform stability and build platform features.
- **Marketing staff:** run campaigns.
- **Project managers:** keep products updated.
- **Bots:** perform support jobs such as failed-drive replacement, supply runs, air-filter changes, and network-outage resets, subject to bot station/power/network/battery requirements.

## 8. Power, cooling, cabling, and reliability

- Power draw, PSU capacity, and running cost are surfaced in status text (for example, load in watts, PSU watts, and dollars per second).
- Cooling is modeled with capacity, demand, supply, cost per second, routes, sources, and summary identifiers.
- Liquid cooling uses CDUs, water supply, drain lines, and rack water connections. Buffer tanks bridge a CDU failure; UPS units bridge power failures; batteries wear while bridging.
- Cooling towers can extend water-main limits; immersion tanks and reverse osmosis appear in later-stage help text.
- Network links and laid/hand-laid cable routes are part of rack restoration/status. Damaged cables, failed drives/blades, overloads, and breakdowns are surfaced as operational events.

## 9. Project AGI campaign

Embedded text describes four sequential stages requiring accumulated infrastructure and staff:

1. Data.
2. A training run.
3. Alignment research.
4. Launch.

The finale ends the story, after which an endless mode continues (the text names AGI v2/v3). Researchers contribute research points; storage, fast racks, UPS, buffer tanks, and the AI platform are listed as prerequisites across stages.

## 10. Time controls and simulation pause

Shipped help text says stopping company time pauses money, projects, tokens, the AI platform, hype, breakdowns, and overdrive. Offers/contracts and their SLAs wait while time is stopped. A separate text says building, cabling, and selling continue. This suggests a deliberate split between time-driven simulation and player construction/transaction actions.

## 11. Evidence strings

Examples copied from the binary's embedded text include:

- `%-20s | TickState(%s) | %d Simulations`
- `%d / %d offers, %d / %d contracts, %d / %d racks rented, reputation %.2f / %.2f`
- `%.2f $/s (expected %.2f), paid %lld $, last minutes: income %lld / expense %lld`
- `%lld (expected %lld, running costs so far %lld, automatic income %lld = rewards %lld + products %lld ...)`
- `status %s, %.1f / %.1f tokens/s, load %.0f W / psu %.0f W, cost %.2f $/s`
- `CoolingCapacityKW`, `CoolingDemandKW`, `CoolingSupplyKW`, `CoolingCostPerSecond`
- `Inference blades in a running mainframe open enterprise cloud contracts.`
- `Customers rent racks for a fixed time and pay per minute.`
- `Every few minutes an event moves the cloud pay, the coin prices or the AI platform's demand for a while.`

## Important caveat

This is a behavioral reconstruction from embedded strings/localization/help text and is not a recovered source-code game loop. The first full Ghidra auto-analysis attempt timed out after 600 seconds. No game-specific gameplay function has yet been validated as decompiled pseudocode. Exact tick order, formulas, state transitions, save behavior, and demo-vs-full-game feature availability require a successful targeted decompiler pass, parsed assets, or live tests.

