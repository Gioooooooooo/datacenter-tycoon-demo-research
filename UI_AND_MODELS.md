# UI and Asset Evidence

## Recovered project UI identifiers

- `DatacenterCard`, `DatacenterCell`
- `ContractsCard`, `ContractsInfoBody`, `ContractsInfoTitle`, `ContractsTitle`, `ContractsCount`, `ContractsEmpty`
- `ResearchBox`, `ResearchRow`, `ResearchTipBody`, `ResearchTipTitle`
- `Kpi_Reputation`, `CloudContracts`, `MaxContracts`, `MinReputation`, `SpareMinReputation`
- `CoolingSummary`, `CoolingTable`

## Visible screen concepts referenced by help/localization strings

- Datacenter hall / location view and rack view.
- Flatscreen interface for projects, models, product income, and AI platform management.
- Contracts board with offers, active contracts, SLA, pay, and reputation.
- Market ticker for cloud pay, AI platform demand, and coin prices.
- Research and Model Lab screens.
- Staff / company menu for ops manager, developers, researchers, marketing, and project managers.
- Rack/hardware details for blade role, power, cooling, storage, and cabling.

These are named or described by embedded text. The live user profile also confirms audio, input, HUD, subtitle/accessibility, tutorial, AI-information, FOV, and graphics settings (see `LIVE_RUNTIME_OBSERVATIONS.md`). The exact screen composition and navigation are not yet captured from a valid game-frame image.

## Models and meshes

The binary contains identifiers including `CpuMesh` and 14 `/Game/DCT/Art/Meshes/SM_DCT_*` package-path references for cable clips/plugs/sockets, cable shelves, a battery pack, a power combiner, a supply shelf and cable core. These are path strings only; mesh geometry, vertex counts, materials, collision, LODs and previews remain unavailable until the IoStore payload can be mounted. See `ASSET_PATH_INVENTORY.md` and `EQUIPMENT_VISUAL_REFERENCE.md` for the exact path list and equipment-only modelling notes.

## Screenshots

- `Screenshots/Splash.png`: converted from the installed `AITycoon/Content/Splash/Splash.bmp` (640×320). This is the shipped splash image, not a gameplay screenshot.
- The demo is confirmed running and responsive in `L_StarterDatacenter`, level 1. The latest inspected runtime samples still report one world thing and zero cables; no construction action has been recorded. A desktop capture attempt returned the ChatGPT desktop rather than game pixels, so no invalid image is labelled as a gameplay screenshot. The executable contains 36 `/Game/DCT/` asset-path references, but the main IoStore archives are locked pending an authorized AES key. No 3D model geometry or texture payload has been extracted yet.
- Steam reference screenshots are now indexed in `GAMEPLAY_UI_REFERENCES.md`: placement, rack details, Agent Ops, cable tool, facility overview, generator repair, workbench and mainframe bay. They are not presented as live captures of this demo session.
- The Roblox port will use Roblox characters for people/NPCs. Character-body extraction is out of scope; the remaining visual work concerns equipment, facility layout, cable/cooling infrastructure and UI behavior.
