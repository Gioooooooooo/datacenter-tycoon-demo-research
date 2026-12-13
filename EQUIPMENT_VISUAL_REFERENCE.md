# Equipment visual reference for Roblox modelling

## Scope

Use Roblox avatars/NPCs for all people and mascots. Do not extract original character bodies, skeletons, clothing, faces or animation. This file describes only facility equipment, equipment UI and cable infrastructure visible in Steam reference imagery or named by embedded asset paths.

## Model families

| Family | Evidence / visual cues | Roblox modelling notes |
|---|---|---|
| Server racks | `steam_01`, `steam_03`, `steam_08`, `steam_14`, `steam_15`, `steam_21`; rack tiers and 10-slot T5 panel sample | Modular cabinet; front venting, status screen, service sockets, tier-specific trim and swappable blade/part visuals |
| Storage racks | `steam_13`, `steam_14`, `steam_21`; white stacked tower-like equipment | Separate silhouette from compute racks; expose capacity/controller/drive status in panel |
| Mainframes / blades | `steam_11`; eight blade bays | Larger chassis with eight clearly addressable slots and insert/pull interaction |
| Generators | `steam_06`, `steam_07`, `steam_13`; generator repair help | Industrial cabinet, exhaust/venting, service hatch, fuse/condition interaction |
| Transformers | `steam_13`, `steam_17`, `steam_19`; HV→MV and MV→LV panels | Industrial electrical cabinet, warning decals, insulators, cable lugs and live kW/efficiency display |
| Cooling equipment | `steam_06`, `steam_13`, `steam_14`; chillers, pumps, towers and CDU/immersion concepts | Distinguish air-side fans/filters from liquid-side pipes, pumps and reservoirs |
| Cable trays / shelves | `steam_08`, `steam_09`, `steam_14`, `steam_21`; `SM_DCT_CableShelf` path | Modular overhead tray and floor raceway; visible separate lanes for hose, power and network |
| Cable connectors | `SM_DCT_CableClip`, `SM_DCT_CablePlug`, `SM_DCT_CablePlug_HV`, `SM_DCT_CableSocket_*`, `SM_DCT_SvcCableCore` | Reusable connector kit; colour/type-code service lines; socket compatibility is data-driven |
| Power combiner | `SM_DCT_PowerCombiner` path and `steam_13` | Cabinet with two source inputs and one output, clear electrical warning labels |
| Battery / UPS | `SM_DCT_ItemBatteryPack` path and UPS help text | Replaceable battery module with condition indicator; UPS bridges eligible generator outages |
| Workbench | `steam_10` | Chassis build station with CPU/GPU/RAM slot previews and part purchase list |
| Staff workstation | `steam_12` | Desk, monitors and cable routing are useful references; use Roblox characters if staff are visible |

## Verified embedded mesh paths

The executable contains these mesh path references. They are path strings only; geometry, materials, collision and LOD payloads have not been extracted:

- `SM_DCT_CableClip`
- `SM_DCT_CablePlug`
- `SM_DCT_CablePlug_HV`
- `SM_DCT_CableShelf`
- `SM_DCT_CableSocket_Air`
- `SM_DCT_CableSocket_Cooling`
- `SM_DCT_CableSocket_Data`
- `SM_DCT_CableSocket_HV`
- `SM_DCT_CableSocket_MV`
- `SM_DCT_CableSocket_Power`
- `SM_DCT_ItemBatteryPack`
- `SM_DCT_PowerCombiner`
- `SM_DCT_SupplyShelf`
- `SM_DCT_SvcCableCore`

Full paths are in `ASSET_PATH_INVENTORY.md`.

## Visual hierarchy

- Use readable status displays on racks and major infrastructure equipment.
- Make socket types visually distinct: power, HV/MV, network/data, air and cooling/water.
- Keep cable routing readable at floor level and on overhead trays; avoid hiding every service connection inside decorative geometry.
- Use hazard stripes and warning decals sparingly around transformers/generators.
- Facility aisles should remain walkable and provide access to rack fronts, repair hatches and service panels.
- Prioritize silhouettes and interaction affordances over exact proprietary mesh replication while package payloads remain unavailable.

## Evidence limitations

Steam screenshots may depict later progression or the full game. They are useful as visual inspiration, not proof of demo unlocks or exact dimensions. The installed IoStore asset payload is still locked; no original mesh export is claimed.
