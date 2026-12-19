# Ship interiors and performance architecture

Status: design decision for the implementation roadmap. This document describes the intended architecture; it is not a claim that walkable ships are implemented yet.

## Player experience

Large ships must be real walkable spaces. A player should be able to:
- Walk freely through corridors and rooms while the ship is travelling.
- Visit the bridge, crew quarters, cargo bay, medical bay, workshop and engine room when that ship class contains them.
- Use doors, ladders, terminals, beds, storage, consoles and workstations.
- Meet NPC crew members and perform jobs inside the ship.
- Play in multiplayer: every passenger sees the same ship state, doors, cargo and crew.

The player is never required to pilot the ship. NPC pilots handle navigation and travel.

## Recommended technical direction

Do not move a huge collection of Minecraft blocks every tick to simulate a moving ship. Repositioning thousands of blocks and entities would be expensive and risks player/entity desynchronisation.

Instead, separate the ship's exterior travel state from its walkable interior:

1. **Exterior ship actor** – a lightweight server entity/state in the Overworld, orbit or Moon area. It stores ship ID, class, route, position, health, destination and travel status.
2. **Shared ship-interior space** – one dedicated interior dimension/space for all ships, with each ship assigned its own isolated, protected region. The interior is built from ordinary Minecraft blocks so walking and collision use familiar mechanics.
3. **Boarding links** – hatches, docking airlocks and boarding points connect the exterior location to the correct ship interior. Entering/exiting is a controlled server-side transfer; the ship's interior does not need to be physically dragged through the world.
4. **Ship state synchronization** – cargo, doors, power, damage, crew, passengers and job stations are authoritative server data keyed by ship ID. All players aboard the same ship share this state.
5. **Travel presentation** – the exterior actor moves along its NPC-piloted route. Interior windows and navigation displays read that ship's current route and surroundings. A later rendering layer can improve the outside view without changing the walkable interior simulation.

This is a recommended starting architecture, not a final limitation. A prototype should verify dimension transfer, multiplayer behavior, portal/airlock presentation and compatibility before the system is locked in.

## Performance rules

- Never tick every ship interior continuously just because it exists.
- Fully simulate only the ship interiors with players aboard, plus a small configurable nearby-activity budget.
- Empty distant ships use saved data and coarse travel simulation; no pathfinding or per-NPC AI.
- NPC crew use simple schedules while far away. Detailed navigation and interactions activate only near players.
- Update ship route and status on intervals, not every frame.
- Use block-based rooms and compact state data; avoid thousands of independent moving block entities.
- Keep particles, animated machinery, active projectiles and physics debris capped.
- Crash physics should affect a limited number of important ship parts. Once wrecked, most debris becomes static.
- Provide performance settings for active interiors, crew AI distance, ship traffic and visual effects.
- Profile server tick time and client frame time with small, medium and large ship test scenes before increasing NPC or ship counts.

## Prototype order

1. Build one small test ship interior with a bridge, corridor and crew room.
2. Verify walking, jumping, doors, ladders and collision.
3. Add two-player boarding and shared state tests.
4. Add an exterior ship actor and an NPC-driven route while players remain inside.
5. Add a large cargo ship interior and measure performance.
6. Only then add NPC crew schedules, power systems, cargo handling, damage and rescue gameplay.

## Important implementation boundary

The current repository contains the Fabric foundation, job terminal, credits and persistent citizen data. It does not yet contain a ship interior dimension, boarding links, ship entities or walkable ships. Those systems must be implemented and tested in later commits.
