# Crew Management, Hiring and Ship Assignments

This document expands the crew-life plan with a concrete management system. It describes intended gameplay and is not implemented yet.

## 1. Crew roster

A player, organization or ship operator can maintain a roster of recruited NPC crew members.

Each crew profile stores:
- Stable citizen ID and display name.
- Current profession and qualified secondary roles.
- Skill levels and work experience.
- Current assignment, home location and assigned ship.
- Availability, current shift and rest status.
- Wage agreement and employment status.
- Relevant relationships and a short personality profile.

Crew members remain persistent citizens. Hiring does not create a duplicate NPC record.

## 2. Recruiting crew

Crew can be recruited through:
- Spaceport employment offices.
- Station crew boards.
- NPC recommendations and referrals.
- Rescue or cargo operations where a qualified NPC becomes available later.

Recruitment offers show the NPC's profession, skills, experience, expected wage and availability. Some candidates may only accept certain ship types, routes or shift patterns.

The player confirms an offer before the NPC joins the roster. There are no real-money purchases.

## 3. Assigning crew to ships

A ship has a crew manifest with required and optional positions.

Example positions:
- NPC pilot (required for normal flight).
- Flight/ATC communications.
- Mechanic or engineer.
- Cargo operator.
- Medic.
- Security officer.
- Turret operator (player or NPC, assigned to a specific ship turret/station).
- Passenger service crew.
- Refueler or rescue specialist when relevant.

The assignment screen shows:
- Required positions and whether they are filled.
- Assigned crew and their qualifications.
- Missing skills or understaffed shifts.
- Crew currently resting, unavailable or assigned elsewhere.

The system must never assign one NPC to two active jobs at the same time. A crew member can have a home ship and a temporary mission assignment, but the active assignment is always unambiguous.

**Players cannot take the pilot position or fly ships.** A qualified NPC pilot must be assigned for a ship to depart, except for explicitly scripted emergency movement controlled by the game.

## 3.1 Captain and Commander — command hierarchy

Every player-owned ship intended for normal operation must have both a Captain and a Commander assigned.

### Captain
- The Captain is the ship's pilot and physically flies the spacecraft.
- The Captain must be an NPC with the Ship Pilot qualification.
- The Captain follows the approved route and executes flight orders, takeoff, approach, landing and docking procedures.
- The Captain coordinates directly with ATC and follows assigned clearances.
- The Captain can report problems, request route changes and explain when an order cannot safely be carried out.

### Commander
- The Commander is the person in charge of giving orders to the ship and directing its operation.
- The Commander issues orders to the Captain, such as destination, route, mission priorities, formation, speed profile and whether to hold, continue or return, where the ship and mission allow it.
- The Commander coordinates the ship's departments and makes sure the crew carries out its assigned tasks.
- The Commander does not personally fly the ship; the Captain remains at the controls.
- The Commander can be an NPC hired by the player, or the player can personally take the Commander position on their own or an authorized ship. A player Commander gives orders and coordinates the crew but never takes over the Captain's flight controls.

### Required assignment and order flow
1. The owner hires or assigns a qualified NPC Captain.
2. The owner hires or assigns a Commander.
3. The Commander receives the ship's mission and issues operational orders.
4. The Captain reviews the order, checks route and ship readiness, and carries it out when safe and permitted.
5. The rest of the crew performs its assigned roles.
6. ATC clearances, safety checks and emergency procedures always take priority over conflicting orders.

A ship without a Captain cannot depart on a normal flight. A ship without a Commander cannot begin a player-directed mission or normal fleet operation. The fleet terminal must show which role is missing and prevent dispatch until the required positions are filled. Special NPC-operated public transport or ambient traffic may use a simplified command setup defined by the service system.

## 4. Shifts and duty planning

Ship operators can choose from simple presets:
- Short route: one active shift.
- Long route: rotating shifts with rest periods.
- Continuous service: overlapping crews.
- Emergency response: on-call crew with clear availability rules.

