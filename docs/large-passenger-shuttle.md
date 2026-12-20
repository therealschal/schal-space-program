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

### Stage 3 — summon item and arrival
- Add a dedicated shuttle-call item. Using it requests a shuttle; it does not place a miniature ship or instantly spawn the vehicle beside the player.
- The shuttle approaches from above, descends to a safe nearby landing position, deploys its landing gear and opens the boarding ramp.
- The player boards; the NPC pilot remains responsible for flying.

### Stage 4 — Overworld-to-Moon journey
1. The NPC pilot closes the ramp and prepares the shuttle for departure.
2. The shuttle takes off and climbs into the sky.
3. At the transition point, the game transfers the shuttle and its passengers from the Overworld to the space/Moon travel stage.
4. **For the first version, use Minecraft's normal dimension-loading screen.** Do not build a custom loading-screen interface or custom destination artwork yet.
5. After the Moon dimension has loaded, resume the journey with the shuttle in lunar approach.
6. The shuttle descends, lands at the selected lunar spaceport and opens its ramp so passengers can leave.

The loading transition is allowed to take time; a stable dimension change is more important than pretending the journey is one uninterrupted render. Keep the shuttle and passenger state consistent across the transfer, and avoid leaving passengers behind or duplicating the vehicle.

### Stage 5 — later refinements
- 10–15 usable passenger seats, crew stations, luggage/cargo storage.
- Exterior camera while the NPC pilot remains in control.
- ATC clearance, tickets, schedules, station/spaceport integration.
- Optional custom loading screen with an original image of the destination city (for example, Lunaria) and flight-status text. This is a later visual upgrade; it is not required for the first working route.

## Performance and multiplayer

- Vehicle movement and passenger state must be server-authoritative.
- Keep rendering client-side and avoid per-tick expensive geometry generation.
- Use bounded interactions and a small number of synchronized vehicle states.
- Ensure the entity can be tracked by nearby players in multiplayer.
- Dimension transfer must preserve passenger membership and vehicle identity in multiplayer.

## Current implementation status

- Added an original OBJ blockout mesh at `assets/models/schal_passenger_shuttle.obj` with a matching MTL material file. It establishes the large silver-grey shuttle silhouette, sloped cockpit, cabin windows, swept wings, twin cyan engine nacelles, tail, landing gear and closed rear ramp panel.
- The OBJ is an editable source model, not yet a Minecraft entity renderer. It is not yet visible in-game.
- The in-game entity, Minecraft-compatible model conversion/renderer, detailed walkable interior, summon item, NPC pilot, dimension transition and flight route still need to be implemented and tested.
