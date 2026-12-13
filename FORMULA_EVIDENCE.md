# Gameplay formula and balance evidence

This document extracts only explicit numeric rules and calculation descriptions embedded in the Shipping executable. It is a reverse-engineering reference, not a claim that the original implementation or every constant has been recovered. Placeholder values such as `{0}` are runtime parameters and are not replaced with guesses.

## Economy and cloud contracts

| Mechanic | Evidence-backed rule | Missing detail |
|---|---|---|
| Cloud rental income | Customers pay per minute while rented racks are available; a completion bonus is paid when the promised SLA is met. | Base offer generation, exact payout, contract duration distribution, bonus curve |
| SLA breach | Below the promised SLA, penalty is **2% of contract pay per SLA point** below target. | SLA sampling interval, rounding, floor/cap, reputation penalty function |
| Offer availability | Offers arrive every few minutes and expire after **2–5 minutes**; competitors may take them first. | Random distribution and event modifiers |
| Reputation | Cloud reputation is displayed on a **1–5 star** scale. Fulfilled contracts increase it; broken/cancelled contracts decrease it. Research contracts are available from 2 stars; hot spares (group F) activate from 3 stars. | Exact star thresholds and per-event reputation delta |
| Operating cost | Generators and coolers charge a per-kW-delivered amount plus a base fee, and only while supplying a running rack. Distributors, hubs and solar panels are described as free. | Per-device price tables, fuel curves, billing cadence |
| Loan | One loan at a time. Payments are taken every minute with running costs and capped at **half of revenue**; remaining balance can accrue interest when the term stretches. | Interest function and loan offer values |

## Compute, tokens, and products

| Mechanic | Evidence-backed rule | Missing detail |
|---|---|---|
| Project throughput | Racks perform the work; more racks or faster racks finish sooner. Tokens are the project price, not the work unit. | Exact work-rate aggregation and project cost curve |
| Rack line capacity | Each power strip/junction has a kW capacity; exceeding it slows downstream racks. Upgrades increase capacity. | Base and upgrade kW values are placeholders in the string |
| Product revenue | A launch pays an upfront amount; the remainder is recurring revenue that fades with product hype. Updates restore revenue over the hype cycle. | Hype duration, fade curve, update impact thresholds and revenue function |
| Product update | Help text describes an update-impact threshold; updating too early yields less for the tokens, while higher impact increases the benefit but lengthens the revenue dip. | Exact threshold and impact-to-revenue curve |
| AI platform | Users pay for each token used every minute. This revenue does not decay like product hype. The platform uses the company's best owned model. | Token price, user growth, churn and stability functions |
| Customer segments | Embedded text specifies token-price modifiers: developers **+12%**, big companies **+20%**, and governments/banks **+25%**. | Whether modifiers stack with other bonuses and their exact application order |
| Business agents | Business users are described as **+15% price**, **15% faster growth**, and **+60% users without marketing**. | Eligibility, cap, and compounding behavior |
| Model Lab | Training can be up to **2× faster**; between trainings, fine-tuning can raise best-model quality by up to **15%**. | Quality-to-price/throughput conversion |
| Research | Each working researcher produces research points per second; Project AGI alignment consumes them. | Role productivity, upgrades, diminishing returns |

## Cooling and market

- Water-fed coolers draw **0.5 L/min per kW of heat** from the main (explicit help text).
- Cooling systems expose separate capacity, demand, supply, cost, route, and failure fields; exact failure thresholds and thermal simulation equations remain unknown.
- Market events occur every few minutes and temporarily change cloud pay, coin prices, or AI-platform demand.
- One market-event description says coin prices drop by **40%** and recover slowly toward the end of the event; the exact recovery curve and event duration are not embedded in that sentence.
- Mining profitability is described as coin revenue per minute minus the rack's power and cooling share.

## Time and progression

- Company progression has **12 levels**.
- The time-stop description says money, projects, tokens, the AI platform, hype, breakdowns, and overdrive stop; building, cabling, and selling continue.
- A separate help string says offers, contracts, and their SLA wait while time is stopped.
- Project AGI is described as four stages: data, training run, alignment research, and launch; after the finale, endless mode continues.

## Reproduction status

The evidence above is enough to implement a first-pass Roblox simulation with clearly marked tunable parameters. It is not enough to claim a faithful numerical port: many key values are runtime placeholders, and exact curves/ordering are not present in strings. The next validation source is decompiled call sites plus telemetry from a populated playable session.
