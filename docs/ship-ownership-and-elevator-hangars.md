# Ship Ownership, Fleet Management and Elevator Hangars

This document defines the planned player ship ownership system and large hangars with an elevator platform that raises ships from an underground bay to the surface, inspired by the feel of hangars in space simulation games. It is a design specification, not an implementation.

## 1. Player-owned ships

Players can acquire ships using in-game credits through ship dealers, spaceport terminals or approved contracts.

A ship record stores:
- Stable ship ID, owner UUID and ship model/class.
- Ship name and registration.
- Current location: hangar, landing pad, dock, route or service.
- Hull and system condition.
- Fuel and maintenance state.
- Cargo capacity and installed equipment.
- Assigned Captain (NPC pilot), Commander and crew manifest.
- Insurance/service coverage where supported by the economy.

Ships are persistent assets. Logging out does not delete them. In multiplayer, ownership and access permissions are checked by the server.

## 2. Fleet management terminal

A fleet terminal lets the owner:
- Open the Crew Management Terminal for detailed hiring, assignments, shifts, wages, qualifications and promotions.
- View all owned ships and their current locations.
- Rename ships and view registration details.
- Hire or assign a qualified NPC Captain, assign either the player or an NPC as Commander, and assign the remaining qualified crew. Players may personally fill non-pilot roles such as Turret Operator, Mechanic, Medic or Cargo Operator when qualified and when the station is available.
- Choose a ship for a supported contract or passenger/cargo service.
- Check fuel, damage, cargo, maintenance and readiness.
- Request a ship to be moved to an available hangar or pad.
- Store, retrieve or transfer a ship between supported owned facilities.
- Set access permissions for trusted players and crew.

A player-owned ship cannot depart for normal player-directed operations until both Captain and Commander positions are filled. The Captain is always a qualified NPC who flies the ship; the Commander may be the player or an NPC and issues operational orders. Players may also take other crew positions, such as Turret Operator, Mechanic, Medic, Engineer or Cargo Operator. NPCs can fill these positions too. A ship cannot be assigned to two active routes or contracts at once. A ship already in flight, under repair or reserved for another operation is marked unavailable with a clear reason.

## 3. Hangar elevator: ship rises from below

Large spaceports and selected orbital or lunar facilities can have a multi-level hangar built around a heavy-duty lift platform.

### Main layout

- **Underground storage bay:** The ship is stored below the landing deck, protected inside a large hangar chamber.
- **Elevator platform:** A wide, load-rated platform supports the ship's landing gear or designated support points.
- **Surface opening:** Reinforced hangar doors or a segmented roof open above the lift shaft.
- **Service access:** Crew corridors, stairs, maintenance rooms and control consoles connect to the lower bay and upper deck.
- **Safety perimeter:** Barriers and warning lights keep NPCs and players clear while the platform moves.

The lift is sized for a specific ship class and weight category. Small craft may use compact lifts; large merchant ships require heavy platforms or dedicated surface hangars.

### Retrieving a stored ship

1. The owner selects a stored ship at the fleet terminal or hangar console.
2. The system checks ownership/access, ship condition, elevator capacity and whether the lift is free.
3. The lower bay is prepared; nearby NPCs and players are asked to clear the platform.
4. The ship is positioned and secured on the lift platform.
5. The surface doors open and the elevator rises smoothly from the underground bay.
6. The platform locks at surface level and the ship is released for normal pre-flight checks.
7. The crew requests ATC clearance before departure.

The ship is visibly carried upward with the platform; it does not simply teleport to the surface.

### Storing or returning a ship

1. The ship receives an assigned elevator hangar and landing/deck clearance.
2. The NPC pilot aligns the ship with the raised platform and completes the landing sequence.
3. The landing gear and platform supports are checked; the ship is secured.
4. The surface doors close when the shaft is clear.
5. The platform descends into the underground bay.
6. The ship is marked as stored, and the hangar slot becomes occupied until retrieval.

If the ship is too large, damaged, or incompatible with the platform, ATC or the hangar system assigns a suitable surface hangar or landing pad instead.

## 4. Elevator controls and animation

The elevator has explicit synchronized states:
- IDLE_AT_BOTTOM
- BAY_PREPARING
- SHIP_SECURING
- SURFACE_DOORS_OPENING
- RAISING
- LOCKING_AT_TOP
- IDLE_AT_TOP
- SHIP_RELEASE
- SURFACE_DOORS_CLOSING
- LOWERING
- LOCKING_AT_BOTTOM
- FAULT / MAINTENANCE

Movement should be smooth and visually continuous. Doors, warning lights, platform locks, support clamps and status indicators animate in sequence. Sound and optional subtle effects can communicate movement without excessive particles.

The server owns the elevator state and validates every transition. Clients render the lift motion locally from synchronized start/target states. The platform must not move while a ship or character is in an invalid or unsafe position.

## 5. Safety, faults and recovery

- The elevator cannot move while the ship is unsecured or the platform is obstructed.
- The shaft doors cannot close through a ship, player or NPC.
- A power fault pauses movement and reports the lift's current state.
- A damaged lift can be locked out until a mechanic completes repairs.
- Emergency stop halts the platform safely; it does not delete or relocate the ship.
- If the lift is unavailable, the ship remains stored or is directed to a compatible surface hangar.
- Crew and ATC receive clear status messages when the elevator is occupied, blocked or under maintenance.

## 6. Hangar variants

- **Compact lift hangar:** Small shuttle or fighter elevator.
- **Standard ship lift:** Medium transport and utility ships.
- **Heavy cargo elevator:** Large merchant and cargo ships, with reinforced platform and larger shaft.
- **Surface hangar:** For ships too large or unsuitable for underground storage.
- **Orbital docking bay:** Uses docking clamps and retractable access bridges where a ground-style elevator is unsuitable.

Not every facility needs an elevator. Spaceports can mix underground lift hangars, ordinary hangars and open landing pads.

## 7. Multiplayer and performance

- Ship ownership, hangar reservations, lift state and platform occupancy are server-authoritative.
- Each ship and elevator uses a stable ID.
- Only one operation can reserve a lift at a time.
- Clients receive state transitions and interpolate the platform animation.
- NPCs near an active hangar use normal movement; distant hangars simulate storage and service status abstractly.
- The lift should be implemented as a controlled moving platform/ship presentation, not by repeatedly teleporting a large ship block structure every tick.
- Collision, passenger safety and ship support need dedicated tests before large ships are enabled.
- No constant chunk-wide entity scans or per-frame server simulation.

## 8. Integration

This system connects to:
- ATC hangar requests, landing clearance and takeoff clearance.
- Ship landing gear, doors and cargo bay animations.
- Fleet ownership, credits and ship dealers.
- NPC-only pilots and crew assignment/readiness.
- Mechanics, maintenance, refueling and cargo operations.
- Passenger terminals and scheduled services.
- Spaceport expansion and multiplayer permissions.

## 9. Suggested implementation order

1. Add persistent ship ownership and ship registry data.
2. Add a fleet terminal with a basic ship list.
3. Add hangar reservations and ship location states.
4. Prototype one small elevator with a simple test platform.
5. Add door, warning-light and platform animations.
6. Add ship securing, obstruction checks and emergency stop.
7. Connect NPC pilot landing and ATC clearance.
8. Add different elevator sizes and larger ship classes.
9. Add fleet transfers, maintenance and access permissions.

## Status

**Planned, not implemented:** player-owned ships, fleet management, underground storage bays, elevator platforms, lift animations, hangar safety checks and integration with ATC. The current mod does not yet contain functional ships or hangars.
