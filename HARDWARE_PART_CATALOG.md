# Hardware and blade-part catalog

## Workbench structure

The visible workbench flow is **Chassis → Role → Parts → Build**. The selected workstation displays a 5-slot blade capacity, output, power draw and company balance. The example shows 0/5 blades built, 4.7 tok/s output and 1.0 kW power. One installed CPU slot reads `EPYC 9965`; a GPU slot reads `RTX 4090`; two RAM slot labels are visible. Exact CPU/RAM specs are not legible.

## GPU item-card examples

| GPU | Displayed output | Memory | Displayed price |
|---|---:|---:|---:|
| GTX 1080 | 3.0 tok/s | 8 GB | $400 |
| RTX 4070 | 6.0 tok/s | 16 GB | $1,200 |
| RTX 4090 | 14.0 tok/s | 32 GB | $3,500 |
| A100 | 28.0 tok/s | 64 GB | $9,000 |
| H100 | 55.0 tok/s | 128 GB | $22,000 |

Source: `Screenshots/Steam_Reference/steam_10.jpg`. These are item-card examples from a Steam screenshot and must not be treated as a verified complete demo catalog or universal prices.

## Roles and assembly

- Blade roles include Compute, Inference, Mining and Storage.
- GPU blades can be flashed for Compute, Inference or Mining.
- Storage blades hold drives.
- Each occupied part slot requires a part; the workbench warns to buy a part for every slot.
- Embedded help states that a basic rack needs a CPU, PSU, at least one GPU and RAM. A blade layout is also described as 1 CPU + 2 GPUs + 2 RAM; a larger layout is 2 CPUs + 4 GPUs + 4 RAM. The exact chassis names and whether these layouts apply to all blade families are not recovered.
- A mainframe has eight blade bays and requires its own power and network connection.
- A blade is carried from the workbench and inserted into a free mainframe bay.
- The screenshot `steam_11.jpg` shows two T6 mainframes, each with eight numbered bays; a healthy Compute Blade S is being inserted into bay 7. The panels show 2,484.0 and 1,863.0 tok/s in that particular state.

## Unknowns

CPU, PSU and RAM catalogs, chassis variants, compatibility matrices, part power draw, role multipliers, blade-level output aggregation, build costs, repair costs, unlock levels and failure behavior are not recovered. Machine-readable examples are in `HARDWARE_PART_CATALOG.json`.
