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

These are named or described by embedded text; the exact screen composition and navigation are not yet captured from a live session.

## Models and meshes

The binary contains identifiers including `CpuMesh` and other hardware/graphics metadata. Actual static/skeletal mesh package paths, vertex counts, materials, and previews remain unavailable until the IoStore asset index is parsed with compatible tooling.

## Screenshots

- `Screenshots/Splash.png`: converted from the installed `AITycoon/Content/Splash/Splash.bmp` (640×320). This is the shipped splash image, not a gameplay screenshot.
- No gameplay UI or 3D model screenshots have been captured. Attempts to launch the game through the bootstrapper, direct Shipping executable, and Steam app launch did not leave a game process running in the observed session.
