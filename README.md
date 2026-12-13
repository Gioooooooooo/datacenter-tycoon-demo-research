# DataCenter Tycoon Demo — Reverse-Engineering Research

A reproducible, evidence-led analysis of the installed Windows demo build. This repository documents what can be established from the shipped executable, Unreal package headers, embedded game strings, and public Steam-store imagery. It deliberately distinguishes recovered evidence from inferred mechanics.

## Findings at a glance

- **Game:** DataCenter Tycoon — developer metadata identifies Baqu.
- **Build:** Unreal Engine 5.8 Windows Shipping build (`++UE5+Release-5.8-CL-58210709`).
- **Native executable:** 177,851,136-byte AMD64 PE32+ binary.
- **Debug-symbol boundary:** executable references `AITycoonDemo-Win64-Shipping.pdb` (RSDS, age 1, GUID `ab677652-2a43-487b-d12a-b102081f0fb7`); that PDB is absent. Ghidra explicitly skipped PDB processing. A timed-out pass built 319,357 functions but found zero game-string cross-references; memory/RIP-relative fallbacks recovered no confirmed gameplay call sites. The optimized analysis pass remains active in `ConstantPropagationAnalyzer`; no gameplay pseudocode has been recovered.
- **String evidence:** 6,913 unique matching game-domain strings were recovered from native PE sections. They expose names and help text for racks, compute roles, projects/products, cloud contracts/SLAs, reputation, mining, the AI platform, staff, cooling/power, automation, and Project AGI.
- **Package evidence:** PAK and IoStore headers were inspected. A CUE4Parse-based UE5.8 probe identified the main PAK/IoStore containers as locked and requires the main AES key (GUID `00000000000000000000000000000000`). No key was guessed or searched for. The executable string scan identifies 36 unique `/Game/DCT/` object paths, including 17 build-data definitions and 14 meshes, but the package payload remains unmounted.
- **Visual evidence:** one installed splash asset plus 23 official Steam-store screenshots are catalogued. Steam screenshots are external references, not captures from the installed demo session.
- **Live runtime evidence:** the running demo transitioned from `L_MainMenu` to playable `L_StarterDatacenter` (level 1). Continued log inspection added `Infrastructure_DropOverstretchedCables` and `CableTool_UpdateHover` to the runtime profiler-label inventory. The latest inspected session still reports one thing and zero cables with no recorded player actions; no populated-session formula measurements are claimed. The GVAS save exposes model, finance, staff, market, cloud, AGI, tutorial, and build-definition fields.

## What is in this repository

| File | Contents |
|---|---|
| `DECOMPILATION_LIMIT.md` | Concrete boundary of native decompilation, missing PDB evidence, Ghidra timeout, and package-tool limits |
| `PDB_DEBUG_METADATA.md` | RSDS record and PDB identity |
| `NATIVE_BINARY_ANALYSIS.md` | PE sections, imports, debug records, and string-analysis observations |
| `ENTRYPOINT_DISASSEMBLY.txt` | Real x64 instruction disassembly excerpt at the PE entry point |
| `GAME_SPECIFIC_STRINGS.md` | 6,913 matching strings recovered from `.rdata`, `_RDATA`, and `.data` |
| `SYSTEMS_AND_MECHANICS.md` | Evidence-backed index of game systems and mechanic text |
| `GAME_LOOP.md` | Behavioral reconstruction, with confidence boundaries and explicit caveats |
| `PACKAGE_ANALYSIS.md` / `PACKAGE_HEADER_EVIDENCE.md` | PAK/IoStore header observations and extraction status |
| `ASSET_CATALOG.md` | Packaged asset inventory status and missing metadata |
| `UI_AND_MODELS.md` | UI identifiers, visible screen concepts, mesh evidence, and screenshot status |
| `LIVE_RUNTIME_OBSERVATIONS.md` | Runtime map/location, action labels, hitch telemetry, and serialized user settings observed from the running demo |
| `FORMULA_EVIDENCE.md` | Explicit numeric economy, SLA, cooling, pricing, research, and time-control rules recovered from help strings |
| `DECOMPILATION_PROGRESS.md` | Live Ghidra headless analysis status and targeted export procedure |
| `ASSET_PATH_INVENTORY.md` | 36 embedded `/Game/DCT/` asset path references grouped by type |
| `BUILD_CATALOG.md` | 17 build-data asset names plus other help/reflection-identified equipment, with missing definition fields clearly marked |
| `BUILD_CATALOG.json` | Machine-readable 17-row build catalog; unknown serialized fields remain `null` |
| `HARDWARE_PART_CATALOG.md` / `.json` | Workbench assembly flow, blade roles and five GPU item-card examples |
| `CONSTRUCTION_AND_CABLES.md` | Grid placement, move/upgrade/blueprint rules, cable tool workflow, distribution limits and a measured cable UI sample |
| `GAMEPLAY_UI_REFERENCES.md` | Indexed Steam gameplay screens, UI patterns and Roblox-character scope decision |
| `SCREENSHOT_OBSERVATIONS.json` | Machine-readable example values transcribed from selected Steam UI screenshots, explicitly marked as reference-state only |
| `EQUIPMENT_VISUAL_REFERENCE.md` | Equipment-only modelling reference for racks, transformers, generators, cooling, cable trays and connectors |
| `ROBLOX_PORT_REQUIREMENTS.md` | Evidence-backed gameplay rules and a Roblox module-by-module port specification |
| `ROBLOX_IMPLEMENTATION_PLAN.md` | Multiplayer plot defaults, server-authoritative module contracts, data schemas, milestones and acceptance tests |
| `DATA_GAPS_AND_OBSERVATION_PLAN.md` | Field-by-field extraction gaps, numeric formula gaps, live-session measurement procedure and access blockers |
| `FUNCTION_TARGETS.md` | Static embedded function-name candidates and live runtime profiler labels for targeted decompilation |
| `ghidra_scripts/` | Headless Ghidra scripts for slow-analyzer control, option inspection, and string-reference / RIP-relative function export |
| `SAVE_SCHEMA.md` | Sanitized UE5.8 GVAS schema, finance ledger categories, AI model, mail, player-stat, tray, staff and progression records |
| `Screenshots/` | Installed splash and sourced Steam-store visual references |
| `*.py` | Small local analysis scripts used to inspect PE metadata and extract strings |