The scheduler checks duty time, rest, qualifications and route duration. If a ship lacks enough available crew, its departure can be delayed, reassigned or cancelled safely.

NPCs travel to their assigned work areas when the ship is active. When the ship is distant or unoccupied, the schedule advances through lightweight background simulation.

## 5. Player participation

The player can:
- Review the crew manifest.
- Recruit and dismiss crew members.
- Assign qualified NPCs to ships and roles.
- Set shift presets and preferred home ships.
- Speak to crew members and inspect their status.
- Take the Commander position and issue orders while an NPC Captain flies the ship.
- Work alongside the crew in any supported role other than Captain / Ship Pilot, including turret operator, mechanic, medic, cargo operator, security officer, ATC controller, refueler, navigator, engineer, trader, rescue worker or station operator.
- Temporarily replace an absent non-pilot crew member when qualified.

The player never directly controls an NPC pilot or takes over ship flight controls.

## 5.1 Crew management terminal

A dedicated Crew Management Terminal gives the owner or authorized Commander a complete overview of the crew.

The terminal supports:
- Hire NPC crew from employment offices and available candidate lists.
- Dismiss crew with confirmation and a clear notice about active assignments.
- Assign or transfer crew members to a ship, department, station or mission.
- Set each crew member's primary role and any qualified secondary role.
- View profession, qualifications, skill levels, experience, availability, current shift, wage and assignment.
- Set shift patterns, rest periods and wage agreements.
- Promote crew members when they meet skill and experience requirements.
- Build teams and save crew groups for specific mission types.
- Replace unavailable crew and identify missing qualifications.
- Review employment history, completed contracts and performance.
- Filter by profession, qualification, ship, availability and experience.

The terminal must show a clear confirmation before consequential actions such as dismissal, reassignment during an active operation or changing wages. It must not silently remove a crew member from a ship that is in flight.

## 5.2 Ship and player role catalogue

**Every profession and crew role is available to both players and NPCs, with exactly one exception: Captain / Ship Pilot is NPC-only.** This includes Commander, First Officer, Navigator, Communications Officer, Engineer, Mechanic, Systems Operator, Refueler, Turret Operator, Security Officer, Tactical Officer, Cargo Operator, Quartermaster, Passenger Attendant, Trader, Medic, Rescue Worker, Search Operator, ATC Controller, Dock Worker, Station Operator and Explorer. A player can take an available qualified crew station aboard a ship, including while another player is Commander. The player can change to another available role at a safe workstation or crew terminal, subject to qualification, staffing and station occupancy.

### Command and navigation
- **Commander:** Gives operational orders, chooses mission priorities and coordinates departments. Can be an NPC or the player.
- **Captain / Ship Pilot:** Flies the ship and handles takeoff, approach, landing and docking. NPC-only; players never pilot.
- **First Officer:** Supports the Commander, relays orders and coordinates routine operations.
- **Navigator:** Plans and monitors routes and destinations.
- **Communications Officer:** Handles ship-to-ship, station and ATC communications.

### Engineering and maintenance
- **Engineer:** Monitors power, propulsion and essential ship systems.
- **Mechanic:** Diagnoses faults and repairs components.
- **Systems Operator:** Operates ship systems and monitoring consoles.
- **Refueler:** Handles fuel transfer and refueling equipment.

### Security and tactical operations
- **Turret Operator:** Occupies and operates an assigned defensive turret station. Available to players and NPCs.
- **Security Officer:** Protects the ship, crew and passengers and responds to incidents.
- **Tactical Officer:** Monitors threats and coordinates defensive readiness. This is a coordination role, not a requirement for every ship.

### Cargo, passengers and trade
- **Cargo Operator:** Loads, unloads, tracks and secures freight.
- **Quartermaster:** Manages onboard supplies and equipment.
- **Passenger Attendant:** Assists passengers, boarding and onboard services.
- **Trader:** Handles commercial offers and trade transactions.

