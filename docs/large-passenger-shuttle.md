# Large Passenger Shuttle Model and First Moon Route

## Goal

Create an original, in-mod passenger shuttle that can later carry the player from the Overworld to the Moon without commands. The shuttle is a real in-game vehicle entity, not a decorative image or an external-mod dependency.

This document defines the first vehicle model and its implementation order. It is a target specification; it does not claim that the vehicle entity or flight system is already implemented.

## Vehicle concept

- Class: large passenger shuttle / short-range spaceplane.
- Capacity: 10–15 passengers, plus an NPC pilot and optional crew.
- Visual identity: silver-grey metal hull, dark cockpit glazing, restrained cyan engine and status lights.
- Silhouette: broad central fuselage, two short swept side wings, twin rear engine nacelles, raised cockpit at the front, and a vertical tail fin.
- Scale target: approximately 15–19 blocks long and 11–14 blocks wide, adjusted after in-game model testing.
- No external model or world-generation mods.

## Model layout

1. **Nose and cockpit**
   - Sloped, recognizable nose.
   - Wide front windscreen with dark blue-grey glass.
   - Pilot seat and simple instrument panel.
2. **Passenger cabin**
   - Walkable interior, target capacity 10–15.
   - Two seat columns with a center aisle.
   - Side windows and overhead cabin lighting.
3. **Boarding**
   - One side or rear boarding ramp.
   - Ramp has closed and deployed states.
4. **Flight hardware**
   - Two rear engine nacelles with cyan emissive details.
   - Landing gear with retracted and deployed states.
   - Short wings and tail surfaces.
5. **Exterior details**
   - Panel seams, access hatches, landing lights and subtle service markings.
   - No real-world company logos or copied ship designs.

## Implementation stages

### Stage 1 — visible vehicle model
- Add a dedicated shuttle entity type and client renderer.
- Build the hull from original model cuboids/mesh parts.
- Render the shuttle in-world with a sensible hitbox and shadow.
- Keep the first pass static and prioritize a stable build.

### Stage 2 — boarding and interior
- Add interaction to board and disembark.
- Add a walkable passenger interior and seat positions.
- Add ramp animation/state.

### Stage 3 — NPC flight and Moon route
- NPC pilot owns flight control; the player rides as passenger.
- Add a simple Overworld departure and Moon arrival flow.
- Add landing gear and engine effects.
- Avoid requiring commands for the normal passenger journey.

### Stage 4 — later refinements
- 10–15 usable passenger seats, crew stations, luggage/cargo storage.
- Exterior camera while the NPC pilot remains in control.
- ATC clearance, tickets, schedules, station/spaceport integration.

## Performance and multiplayer

- Vehicle movement and passenger state must be server-authoritative.
- Keep rendering client-side and avoid per-tick expensive geometry generation.
- Use bounded interactions and a small number of synchronized vehicle states.
- Ensure the entity can be tracked by nearby players in multiplayer.

## Current implementation status

- Added an original OBJ blockout mesh at `assets/models/schal_passenger_shuttle.obj` with a matching MTL material file. It establishes the large silver-grey shuttle silhouette, sloped cockpit, cabin windows, swept wings, twin cyan engine nacelles, tail, landing gear and closed rear ramp panel.
- The OBJ is an editable source model, not yet a Minecraft entity renderer. It is not yet visible in-game.
- The in-game entity, Minecraft-compatible model conversion/renderer, detailed walkable interior, animated ramp, NPC pilot and flight route still need to be implemented and tested.
