# Operations, emergencies and a living space civilization

This document extends the SCHAL SPACE PROGRAM design with the operational systems already planned for the universe. These are specifications, not implemented gameplay yet.

## 1. Crash events and dynamic wrecks

### Event types
- Emergency landing: a ship reaches a landing area in a damaged state.
- Engine or power failure: a ship loses normal movement or selected systems and requests assistance.
- Runway or landing-pad incident: a ship cannot complete a normal landing.
- Mid-air or orbital collision: two ships or a ship and an obstacle create an emergency.
- Space wreck: a disabled ship drifts or remains stranded in orbit.

### Wreck state
A crash creates a persistent wreck record containing ship ID, location, damage state, crew status, cargo state and rescue status. Nearby wrecks may show damaged hull sections, detached major components, cargo containers, smoke and sparks. Surviving NPCs can wait at a safe point or escape pod and send a distress call.

To protect performance, only a limited number of important parts become separate physics objects. Small debris is capped, distant incidents are simulated abstractly, and settled wrecks become mostly static scenery with interactive salvage points.

## 2. Emergency radio and dispatch

- Players and NPC ships can send distress calls.
- Calls contain a location, ship identity, emergency category, urgency and known crew/cargo status.
- A dispatch terminal at a spaceport or station lists active incidents.
- Rescue, medical and mechanic teams can accept or be assigned to incidents.
- The caller receives status updates: received, team assigned, en route, on scene, rescued or closed.
- Emergency calls can request medical help, towing, firefighting-style support, repairs or evacuation.

Emergency traffic is coordinated with ATC. Emergency ships receive priority, but the system must still check whether a destination pad or hangar is suitable.

## 3. Rescue professions and rescue fleet

### Rescue Worker
Available to players and NPCs. Tasks include accepting rescue contracts, locating a beacon, reaching a wreck, helping survivors board an evacuation craft, recovering important cargo and reporting mission completion. Rewards include credits, rescue XP and reputation.

### Rescue ships
- Rescue Shuttle: small crew and a few survivors.
- Rescue Transport: larger evacuation capacity and equipment storage.
- Search-and-Rescue Vessel: longer-range search equipment and a larger crew.

NPC pilots fly the ships. Players may join as rescue crew and perform the rescue work, but do not pilot ships.

## 4. Medical profession and medical ships

Medic is available to players and NPCs. Medical crews can respond to distress calls, assess NPC patients, transport them to a station clinic or Moon medical facility, and restock supplies.

Planned ship classes:
- Medical Shuttle for urgent local response.
- Medical Transport for multiple patients.
- Medical Cruiser / Hospital Ship with treatment rooms, beds, medical storage and a larger crew.

Patient care is represented through non-graphic status effects and treatment tasks. The gameplay focus is rescue, logistics and recovery rather than graphic injury simulation.

## 5. Space mechanics, salvage and ship maintenance

Mechanics (player and NPC) can:
- Diagnose engines, power, shields, life support and docking systems.
- Replace damaged components using spare parts.
- Repair ships in hangars or at a suitable field-repair site.
- Recover selected components from wrecks.
- Tow or arrange transport for ships that cannot move.

Repair contracts have a defined list of required parts, work steps, deadline and reward. Larger ships require higher mechanic ranks, more supplies and suitable facilities.

## 6. NPC economy, trade and cargo network

NPCs are intended to behave as economic participants rather than decorative traders:
- Spaceports, stations and Moon outposts have inventories and demand levels.
- Cargo contracts move goods between these locations.
- Supply shortages can increase demand and contract rewards; successful deliveries can restore stock.
- Merchants offer goods based on location, stock, reputation and current events.
- Convoys can group several NPC cargo ships on a route, with escort or security support when available.
- Cargo can be intact, delayed, damaged or lost after an incident.

The economy should use bounded inventories and periodic updates. It must not simulate every item and every distant NPC every tick.

## 7. Security and bounty contracts

Security NPCs patrol stations and spaceports, inspect restricted areas and respond to reported incidents. Players can take security contracts such as escorting a cargo convoy, guarding a terminal, investigating a distress signal or recovering stolen cargo.

