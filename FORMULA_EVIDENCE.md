# Gameplay formula and balance evidence

This document extracts only explicit numeric rules and calculation descriptions embedded in the Shipping executable. It is a reverse-engineering reference, not a claim that the original implementation or every constant has been recovered. Placeholder values such as `{0}` are runtime parameters and are not replaced with guesses.

## Economy and cloud contracts

| Mechanic | Evidence-backed rule | Missing detail |
|---|---|---|
| Cloud rental income | Customers pay per minute while rented racks are available; a completion bonus is paid when the promised SLA is met. | Base offer generation, exact payout, contract duration distribution, bonus curve |
| SLA breach | Below the promised SLA, penalty is **2% of contract pay per SLA point** below target. This supports the provisional arithmetic `penalty = contractPay × 0.02 × missedSLAPoints`. | SLA sampling interval, rounding, floor/cap, reputation penalty function |
| Offer availability | Offers arrive every few minutes and expire after **2–5 minutes**; competitors may take them first. | Random distribution and event modifiers |
| Reputation | Cloud reputation is displayed on a **1–5 star** scale. Fulfilled contracts increase it; broken/cancelled contracts decrease it. Research contracts are available from 2 stars; hot spares (group F) activate from 3 stars. | Exact star thresholds and per-event reputation delta |
| Operating cost | Generators and coolers charge a per-kW-delivered amount plus a base fee, and only while supplying a running rack. Distributors, hubs and solar panels are described as free. | Per-device price tables, fuel curves, billing cadence, how shared costs are apportioned |
| Loan | One loan at a time. Payments are taken every minute with running costs and capped at **half of revenue**; remaining balance can accrue interest when the term stretches. | Interest function and loan offer values |

## Compute, tokens, and products

| Mechanic | Evidence-backed rule | Missing detail |
|---|---|---|
| Project throughput | Racks perform the work; more racks or faster racks finish sooner. Tokens are the project price, not the work unit. | Exact work-rate aggregation and project cost curve |
| Rack line capacity | Each power strip/junction has a kW capacity; exceeding it slows downstream racks. Upgrades increase capacity. | Base and upgrade kW values are placeholders in the string |
| Product revenue | A launch pays an upfront amount; the remainder is recurring revenue that fades with product hype. Help text says the launch hype fades faster than loyal customers, who remain longer. | Hype duration, fade curve, customer retention function and exact revenue split |
| Product update | An update pays an upfront amount; the remainder is added to product revenue and fades over a displayed duration. Update impact is low just after launch/update, becomes available at an `UPDATE READY` point during the hype fade, and reaches 100% once all hype is gone. | Exact update-ready fraction, update-impact interpolation and revenue function |
| AI platform | Users pay for each token used every minute. This revenue does not decay like product hype. The platform uses the company's best owned model; a better model attracts more users and earns more per token. | Token price, user growth, churn and stability functions |
| Customer segments | Embedded text specifies token-price modifiers: developers **+12%**, big companies **+20%**, and governments/banks **+25%**. A separate government/bank help line also mentions **+60% users without marketing**. | Whether modifiers stack with other bonuses and their exact application order |
| Business agents | Business-agent help text describes **+15% price**, **15% faster growth**, and **+60% users without marketing**. Keep this separate from the customer-segment modifiers until the stacking rules are observed. | Eligibility, cap, and compounding behavior |
| Whole teams | A customer-segment string describes **+10% price** and **20% faster growth**. | Exact segment identity, eligibility and stacking |
| Specialist market modifier | A separate string describes **+15% on AI platform and cloud contracts** and **−10% elsewhere**. | Trigger/segment identity and duration |
| Launch-day segment | A string describes **+10% of launch-day value**, fewer loyal customers and faster revenue fade. | Segment identity and exact fade/retention curves |
| Flopped update | Help text says a flopped update costs the product **10% revenue**. | Whether applied to current recurring revenue, total product value or a fixed period |
| Model Lab | Training can be up to **2× faster**; between trainings, fine-tuning can raise best-model quality by up to **15%**. | Quality-to-price/throughput conversion |
| Research | Each working researcher produces research points per second; Project AGI alignment consumes them. | Role productivity, upgrades, diminishing returns |

## Cooling and market

