# Passenger transport, tickets and boarding

## Goal

Create a living passenger transport network between the Overworld spaceports, orbital station, Moon spaceports and smaller outposts. NPC pilots operate all passenger ships. Players can travel as passengers or work as crew, but cannot take control of the ship.

## 1. Routes and services

- Passenger routes connect major spaceports and stations, with smaller stops added where suitable.
- Services have a route, destination, planned departure window, estimated travel time, ship class and operating status.
- Routes can be regular scheduled services, limited services, charter flights or emergency transport.
- NPC operators can temporarily suspend, delay or reroute services because of weather/space conditions, ship damage, fuel shortages, traffic or station incidents.
- Distant routes use abstract simulation; ships near players use visible travel and docking behaviour.

## 2. Passenger terminal and timetable

- Spaceports and stations have passenger terminals with a departure board.
- The board displays destination, route, ship, departure estimate, gate or hangar, status and ticket availability.
- Status examples: boarding, on time, delayed, cancelled, departed, diverted and arrived.
- Players can inspect a service before buying a ticket.
- NPC passengers use the same service data and can queue, board, wait during delays and disembark.

## 3. Tickets and fares

- Tickets are purchased with the project's credits.
- Fare depends on route distance, ship class, service type and optional comfort level.
- A ticket records passenger UUID, service ID, origin, destination, fare and travel status.
- Tickets can be digital entries in the player's travel interface or physical ticket items; the implementation may choose one canonical system and show it in both interfaces.
- Refunds follow clear rules for cancelled services and major operator-caused changes.
- Avoid real-money purchases and avoid making travel dependent on paid content.

## 4. Boarding and seat assignment

- When boarding opens, passengers are directed to the assigned gate, hangar or airlock.
- A ticket is checked against the service and passenger before boarding.
- Ships may have passenger capacity, seat classes and accessible spaces.
- NPC crew guide passengers and close the boarding process before departure.
- Players can walk through the passenger areas of supported ships and choose an available seat.
- Boarding links transfer the player into the correct ship interior and preserve the ship ID and passenger record.
- If a service is full, the terminal offers another departure rather than allowing unlimited passengers.

## 5. Onboard experience

- Passenger ships include seats, corridors, windows, information displays and basic amenities appropriate to their class.
- The ship display shows route, destination, estimated arrival and relevant service announcements.
- Passengers can switch between interior view and the planned third-person exterior passenger camera while seated.
- Players can leave their seat and walk around permitted interior areas when the ship design and safety state allow it.
- Crew members perform routine checks and respond to delays or incidents.
- The player remains a passenger; NPC pilots retain all flight control.

## 6. Delays, cancellations and incidents

- A damaged or unavailable ship can delay or cancel a service.
- ATC can hold departures or assign a different hangar.
- Emergency transport receives priority according to the emergency dispatch rules.
- Passengers receive an explanation and updated estimate where possible.
- For cancelled services, players can request a refund or transfer to another service.
- If a ship makes an emergency landing, passengers follow a safe disembarkation flow and may receive a replacement transport contract or service.

## 7. Passenger jobs and NPC economy

- Player jobs can include passenger assistant, terminal worker and onboard service crew as extensions of the existing profession framework.
- NPCs buy tickets, travel for work or personal routines, and create demand on routes.
- Passenger demand can influence service frequency and ship size, but must be bounded so NPC populations do not create unbounded queues or entities.
- Operators earn credits from completed passenger services; player crew members earn contract rewards and profession XP for assigned duties.
- NPC passengers are simulated as records while far away and only spawned or represented in detail near active locations.

## 8. Multiplayer and performance

- The server owns tickets, passenger capacity, boarding permissions, service status and ship assignment.
- Passenger records use stable player/NPC IDs and service IDs.
- Clients receive only relevant nearby service and boarding updates.
- Distant passenger journeys are advanced in coarse steps without spawning ships or NPCs across unloaded chunks.
- Boarding and disembarking are validated server-side to prevent duplicate passengers or seats.
- Provide limits for active services, visible passengers and queue sizes.

## 9. Integration

This system connects to:

- NPC pilots and ship route simulation.
- ATC hangar requests and departure clearances.
- Walkable ship interiors and passenger camera.
- Spaceport and station terminals.
- Credits, contracts, reputation and NPC economy.
- Medical and rescue transport for emergencies.

## Implementation status

This is a design specification. Passenger terminals, ticketing, scheduled services and passenger boarding are not implemented yet.
