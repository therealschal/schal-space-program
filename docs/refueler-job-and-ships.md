# Refueler-Beruf und Betankungsschiffe

Dieses Dokument beschreibt den geplanten Beruf **Refueler (Betankung)** und die dazugehörigen NPC- und Spielerschiffe. Das System ist noch nicht implementiert.

## 1. Beruf für Spieler und NPCs

**Refueler ist ein regulärer Beruf für Spieler und NPCs.** Beide können Aufträge übernehmen, Treibstoff transportieren, Schiffe betanken und Berufserfahrung sammeln.

### Aufgaben

- Treibstoffvorräte an Spaceports, Orbitalstationen und Mondbasen auffüllen.
- Betankungsaufträge annehmen und zugewiesene Schiffe versorgen.
- Treibstoff zu abgelegenen Außenposten oder gestrandeten Schiffen bringen.
- Treibstoffvorräte und Liefermengen kontrollieren.
- Betankungsschläuche bzw. Docking-Verbindungen anschließen und nach Abschluss sicher lösen.
- Lieferungen dokumentieren und den Auftrag an die Station melden.
- Bei Notfällen priorisierte Betankung für Rettungs- und Medizin-Schiffe durchführen.

### Spielerfortschritt

- Credits und Refueler-XP gibt es für tatsächlich abgeschlossene Aufträge und gelieferte Mengen.
- Aufträge können kurze Betankungen an einem Spaceport oder längere Treibstofflieferungen umfassen.
- Höhere Ränge schalten größere Schiffe, größere Lieferaufträge und abgelegenere Einsatzgebiete frei.
- Fehlerhafte oder unvollständige Lieferungen beeinflussen Auftragsbewertung und Bezahlung.
- Spieler können mit NPC-Refuelern zusammenarbeiten und Teil einer Betankungscrew sein.

### NPC-Refueler

- NPCs können den Beruf selbstständig wählen oder von einer Stationsverwaltung zugeteilt bekommen.
- Sie suchen passende offene Aufträge und planen ihre Lieferroute.
- Sie arbeiten mit NPC-Piloten und weiteren Crewmitgliedern zusammen.
- Sie betanken NPC- und Spielerschiffe, sofern diese eine Anfrage gestellt haben oder ein Auftrag sie zuweist.
- NPCs verdienen Berufserfahrung und Credits durch abgeschlossene Arbeit.
- Entfernte NPC-Refueler werden abstrakt simuliert; in der Nähe werden Anflug, Anschluss und Betankung sichtbar dargestellt.

## 2. Refueler-Schiffe

Es gibt spezielle Betankungsschiffe mit Treibstofftanks, Pumpen, Leitungen, Andockpunkten und einer Bedienkonsole.

### Schiffsklassen

1. **Refueler Shuttle:** kleines Schiff für einzelne Shuttles und kleine Außenposten.
2. **Refueler Support Ship:** mittleres Schiff für mehrere Schiffe oder regionale Spaceports.
3. **Heavy Refueler:** großes Versorgungsschiff für große Frachter, Flotten und Orbitalstationen.

### Funktionen

- Interne Treibstofftanks mit begrenztem Vorrat.
- Anzeige von Tankfüllstand und verfügbarer Liefermenge.
- Betankungsanschlüsse für kompatible Schiffe.
- Pumpen- und Schlauchsystem oder eine sichere Docking-Verbindung.
- Bedienkonsole für Zielschiff, Menge und Auftragsstatus.
- Warnung bei zu geringem Vorrat oder unterbrochener Verbindung.
- Betankung wird serverseitig verwaltet, damit im Multiplayer keine doppelten oder unbegrenzten Lieferungen entstehen.

**Wichtig:** Der Spieler kann als Refueler arbeiten und die Betankung bedienen, aber das Refueler-Schiff wird weiterhin von einem NPC-Piloten geflogen. Das entspricht der allgemeinen Regel des Projekts: Spieler können Schiffe betreten und als Crew arbeiten, aber nicht selbst pilotieren.

## 3. Betankungsablauf

1. Ein Schiff fordert Treibstoff an oder erhält einen Betankungsauftrag.
2. Die Station prüft, ob ein lokaler Tankplatz verfügbar ist oder ein Refueler-Schiff benötigt wird.
3. Ein Refueler-NPC oder der Spieler nimmt den Auftrag an.
4. Ein Refueler-Schiff wird durch einen NPC-Piloten zum Ziel geflogen, falls mobile Betankung nötig ist.
5. Das Zielschiff wird gesichert und die Verbindung hergestellt.
6. Die Crew wählt die Liefermenge; das System prüft Vorrat, Kompatibilität und Kapazität.
7. Treibstoff wird übertragen und beide Schiffe aktualisieren ihre gespeicherten Vorräte.
8. Die Verbindung wird getrennt, der Auftrag abgeschlossen und die Belohnung vergeben.

## 4. Einsatzorte und Zusammenarbeit

- Erd-Spaceports besitzen Tankstellen und lokale Refueler-Crews.
- Die Orbitalstation versorgt Shuttles, Frachter und größere Schiffe.
- Der Mond-Spaceport verfügt über eigene Treibstofflager und Betankungsplätze.
- Außenposten können durch mobile Refueler beliefert werden.
- Gestrandete Schiffe können einen Notruf absetzen und eine mobile Betankung anfordern.
- ATC koordiniert Anflug, Hangar- und Pad-Zuweisung. Refueler-Crews koordinieren die Betankung selbst mit dem Zielschiff und der Station.
- Rettungs- und Medizin-Schiffe können bei knappen Vorräten priorisiert werden.

## 5. Berufssystem und Kompatibilität

- Refueler und ATC sind beide Berufe für Spieler und NPCs.
- Ein NPC kann je nach Qualifikation und Schicht einem dieser Berufe zugewiesen werden.
- Spieler können zwischen Berufen wechseln, wobei Berufserfahrung und Rang gespeichert bleiben.
- Ein NPC-ATC-Controller kann die Ankunft eines Refueler-Schiffs koordinieren.
- Ein Spieler-ATC-Controller kann einem Refueler-Schiff einen geeigneten Platz zuweisen.
- Ein Spieler-Refueler kann mit NPC-ATC kommunizieren und um Anflug- oder Dockingfreigabe bitten.

## 6. Performance und Multiplayer

- Treibstoffvorräte werden als kompakte Schiffsdaten gespeichert.
- Transfermengen werden serverseitig geprüft und atomar verbucht.
- Betankungsanimationen und Partikel sind begrenzt.
- Nur aktive Betankungsvorgänge benötigen häufige Updates.
- Entfernte Lieferaufträge werden über Start, Fortschritt und Abschluss simuliert, ohne ganze Schiffe dauerhaft zu bewegen.
- Es gibt eine Obergrenze für gleichzeitig aktive Refueler-Schiffe und Transferprozesse.

## 7. Status

**Geplant, noch nicht implementiert:** Refueler-Beruf für Spieler und NPCs, Betankungsaufträge, Refueler-Schiffsklassen, Treibstofflager, mobile Betankung, Tankanschlüsse, Bezahlung und Berufserfahrung.
