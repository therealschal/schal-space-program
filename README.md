# SCHAL SPACE PROGRAM

Minecraft Java 1.21.1 Fabric mod project.

## Current foundation

- Server-persistent player credits and professions.
- Job Terminal GUI with a first repeatable test cargo contract.
- Persistent citizen records with a low-frequency, budget-limited background schedule simulation.
- Split common/client source sets and Java 21 build.

The citizen records are currently data-only. Visible NPC entities, navigation, dialogue and crew behavior are planned for the next implementation steps.

## Development goal: implement the complete feature set first

The main development goal is to implement **all features planned for SCHAL SPACE PROGRAM** before treating the project as ready for its first full gameplay test. The features will be developed in smaller, connected modules, built and checked as we go, rather than added all at once.

Planned implementation order:

1. **Core systems:** persistent player data, credits, professions, contracts, rewards and the foundations of the NPC economy.
2. **NPC civilization and Axo:** visible NPC citizens, schedules, interactions, relationships, jobs, crew behavior and the Axo companion.
3. **Spacecraft and crews:** NPC-controlled ships, ship classes, walkable interiors, crew stations, ship systems, animations and passenger exterior camera.
4. **Space infrastructure:** Earth spaceports, elevator hangars, the orbital station, Moon bases, docking and ATC operations.
5. **Careers and transport:** player/NPC professions, refueling, cargo, trade, passenger services, tickets, ship ownership and fleet management.
6. **Emergencies and events:** crashes and wrecks, distress calls, rescue and medical operations, repairs, salvage, meteor showers, station blackouts, festivals and The Sky Armada.
7. **Multiplayer and optimization:** connect the systems, verify shared server state, control simulation budgets and improve performance.

This roadmap is a development target, **not a statement that these features are already implemented**. Each module must be added to the actual mod code and pass the build checks. The first complete gameplay test is intended after the planned feature set has been implemented and integrated. Smaller technical checks and development tests may still happen along the way.

## Walkable ships and performance

The ship-interior architecture is documented in [`docs/ship-interiors-performance.md`](docs/ship-interiors-performance.md). Large ships are planned as fully walkable interiors, with separate exterior travel state and a performance-budgeted interior simulation. This is a design plan; ship interiors are not implemented yet.

## Ship ownership, fleets and elevator hangars

The planned ship ownership and hangar system is documented in [`docs/ship-ownership-and-elevator-hangars.md`](docs/ship-ownership-and-elevator-hangars.md). Players will be able to own ships, manage a fleet, assign NPC pilots and crew, and store ships in underground hangars. Large elevator platforms raise ships from below the surface; the platform, hangar doors and safety locks animate in sequence. ATC clearance is still required before departure. This is planned, not implemented yet.

## Ship animations

The planned ship animation system is documented in [`docs/ship-animations.md`](docs/ship-animations.md). Every ship class will have state-driven animations for landing gear, doors and cargo bay doors/ramps. Animation states are synchronized for multiplayer, while visual interpolation runs client-side to keep server load low. This is planned, not implemented yet.

## Passenger transport and tickets

The passenger network is documented in [`docs/passenger-transport-and-tickets.md`](docs/passenger-transport-and-tickets.md). It covers scheduled NPC-piloted services between spaceports, the orbital station, Moon bases and outposts; passenger terminals and departure boards; tickets paid with credits; boarding and seat capacity; onboard travel; delays, cancellations and refunds. Players can travel as passengers or work as crew, but cannot pilot ships. This is planned, not implemented yet.

## Crew management and ship assignments