## How far can the demo be decompiled?

**Native machine code:** yes, partially. PE headers, sections, imports, debug metadata, strings, and instruction disassembly are recoverable. A decompiler can produce approximate C-like pseudocode for functions once a suitable analysis database and function boundaries are available.

**Original C++ source:** no. The matching PDB is not shipped, source files are absent, and Ghidra's first full analysis timed out after 600 seconds. Decompiled output cannot restore original comments, source formatting, local names, macros/templates, or exact source structure. The current repository does not claim a full gameplay-function decompilation.

**Blueprints and assets:** package payloads remain inaccessible without the main AES key identified by the CUE4Parse probe. The `.sig` file alone is not proof of encryption; no keys were guessed and no DRM or encryption bypass was attempted. The 36 executable-embedded object-path references are catalogued, but no `.uasset`/`.umap` extraction is claimed.

**Gameplay behavior:** help/localization strings, a playable-map telemetry sample, and the first GVAS save schema support a more concrete reconstruction. Exact tick order, formulas, edge cases, and populated-session behavior remain unverified pending decompiled functions and further live samples.

See `DECOMPILATION_LIMIT.md` for the detailed proof and `GAME_LOOP.md` for the reconstructed systems.

## Reproducibility

The included Python scripts use local installed binaries and standard PE/disassembly tooling to inspect the executable. Paths in the scripts currently point to the observed Steam installation; adjust them for another machine. No game executable, proprietary container payload, credentials, or decryption key is included.

## Provenance and rights

`Screenshots/Splash.png` is converted from the installed demo's splash bitmap. `Screenshots/Steam_Reference/` contains official screenshots retrieved from the game's public Steam store page; they are clearly identified as external references and are not claimed as locally captured demo output. Game assets, screenshots, trademarks, and product names remain the property of their respective rights holders. This private research repository is for analysis and documentation, not redistribution of the game.

## Status

The current milestone is **binary reconnaissance + save-schema extraction + system/formula extraction + build-catalog reconstruction + construction/cable rules + indexed gameplay UI references + Roblox implementation plan**. The 17 build-data asset names and their categories are catalogued in Markdown and JSON, but serialized prices, footprints, meshes, capacities and unlocks remain blocked by the locked IoStore payloads. Roblox characters replace the original people/mascots, so character-body extraction is out of scope. The optimized Ghidra analysis remains active; no gameplay pseudocode has been exported. A live gameplay window exists, but `PrintWindow` cannot capture its Unreal frame; official Steam imagery is catalogued separately. Populated live gameplay telemetry and function export remain open work items.

