# Build catalog reconstruction

## Evidence boundary

The Shipping executable embeds the build-catalog path `/Game/DCT/Data/DA_DCT_BuildCatalog` and 17 individual `DA_Build_*` asset paths. The package payloads themselves are still inaccessible: the game's main IoStore archives require authorized key material, and no build-definition object has been exported. Consequently, this is a name-and-behavior catalog, not a complete dump of prices, footprints, unlocks, meshes or capacities.

## Build definitions directly identified by asset path

| Definition | Confirmed category / likely purpose | Evidence status |
|---|---|---|
| `DA_Build_CableShelf` | Cable-management shelf / cable routing support | Asset path; cable-shelf mesh also named |
| `DA_Build_CableShelf_1x1` | Compact 1×1 cable shelf | Asset path name only |
| `DA_Build_CoolingPump` | Cooling / water circulation pump | Asset path; `DCTCoolingPump` reflected class |
| `DA_Build_CoolingTower` | Cooling-water supply capacity | Asset path and help text |
| `DA_Build_GasGenerator` | Gas power generation | Asset path and generator class/help text |
| `DA_Build_PowerCombiner` | Joins two power sources | Asset path and explicit help text |
| `DA_Build_PowerDistributor8` | Power distribution with eight outputs | Asset path; general strip help says 3/5/8 outputs |
| `DA_Build_PowerRepeater` | Power-line distribution/repeater device | Asset path only; detailed behavior not recovered |
| `DA_Build_ServerRack` | Base server rack | Asset path |
| `DA_Build_ServerRackT2` | Tier 2 server rack | Asset path |
| `DA_Build_ServerRackT3` | Tier 3 server rack | Asset path |
| `DA_Build_ServerRackT4` | Tier 4 server rack | Asset path; help text says T4 racks need filtered water |
| `DA_Build_ServerRackT5` | Tier 5 server rack | Asset path; help text says T5 racks need softened water |
| `DA_Build_ServerWorkbench` | Builds and repairs server blades for mainframes | Asset path and explicit help text |
| `DA_Build_StorageRackS1` | Storage rack, size 1 | Asset path; storage module requirements in help text |
| `DA_Build_StorageRackS2` | Storage rack, size 2 | Asset path; storage module requirements in help text |
| `DA_Build_VendingMachine` | Vending machine | Asset path only; details not recovered |

## Additional buildable systems named by game help / reflected classes

These names occur in help text or reflected native class strings, but no matching `DA_Build_*` asset path was identified in the 17-path list. Treat them as confirmed game concepts, not confirmed catalog rows:

- Diesel generator (`BP_DCT_DieselGenerator` interactable Blueprint class).
- Air handler and chiller; an air distributor splits an air duct.
- Power strips / distributors with 3, 5 or 8 outputs; a junction feeds up to 3 racks.
- Network switch / hub; network switch provides cable fan-out.
- UPS and replaceable battery pack; a 30 kW UPS is referenced in a progression hint.
- Transformer and medium-voltage combiner for gas turbines.
- CDU, immersion tank, Cryo Plant, buffer tank, water softener, water manifold and cooling tower.
- Reverse-osmosis / pure-water support for high-tier liquid cooling.
- Mainframe (eight blade bays), blades, supply shelf, bot hub, technician workstation and cable junction.
- Solar panels, vending machines, supply shelves and wall revenue board are mentioned in game-domain strings; only the vending machine has a matching build-data path in the current inventory.
- `DA_Build_WallRevenueBoard` also occurs as a build-definition-style identifier in the string inventory, but its complete `/Game/DCT/Data/...` path was not among the 17 confirmed paths. Keep it as an additional candidate until its package reference is verified.
- An **AI pod** is visibly selectable in the Steam placement screenshot (`steam_00.jpg`) at a displayed $75,000 price, but no corresponding `DA_Build_*` path was recovered. Treat it as a screenshot-confirmed buildable concept with unverified demo availability.

## Hardware and blade catalog clues

The workbench UI reference shows chassis → role → parts → build. Each occupied slot requires a part. Help text identifies CPU, GPU and RAM parts; GPU blades can be flashed for Compute, Inference or Mining, while Storage blades hold drives. A mainframe has eight bays. A blade requires a free bay and is carried from the workbench to the mainframe. Exact chassis variants, part compatibility tables, prices and output values are not fully recovered.

The rack detail screenshot shows a T5 rack with 10 hardware slots, an output readout in tokens/s, power in watts, balance, mode, group, and a hardware inventory list. The screenshot's individual values are reference-state examples, not universal constants.

## Required Roblox data schema

Each reconstructed build definition should eventually have:

`Id`, `DisplayName`, `Category`, `Footprint`, `RotationSteps`, `Price`, `UnlockLevel`, `Prerequisites`, `UpgradeTo`, `MeshKey`, `Sockets[]`, `Capacity`, `Demand`, `OperatingCost`, `FailureProfile`, `PlacementRules`, `Description`, `EvidenceSource`, `Confidence`.

Keep unobserved fields unset. Do not convert asset names into guessed dimensions, prices or balance values. Roblox character rigs are a separate presentation layer; this catalog is for facility equipment and interactive systems.

## Next extraction gate

To finish the catalog faithfully, obtain an authorized export of `DA_DCT_BuildCatalog` and the 17 referenced `DA_Build_*` packages, or collect in-game build-menu/detail-panel observations for every row. The executable strings alone cannot expose serialized DataAsset properties.