The crew-management plan is documented in [`docs/crew-management-and-assignments.md`](docs/crew-management-and-assignments.md). It adds a Crew Management Terminal for hiring and dismissing NPCs, persistent crew rosters, ship and role assignments, shift planning, wages, promotions, team presets and departure-readiness checks. The role catalogue includes command, navigation, engineering, mechanics, refueling, turret operation, security, cargo, passenger service, trade, medical, rescue, exploration, ATC and station operations. Every profession and crew role is available to players and NPCs except Captain / Ship Pilot, which is NPC-only. Players can therefore be Commander, Turret Operator, Mechanic, Medic, Navigator, ATC Controller, Trader and any other supported role; only the Captain must be an NPC. This is planned, not implemented yet.

## Axo career and passenger exterior camera

The planned Axo career system and passenger third-person exterior camera are documented in [`docs/axo-career-and-passenger-camera.md`](docs/axo-career-and-passenger-camera.md). Axo will be able to receive a job from the player or find one himself, earn credits from completed work, and use either a shared or personal account. Passengers will be able to switch from the ship's interior view to a rotating, zoomable exterior view while seated. These features are planned and not implemented yet.

## Moon, Earth spaceports and orbital station

The world and transport network are documented in [`docs/moon-and-spaceport-world.md`](docs/moon-and-spaceport-world.md). This covers the blocky lunar terrain, craters, mountains, resources and outposts; the Earth spaceport mini-city; the orbital station; the Moon spaceport; NPC-operated passenger and cargo routes; and performance rules. These locations and systems are planned, not implemented yet.

## ATC and hangar operations

The planned ATC profession and hangar-request workflow are documented in [`docs/atc-and-hangar-operations.md`](docs/atc-and-hangar-operations.md). **ATC is a profession for both players and NPCs.** Any authorized crew member can request a hangar; player or NPC controllers assign pads, handle queues, and issue landing and departure clearances. This is planned, not implemented yet.

## Refueler profession and ships

The refueler system is documented in [`docs/refueler-job-and-ships.md`](docs/refueler-job-and-ships.md). **Refueler is a profession for both players and NPCs**, with refueler ship classes, mobile fuel delivery, contracts, credits and profession XP. Ships are flown by NPC pilots; the player can work as part of the refueling crew. This is planned, not implemented yet.

## Crew life and ship systems

The crew and ship-systems plan is documented in [`docs/crew-life-and-ship-systems.md`](docs/crew-life-and-ship-systems.md). It covers crew schedules and relationships, walkable ship rooms, power management, life support, diagnostics, repairs, medical spaces and a ship computer. These features are planned, not implemented yet.

## Operations, emergencies and living civilization

The wider gameplay systems are specified in [`docs/operations-emergencies-and-civilization.md`](docs/operations-emergencies-and-civilization.md). This adds crash and wreck states, emergency radio and dispatch, rescue and medical fleets, mechanic and salvage work, NPC trade and cargo convoys, security contracts, reputation, galactic news, Moon rover expeditions, and large events including meteor showers, station blackouts, festivals and The Sky Armada. All professions are designed for both players and NPCs except Captain / Ship Pilot, which remains NPC-only. Dimensional Rifts are not part of the project.

## Build

Requires Java 21 and Gradle 8.10.2. Run `gradle build` from the repository root. GitHub Actions builds the mod on pushes and uploads an installable JAR artifact.

## First test

1. Install Fabric Loader for Minecraft 1.21.1 and Fabric API.
2. Put the built `schal_space_program-*.jar` into the `mods` folder.
3. Get the Job Terminal from the Functional Blocks creative tab, or use `/give @s schal_space_program:job_terminal`.
4. Right-click it, select a job, accept and complete the cargo test contract.
5. Use `/credits` to view your balance. Operators can use `/credits add <amount>`.

## NPC data test (operator)

- `/spp npc create Axo pilot`
- `/spp npc list`

Supported first-pass citizen professions: `cargo`, `mechanic`, `medic`, `security`, `pilot`, `explorer`.

The background simulation processes at most eight citizen records every 100 server ticks. It does not scan chunks, search for entities or run pathfinding. Citizen records are saved in the Overworld PersistentState and are shared by all players on the server.
