# Ship animations

## Goal

Every spaceship in SCHAL SPACE PROGRAM uses visible, state-driven animations for its landing gear, doors and cargo bay. This applies to every ship class, from small shuttles and fighters to cargo ships, medical ships, rescue ships, carriers and battleships. The exact parts and animation length may vary by ship design, but the shared behaviour should remain consistent.

## 1. Landing gear

- Landing gear deploys before a landing and retracts after takeoff when the ship is safely airborne.
- The animation moves each landing leg or wheel from its stored position into its deployed position.
- Ship designs may use different numbers and shapes of landing supports.
- A ship must not be treated as ready to land until its gear deployment state is complete, unless the ship class is explicitly designed to land without conventional gear.
- Damaged gear can be marked as stuck, partially deployed or unavailable; the ship's landing logic must respect that state.
- NPC pilots coordinate gear deployment with ATC clearance and the ship's landing sequence.

## 2. Doors and airlocks

- Passenger doors, crew hatches, airlocks and service doors have open, closed and moving states.
- Doors animate smoothly and only allow boarding or exiting when the opening is sufficiently clear.
- Airlocks and exterior hatches respect the ship's pressure and life-support state. In unsafe conditions, the system warns the crew and prevents normal opening.
- Door access can be restricted by ship permissions, crew role or an emergency override.
- Boarding links to walkable ship interiors must stay synchronized with the visible door state.

## 3. Cargo bay and cargo doors

- Cargo bay doors animate open for loading, unloading, inspection and authorized maintenance.
- The cargo system checks that the ship is landed or docked and that the loading area is safe before normal cargo operations begin.
- Cargo doors close after operations and before departure. The ship should not receive normal takeoff readiness while a required cargo door is still open.
- Large ships may have multiple cargo doors, ramps, lifts or side-loading mechanisms, each with its own animation state.
- Cargo workers and NPC crews use the same door and cargo-operation rules as players.

## 4. Shared animation state

Each animated ship part uses a small synchronized state, such as:

- CLOSED / RETRACTED
- OPENING / DEPLOYING
- OPEN / DEPLOYED
- CLOSING / RETRACTING
- JAMMED / DAMAGED, where applicable

The server owns the authoritative state and broadcasts changes to nearby clients. Clients render the animation locally between the start and target states. This keeps all players seeing the same ship configuration without sending constant position updates for every animation frame.

## 5. Ship-specific animation profiles

Each ship class provides an animation profile describing which parts exist, their model pivots, target positions, timing and allowed transitions. Not every ship needs identical geometry: a fighter may have compact landing legs and a small hatch, while a merchant ship may have large landing gear, a boarding ramp and several cargo bay doors.

Animation profiles must be data-driven where practical so new ships can reuse the system without duplicating core logic.

## 6. Multiplayer and performance

- Animation state is synchronized by ship ID and part ID.
- Only state transitions are sent over the network; clients interpolate the visual movement.
- Animation rendering is client-side and must not run a separate ship simulation.
- Nearby and occupied ships receive full visual detail; distant ships may use simplified visuals or skip intermediate animation frames.
- Avoid excessive particles, ticking block entities and per-frame server work.
- The system must work with NPC-piloted ships and player passengers/crew. Players do not gain ship-piloting control.

## 7. Integration

The animation system integrates with:

- NPC pilot landing and takeoff routines.
- ATC hangar assignment and landing/takeoff clearance.
- Passenger boarding and walkable ship interiors.
- Cargo contracts and cargo operator jobs.
- Refueler, rescue, medical and mechanic ships.
- Crash and damage systems, including jammed or damaged mechanisms.

## Implementation status

This document is a design specification. The animations, ship models and synchronized runtime system are not implemented yet.
