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

The expanded executable string scan found **36 unique `/Game/DCT/` object-path references**: 17 build-data definitions, 14 meshes, one material, and three interactable Blueprint class paths. The full path list is in `ASSET_PATH_INVENTORY.md`. These are path strings embedded in native code, not proof that the corresponding payloads have been exported.

## CUE4Parse mount result

Installed `uex` 0.1.0, which detected the build as UE 5.8 (`GAME_UE5_8`) and downloaded Oodle/zlib-ng native decompressors. Its mount probe returned `needs_aes`: the two main archives (`AITycoon-Windows.utoc` and `.pak`) are locked behind the main key GUID `00000000000000000000000000000000`. No key was searched for or guessed. The probe mounted zero archives and listed zero packages, so the actual build catalog, meshes, textures, materials, and Blueprint data remain inaccessible through this parser until an authorized key is supplied. The mapping-file requirement cannot yet be tested. See `PACKAGE_ANALYSIS.md` for the full probe result.

## Not yet verified

- Exact asset package paths and counts by class.
- Static/skeletal mesh names, geometry statistics, skeletons, materials, textures, and LODs.
- Actual widget Blueprint graphs and map/level names.
- Whether the 3,951 TOC entry count maps one-to-one to assets (IoStore entries may include non-asset chunks).
- Whether content chunks are encrypted; no encryption bypass was attempted.

## Next technical requirement

An authorized main AES key for the two locked archives, and a UE5.8-compatible `.usmap` only if the subsequent probe reports `needs_mappings`. The parser is now installed; the key is the immediate blocker. The installed copy does not include `UnrealPak.exe` or `IoStoreUtilities.exe`.