### Medical and emergency response
- **Medic:** Provides medical support and manages the medical bay.
- **Rescue Worker:** Responds to distress calls and assists people during rescue operations.
- **Search Operator:** Monitors search areas, beacons and missing-ship reports.

### Spaceport and station operations
- **ATC Controller:** Assigns landing pads and hangars, manages traffic and issues clearances.
- **Dock Worker:** Handles docking equipment, access bridges and ground services.
- **Station Operator:** Monitors station facilities and operational systems.
- **Explorer:** Conducts surveys and exploration assignments.

Ships define which positions they actually need. A small shuttle does not need every department, while a large passenger ship, carrier or rescue vessel can support a much larger crew. The role list is extensible so future professions can be added without redesigning the roster.

## 6. Readiness checks before departure

Before a scheduled service or contract begins, the ship checks:
1. A qualified NPC pilot is available.
2. Required crew positions are filled.
3. Crew members are on duty and not assigned elsewhere.
4. Passenger and cargo capacity is valid.
5. Essential ship systems are operational.
6. Fuel and route requirements are satisfied.
7. ATC clearance and a suitable hangar or departure slot are available.

The terminal reports clear reasons for any hold, such as missing pilot, mechanic unavailable, insufficient crew, system fault or no ATC clearance. It should not silently block departure.

Emergency services can use a reduced readiness profile, but must still obey essential safety and ATC rules.

## 7. Crew pay, contracts and progression

- Wages are paid from the ship operator's or organization’s in-game credit balance.
- Wages can be configured per shift, route or contract.
- Completed work grants profession experience to NPCs.
- Experienced crew can qualify for more demanding ships and assignments.
- Unpaid wages can pause optional assignments or trigger a clear employment warning; they should not delete a citizen.
- Players earn their own job rewards when actively working a role.

All costs and rewards use in-game credits only.

## 8. Crew changes and incidents

The system handles:
- Crew requesting leave or a shift swap.
- Illness or temporary unavailability, represented through non-graphic status effects.
- A crew member transferring to another ship after the current assignment ends.
- Emergency crew being dispatched to a damaged ship.
- A replacement crew being scheduled after a delay or diversion.

A ship in flight must not lose its only pilot because of a routine schedule update. Crew changes happen at safe, valid transfer points unless a specific emergency system handles the situation.

## 9. Multiplayer and performance

- The server owns employment, assignments, wages, shifts and readiness.
- Every citizen and ship uses a stable ID.
- Roster changes are validated server-side to prevent duplicate assignments.
- Clients receive only relevant roster and status updates.
- Nearby active ships simulate crew movement and interactions.
- Distant ships advance schedules and work results abstractly.
- No global NPC scan or continuous pathfinding is required.
- Crew schedules use bounded update budgets and persistent state.

## 10. Integration

Crew management connects to:
- Persistent citizen records and professions.
- Walkable ship interiors and workstations.
- Passenger services, cargo operations and contracts.
- NPC-only Captain / Ship Pilot; every other profession and crew role is available to both players and NPCs.
- Player- and NPC-operated turret stations.
- ATC, hangar allocation and departure clearance.
- Refueler, mechanic, medic, rescue and security jobs.
- Credits, reputation and the NPC economy.

## 11. Suggested implementation order

1. Add roster and assignment data models using existing citizen IDs.
2. Add a crew manifest screen for a test ship.
3. Implement validation against duplicate assignments and missing qualifications.
4. Add pilot-required departure readiness checks.
5. Add simple shift presets and availability.
6. Add in-game wage accounting and crew progression.
7. Connect passenger, cargo, rescue and refueling operations.
8. Add nearby crew routines and lightweight distant simulation.

## Status

**Planned, not implemented:** recruitment, the Crew Management Terminal, rosters, role catalogue, player crew stations, ship assignments, shift planning, readiness checks, wages, promotions, team presets and crew progression. The existing citizen foundation currently stores data records and does not yet spawn visible crew NPCs.
