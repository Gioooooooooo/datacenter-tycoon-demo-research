# Construction, placement and cable-routing rules

## Construction / placement

- Building placement uses a floor grid; the in-game placement prompt exposes place, rotate and confirm/done actions. A reference screenshot shows `LMB Place`, `R/T Rotate`, and `RMB Done` while placing an AI pod.
- Built equipment can be moved and sold. Upgrade help says the upgrade key upgrades a rack to the next tier in place, and upgrades a power strip or junction to the next size.
- A floor/area blueprint can be created by clicking two floor corners. It captures equipment inside the selected area, installed rack parts and cables between included objects. Cables connected to external objects remain connected to the external side and must be plugged again when placing the blueprint.
- Equipment has a maximum cable length constraint. The game help explicitly reports `Cable too short for this route` and supplies the maximum as a runtime parameter; the numeric max is not embedded in that message.
- A separate tutorial/help statement recommends keeping generators and coolers close to their racks because cables have a maximum length.
- A new floor can preserve equipment and its previous positions; cable connections and routing constraints still matter.

## Cable tool interaction

- Cables self-route between compatible sockets. A player can carry a cable and lay it along a chosen path, or use the cable tool to display route points and edit a laid cable's points.
- The help text describes a straighten action; holding it invokes automatic routing.
- Aimed socket interaction takes a cable and plugs it into the socket. Existing occupied sockets reject another cable (`A cable is plugged in here already`).
- Runtime/static identifiers identify separate stages: gather socket cells, find a cell path, plan automatic/manual route, test blocked cells/masks, build route geometry/tubes, place straps, lay lanes, update layout, show route, and tick the cable component. These names establish the likely pipeline, not the exact pathfinding algorithm.
- Cable type families include power, air, network, cooling/water and drain-like services. Help text says hoses run at the bottom of a cable shelf, power in the middle, network on top. A pipe/cable shelf allows power, air and network cables to cross over its top level.

## Distribution and graph constraints

- A cable junction feeds up to three racks. A power strip splits one power input into 3, 5 or 8 outputs. Each strip/junction has a kW carrying limit; overloading slows downstream racks. Upgrading increases the carrying capacity.
- A network switch provides equivalent fan-out for network cables.
- A generator or air handler has one output; a distributor is used to feed multiple racks.
- A power combiner accepts two power sources and joins them into one downstream line.
- A water manifold behind a CDU feeds several racks. The CDU has separate water input/output, power and drain connection requirements in the help text.
- A mainframe needs its own power line and network connection; it is not just another blade plugged into a rack.
- A rack runs only when switched on and supplied with power, air/cooling and network. Liquid-cooled racks can additionally require a water connection.
- A network cable routed immediately beside a power cable increases network-loss frequency through interference.
- A UPS placed between a generator and its racks bridges a generator outage with its battery; every bridged second wears the battery.

## Quantitative observations from Steam reference image

One cable-tool screenshot shows a selected power cable with these live UI fields:

- Route length: **16.4 m / 20.0 m** (20 m is the displayed limit for that cable instance).
- Cable carrying capacity: **145.5 kW**.
- Load in use: **66.2 kW**.
- Connection/occupancy indicator: **2/5**.
- Context actions: plug in, lay cable here, take the last point up, drop it.

These are a single reference-state sample. Do not generalize 145.5 kW or 20 m to every cable class; other cable types/tiers may differ.

## Roblox implementation model

Represent each cable as a typed graph edge between socket nodes, with a rendered polyline independent of simulation. Keep these fields separate:

`CableId`, `CableType`, `SourceSocket`, `TargetSocket`, `Waypoints`, `Length`, `MaxLength`, `Capacity`, `CurrentLoad`, `Lane`, `IsConnected`, `IsValid`, `InterferenceRisk`.

Validation sequence: compatible socket types → socket free → route cells valid → route length ≤ class max → graph reachability → capacity/load checks. The visual route should be smoothed after the cell path is selected; do not use visual spline length as the authoritative route-cell cost unless measurement confirms that behavior.

## Still unknown

Exact grid spacing, footprint dimensions, socket offsets, rotation snapping, cable length by type/tier, route cell costs, obstacle clearance, spline tension, strap spacing, lane collision rules, junction capacity curves, overload slowdown curve, interference probability, and refunds. These must remain tunable/unset until observed or extracted from authorized asset/function data.