Bounty contracts are mission-based and use clear target identifiers and completion conditions. Reputation with security services can unlock higher-trust assignments and better contract access. The system should avoid turning ordinary NPC disagreements into unrestricted combat.

## 8. Galactic news and reputation

A station news terminal can summarize notable world events:
- A cargo convoy arrived late or completed a delivery.
- A rescue operation succeeded.
- A ship was reported missing or recovered.
- A spaceport opened a new hangar.
- A Sky Armada fleet arrived or departed.
- A meteor shower or station outage affected traffic.

News is generated from recorded world events, not invented independently of the simulation. The player's reputation can change through completed contracts and meaningful choices:
- Repeated successful rescues improve rescue-service standing.
- Reliable merchant deliveries improve trade standing.
- Security contracts improve security standing.
- Repair work improves mechanic and shipyard standing.

Reputation is tracked per faction or service group and should unlock access, contract tiers and discounts rather than simply multiplying all rewards.

## 9. Moon exploration and rover operations

The Moon supports exploration away from the main base:
- Rovers carry players and NPC expedition crews across lunar terrain.
- Missions can survey craters, collect rock samples, locate water-ice deposits, deploy beacons or inspect abandoned equipment.
- Remote outposts can provide limited storage, charging and emergency shelter.
- Exploration contracts reward research samples, credits and explorer XP.
- Rover breakdowns can create recovery or repair missions.

Rovers are ground vehicles, separate from spaceships. Long-distance NPC rover journeys use abstract route simulation when far from players.

## 10. Large-scale events

### The Sky Armada
A visiting fleet of actual spaceships: cargo ships, merchant vessels, carriers, battleships, fighters, exploration ships, medical ships and rescue vessels. Ships use NPC pilots, request docking or hangar clearance through ATC, trade, offer contracts and later depart.

### Meteor shower
A timed event that can affect orbital traffic and surface operations. NPC traffic may reroute, delay departures or request safer docking. The event can create exploration or recovery contracts afterward.

### Station blackout
A station-wide power emergency. Selected systems become unavailable until NPC or player engineers restore power. Emergency lighting and essential life support receive priority. ATC switches to a reduced-capability procedure until the control systems are restored.

### Convoy escort
The player joins an NPC-piloted convoy as security, mechanic or support crew. The convoy follows a route, reports incidents and may request help if a ship becomes disabled.

### Station festival
A peaceful social event with extra merchants, visitors, temporary decorations, special contracts and increased passenger traffic.

### Dimensional Rifts
Unstable, Void and Cosmic rifts can appear as rare events. They trigger staged investigation and containment missions, unusual creatures and special rewards. Creature counts, effects and active rifts are capped for performance.

## 11. Shared rules for player and NPC professions

The following professions are explicitly available to both players and NPCs:
- ATC Controller
- Refueler
- Cargo Operator
- Space Mechanic
- Medic
- Rescue Worker
- Explorer
- Security Officer
- Turret Operator

Ship Pilot remains NPC-only. Players may ride as passengers or work as crew, but cannot take control of ship flight.

Each profession uses contracts or defined work orders, profession XP, ranks, credits and suitable equipment. NPCs can be assigned a profession or seek an available job when autonomous job search is enabled.

## 12. Performance and multiplayer

- Server-authoritative incident, economy, ship and contract state.
- Distant routes and events use abstract simulation rather than full entity AI.
- Only nearby active incidents receive detailed effects and interactions.
- Cap simultaneous crash debris, active rescue teams, rifts, event ships and NPC pathfinding.
- Use periodic simulation budgets and stable IDs to prevent duplicate work.
- Persist important outcomes so all multiplayer players see the same event state.
- Provide configurable limits for event frequency and active simulation load.

## Suggested implementation order

1. Shared contract and reputation data model.
2. Emergency call and dispatch records.
3. Rescue and medical mission flow using test terminals.
4. Repair and salvage work orders.
5. Trade inventory and convoy route simulation.
6. News terminal generated from recorded events.
7. Rover mission prototype.
8. Meteor, blackout, festival, Sky Armada and rift event controllers.

The first prototypes should use data records and terminals before adding many visible NPC entities, ships or physics objects. This keeps the project testable and protects performance.