- Water-fed coolers draw **0.5 L/min per kW of heat** from the main (explicit help text). Two equipment examples independently match this ratio: a CDU at **90 kW / 45 L/min** and an immersion tank at **600 kW / 300 L/min**.
- A further liquid-rack stage example states **35 kW / 17.5 L/min** shared by the liquid racks behind it, matching the same 0.5 L/min per kW ratio.
- The directly supported water-demand relationship is `waterLitresPerMinute = coolingHeatKW × 0.5` for the described water-fed coolers. It does not establish the cooling-efficiency or rack-temperature equation.
- Embedded help gives tiered water-quality requirements: **T4 racks need filtered water, T5 racks need softened water, and mainframes need pure water**. These are connection/operating requirements, not numeric quality specifications; filtration thresholds and purity metrics are unknown.
- A cooling tower increases the water main's available supply and reduces the main-water draw of downstream coolers. A clogged air filter reduces cooling and slows the rack. A water softener supports automatic coolant changes for CDUs; liquid-cooling equipment can require separate water and drain connections.
- Embedded help explicitly says chillers and CDUs require both a water line and a drain line to cool; units missing those connections stop cooling and throttle the racks behind them. This establishes a binary connection prerequisite, but not the resulting throttle percentage or thermal response curve.
- A buffer tank placed between a CDU and racks bridges a CDU failure. The buffer's stored capacity, bridge duration and recharge rule remain unknown.
- Cooling systems expose separate capacity, demand, supply, cost, route, and failure fields; exact failure thresholds and thermal simulation equations remain unknown.
- Market events occur every few minutes and temporarily change cloud pay, coin prices, or AI-platform demand.
- One market-event description says coin prices drop by **40%** and recover slowly toward the end of the event; the exact recovery curve and event duration are not embedded in that sentence.
- Mining profitability is described as coin revenue per minute minus the rack's power and cooling share.
- The mining UI description therefore supports the accounting relationship `miningNetPerMinute = minedCoinValuePerMinute − allocatedPowerCost − allocatedCoolingCost`; the allocation algorithm and coin quantity formula remain unknown.

## Time and progression

- Company progression has **12 levels**.
- The time-stop description says money, projects, tokens, the AI platform, hype, breakdowns, and overdrive stop; building, cabling, and selling continue.
- A separate help string says offers, contracts, and their SLA wait while time is stopped.
- Project AGI is described as four stages: data, training run, alignment research, and launch; after the finale, endless mode continues.

## Staff and automation behavior

- Researchers produce research points per second; Project AGI alignment consumes them.
- Developers maintain AI-platform stability and build features/roadmap; low stability costs demand. Spare developer work can raise token price and unlock platform features.
- Marketing staff run campaigns; project managers keep products updated; technicians repair equipment and blades; ops managers accept cloud contracts, switch rack groups and sell mined coins according to configured rules.
- Bot hubs require power and network and use explicit machine assignments. Drones can swap failed mainframe blades and run supply logistics. Blade swaps require the same blueprint or matching role/size; supply runs move failed blades to shelves for technician repair and return healthy spares.
- Drones can operate coolant valves for water-fed chillers/CDUs and flush liquid-cooled racks, but require water and drain connections.
- These role/job descriptions establish behavior only. Hiring cost, wages, output, task speed, spare-stock policy and automation priority remain unknown.

## Infrastructure and hardware constraints

- A rack only runs when switched on and supplied with **power, air/cooling, and network**.
- A cable junction feeds up to **three** racks. Power strips split one input into **3, 5, or 8** outputs. Each strip/junction has a kW carrying limit; exceeding it slows downstream racks. The base and upgrade capacities remain unknown.
- A network cable routed immediately beside a power cable increases network-loss frequency through interference. Network switches provide network fan-out.
- A UPS between a generator and racks bridges generator breakdowns with its battery; every bridged second wears the battery.
- A progression hint explicitly mentions a **30 kW UPS** bridging whole rows; this is an example tier/value, not proof that all UPS models are 30 kW.
- Built-in token storage is **200,000 tokens**; storage racks add capacity. A storage rack requires a controller, PSU, drives, power, and network to contribute its capacity.
- A mainframe holds **eight blades**, requires its own power line and network, and counts as **two racks** for projects in the described context.

## Visual operating-point samples (Steam screenshots)

These are values visibly displayed in specific screenshots, not full formulas or guaranteed demo defaults:

- HV→MV transformer: **96.3 / 900 kW**, **99%** displayed efficiency (`steam_17.jpg`).
- MV→LV transformer: **94.4 / 600 kW**, **98%** displayed efficiency (`steam_13.jpg`, `steam_19.jpg`).
- Workbench GPU cards: GTX 1080 **3 tok/s / 8 GB / $400**; RTX 4070 **6 tok/s / 16 GB / $1,200**; RTX 4090 **14 tok/s / 32 GB / $3,500**; A100 **28 tok/s / 64 GB / $9,000**; H100 **55 tok/s / 128 GB / $22,000** (`steam_10.jpg`).
- A displayed rack row shows **82.5 / 275 tok/s** and **3,200 / 3,500 W** with a **30%** throttle indicator (`steam_07.jpg`). This is an observed throttled state, not the overload curve.
- One AI pod placement ghost displays **$75,000** (`steam_00.jpg`). This is a single UI example, not a verified demo default price.
- A T6 mainframe screenshot shows **2,484 tok/s** and **1,863 tok/s** on two separate eight-bay units (`steam_11.jpg`). These are populated-state outputs, not base ratings.

Keep these in `SCREENSHOT_OBSERVATIONS.json` and `HARDWARE_PART_CATALOG.json` as reference-state samples. Do not substitute them for missing DataAsset defaults or continuous simulation curves.

## Reproduction status

The evidence above is enough to implement a first-pass Roblox simulation with clearly marked tunable parameters. It is not enough to claim a faithful numerical port: many key values are runtime placeholders, and exact curves/ordering are not present in strings. The next validation source is decompiled call sites plus telemetry from a populated playable session.
