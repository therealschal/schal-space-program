# ATC, Hangar-Anfragen und Crew-Berechtigungen

Dieses Dokument ergänzt die Planung für Spaceports, Orbitalstationen und Mondbasen. Es beschreibt gewünschtes Verhalten; die Systeme sind noch nicht implementiert.

## 1. Hangar-Anfrage wie bei Star Citizen

Ein Raumschiff soll vor dem Landen oder Andocken eine Hangar-Anfrage an die lokale Flugverkehrskontrolle (ATC) stellen.

### Wer darf die Anfrage stellen?

Die Anfrage ist nicht an den Kapitän oder eine einzelne Rolle gebunden:
- Der Spieler kann sie stellen.
- Axo kann sie stellen.
- Jedes berechtigte NPC-Crewmitglied kann sie stellen.
- Ein Crewmitglied kann die Anfrage im Namen des gesamten Schiffs durchführen.

Das System prüft, ob das Crewmitglied zur Schiffscrew gehört und die Kommunikationskonsole bzw. das Funkmenü bedienen darf. Es ist nicht erforderlich, dass immer dieselbe Person die Aufgabe übernimmt.

### Ablauf

1. Das Schiff erreicht den Anflug- oder Dockingbereich.
2. Ein Crewmitglied öffnet das Kommunikationsmenü oder nutzt eine ATC-Konsole.
3. Es wählt „Hangar anfragen“ bzw. „Landeplatz anfragen“.
4. Die lokale ATC prüft Schiffsgröße, Hangartyp, Belegung und Verkehrslage.
5. ATC weist einen geeigneten Hangar oder Landeplatz zu oder setzt das Schiff auf Warteliste.
6. Die Crew erhält die Freigabe und eine Zielmarkierung bzw. Navigationsinformation.
7. Nach dem Landen/Andocken wird der Platz dem Schiff zugeordnet.
8. Beim Abflug fordert die Crew eine Startfreigabe an; nach dem Verlassen wird der Platz wieder freigegeben.

### Mögliche ATC-Antworten

- Anfrage bestätigt – Hangar/Pad zugewiesen.
- Bitte warten – derzeit kein Platz frei.
- Alternativer Hangar zugewiesen.
- Anfrage abgelehnt – Schiff passt nicht in verfügbare Hangars.
- Startfreigabe erteilt.
- Startfreigabe verzögert – Verkehr oder Notfallbetrieb.

ATC soll klare Funkmeldungen und Statusanzeigen liefern. Notfall- und Rettungsschiffe können Priorität erhalten.

## 2. ATC als Beruf für Spieler und NPCs

**ATC (Air Traffic Controller / Flugverkehrskontrolle) ist ein regulärer Beruf, den sowohl Spieler als auch NPCs ausüben können.**

### Aufgaben

- Eingehende Hangar- und Landeanfragen bearbeiten.
- Schiffe passenden Hangars und Pads zuweisen.
- Warteschlangen und Anflugreihenfolge verwalten.
- Startfreigaben erteilen.
- Hangarbelegung und Schiffsgrößen beachten.
- Bei Überlastung Alternativen anbieten.
- Notfalllandungen und Rettungsschiffe priorisieren.
- Mit NPC-Piloten und Crewmitgliedern kommunizieren.

### Spielerfortschritt

- ATC-Aufträge und Schichtziele geben Berufserfahrung.
- Fehlerfreie und effiziente Abfertigung verbessert die Bewertung.
- Höhere Ränge schalten größere Spaceports, komplexere Verkehrsbereiche und anspruchsvollere Schichten frei.
- Credits werden für erledigte Aufgaben und Schichtziele vergeben.
- Bei hohem Verkehrsaufkommen kann der Spieler Unterstützung durch NPC-Controller anfordern.

### NPC-Controller

- NPCs können den Beruf ATC selbstständig übernehmen.
- Sie bewerben sich auf freie Schichten oder werden von der Stationsverwaltung eingeteilt.
- Sie bearbeiten Anfragen nach denselben Regeln wie Spieler.
- Sie sammeln Berufserfahrung und können höhere Ränge erreichen.
- Wenn der Spieler eine ATC-Schicht übernimmt, wird die NPC-Schichtübergabe koordiniert; es gibt keine doppelte Kontrolle derselben Station.

### Arbeitsplätze

- ATC-Kontrollturm am Erd-Spaceport.
- Stations-Verkehrskontrolle in der Orbitalstation.
- Anflug- und Dockingkontrolle am Mond-Spaceport.
- Kleinere Funkterminals an regionalen Außenposten.

## 3. NPC-ATC und automatischer Betrieb

Wenn der Spieler nicht selbst ATC arbeitet, übernehmen NPC-Controller den normalen Betrieb.

- NPC-ATC bearbeitet Anfragen nach denselben Regeln wie der Spieler.
- Schiffe erhalten keine Plätze, die bereits belegt oder für andere Schiffe reserviert sind.
- NPC-Piloten folgen zugewiesenen Anflug- und Dockingpunkten.
- Bei wenig Verkehr kann der Betrieb vereinfacht simuliert werden.
- Im aktiven Bereich werden Belegung und Freigaben serverseitig synchronisiert.

## 4. Performance und Multiplayer

- Hangarbelegung wird als kompakter Stationszustand gespeichert, nicht durch ständige Blocksuche ermittelt.
- Jede Anfrage ist ein kleines Serverereignis mit Status und Schiffs-ID.
- Nur aktive Anflüge benötigen häufige Positionsupdates.
- Entfernte Spaceports simulieren Warteschlangen und Verkehr in größeren Zeitintervallen.
- Crew-Berechtigungen und Freigaben sind serverautoritativ.
- Zwei Crewmitglieder dürfen nicht versehentlich doppelte Anfragen für denselben Flug erzeugen; das System erkennt bereits offene Anfragen pro Schiff.

## 5. Status

**Geplant, noch nicht implementiert:** Hangar-Anfragen, ATC-Funkdialoge, Hangarreservierungen, Startfreigaben, NPC-Flugverkehrskontrolle sowie der ATC-Beruf für Spieler und NPCs.
