# Asset Catalog — current evidence and remaining work

## Packaged assets

The installed build stores game content in Unreal Pak and IoStore containers. The main IoStore TOC header exposes an entry-count field of 3,951 and compressed-block-count field of 9,504. These are raw header values, not a parsed list of 3,951 verified assets.

| Container | Present | Size | Asset listing |
|---|---:|---:|---|
| `AITycoon-Windows.pak` | Yes | 91,672,699 bytes | Pending compatible index parser |
| `AITycoon-Windows.utoc` | Yes | 608,182 bytes | Header inspected; entries not enumerated |
| `AITycoon-Windows.ucas` | Yes | 264,727,344 bytes | Payload not extracted |
| `global.utoc` | Yes | 2,918 bytes | Header not fully parsed |
| `global.ucas` | Yes | 3,443,728 bytes | Contains a few raw readable strings including `CoolingCapacityKW` and `Rack`; no package map recovered |

## Confirmed loose assets

- `AITycoon/Content/Splash/Splash.bmp` — 640×320 bitmap, converted to `Screenshots/Splash.png`.
- No loose `.uasset` or `.umap` content was identified in the initial extension inventory.

## Identifiers recovered from executable metadata

Examples include `DatacenterCard`, `DatacenterCell`, `ContractsCard`, `CoolingSummary`, `CoolingTable`, `ResearchBox`, `ResearchRow`, `CpuMesh`, `CpuMultiplier`, and `GpuPips`. These identifiers are listed in `SYSTEMS_AND_MECHANICS.md` and `GAME_SPECIFIC_STRINGS.md`.

## Not yet verified

- Exact asset package paths and counts by class.
- Static/skeletal mesh names, geometry statistics, skeletons, materials, textures, and LODs.
- Actual widget Blueprint graphs and map/level names.
- Whether the 3,951 TOC entry count maps one-to-one to assets (IoStore entries may include non-asset chunks).
- Whether content chunks are encrypted; no encryption bypass was attempted.

## Next technical requirement

A parser compatible with this build's Unreal Engine 5.8 IoStore format, plus authorized decryption keys if the metadata proves encryption. The installed copy does not include `UnrealPak.exe` or `IoStoreUtilities.exe`.
