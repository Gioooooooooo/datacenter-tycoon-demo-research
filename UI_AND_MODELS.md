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

The binary contains identifiers including `CpuMesh` and other hardware/graphics metadata. Actual static/skeletal mesh package paths, vertex counts, materials, and previews remain unavailable until the IoStore asset index is parsed with compatible tooling.

## Screenshots

- `Screenshots/Splash.png`: converted from the installed `AITycoon/Content/Splash/Splash.bmp` (640×320). This is the shipped splash image, not a gameplay screenshot.
- The demo is now confirmed running and responsive, and its own telemetry log has been inspected. The current recorded state is the main menu with zero placed things and zero cables. A desktop capture attempt returned the ChatGPT desktop rather than game pixels, so no invalid image is labelled as a gameplay screenshot. No 3D model geometry or texture payload has been extracted yet.
