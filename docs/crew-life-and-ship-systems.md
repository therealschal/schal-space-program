# Crew-Alltag, Schiffssysteme und Bordleben

Dieses Dokument bündelt weitere bereits geplante Funktionen für SCHAL SPACE PROGRAM. Es beschreibt den Zielumfang und ist noch keine Implementierung.

## 1. Lebendige Schiffscrew

Jedes größere Schiff kann eine eigene Crew besitzen. Crewmitglieder sind persistente NPC-Bürger mit Namen, Beruf, Fähigkeiten und Beziehungen.

### Alltag an Bord

- Schichtpläne für Piloten, Mechaniker, Medics, Sicherheitskräfte und Frachtarbeiter.
- Crewmitglieder wechseln zwischen Arbeit, Pausen, Essen und Schlaf.
- Crew-Unterkünfte mit Betten, Spinden und persönlichen Bereichen.
- Gemeinsame Kantine und Aufenthaltsräume.
- Crewmitglieder können miteinander sprechen, Freundschaften schließen und Rivalitäten entwickeln.
- NPCs gehen zu ihren Arbeitsplätzen und nutzen passende Stationsblöcke.
- Bei langen Reisen werden Schichten und Ruhezeiten berücksichtigt.

### Rollen an Bord

- NPC-Pilot: steuert das Schiff und folgt der Flugroute.
- Mechaniker: überwacht Triebwerke und repariert Schäden.
- Medic: versorgt verletzte oder erschöpfte Crewmitglieder.
- Cargo Operator: verwaltet Fracht und Ladungssicherung.
- Security: überwacht Zugänge und reagiert auf Störungen.
- ATC-Kommunikation: ein Crewmitglied kann Funkanfragen und Freigaben erledigen.

Der Spieler kann Crew-Aufgaben übernehmen und mit NPCs zusammenarbeiten. Der Spieler kann weiterhin keine Schiffe selbst steuern.

## 2. Schiffssysteme und Energieverwaltung

Schiffe besitzen funktionale Systeme statt nur einer sichtbaren Hülle.

### Energie

- Reaktor oder Energiequelle liefert begrenzte Leistung.
- Triebwerke, Schilde, Beleuchtung, Sensoren und Lebenserhaltung verbrauchen Energie.
- Bei geringer Energie müssen Systeme priorisiert werden.
- Ein Mechaniker kann Störungen untersuchen und Komponenten reparieren.
- Energieanzeigen zeigen Verbrauch, Reserven und Warnungen.

### Lebenserhaltung

- Sauerstoffversorgung und Druck werden in bewohnten Bereichen überwacht.
- Schleusen trennen Innenräume von Außenbereichen.
- Türen können bei Druckverlust automatisch schließen.
- Spieler und NPCs benötigen außerhalb geschützter Bereiche geeignete Ausrüstung.
- Schäden an Lebenserhaltung erzeugen Reparatur- und Rettungsaufträge.

### Triebwerke und Schilde

- Triebwerke besitzen Zustand und Leistungswerte.
- Schäden können Reisegeschwindigkeit und Manövrierfähigkeit beeinflussen.
- Schilde können Energie verbrauchen und nach Belastung wieder aufladen.
- Diagnose-Terminals zeigen defekte Komponenten.
- Reparaturen benötigen Zeit, Ersatzteile und passende Fähigkeiten.

## 3. Begehbare Schiffsräume

Schiffe sollen normale, begehbare Minecraft-Räume besitzen.

### Raumtypen

- Brücke und Cockpit.
- Crew-Kabinen und Schlafräume.
- Kantine und Aufenthaltsraum.
- Maschinenraum und Reaktorkammer.
- Frachtdeck und Lager.
- Medizinischer Raum.
- Sicherheitsraum.
- Schleusen und Dockingbereich.
- Beobachtungsraum mit Fenstern.

### Interaktionen

- Türen, Schleusen und Aufzüge bedienen.
- Terminals für Energie, Navigation, Fracht und Diagnose verwenden.
- Container öffnen und Fracht bewegen.
- Sitzplätze und Arbeitsstationen benutzen.
- Schäden vor Ort untersuchen und reparieren.

## 4. Wartung, Reparatur und Schäden

- Schiffe erhalten einen gespeicherten Zustand für Rumpf, Triebwerke, Energie, Schilde und Lebenserhaltung.
- Mechaniker können Diagnosen durchführen und Ersatzteile einsetzen.
- Kleine Schäden können während der Reise repariert werden.
- Große Schäden erfordern einen Hangar oder eine Werkstatt.
- Notfallreparaturen können die Weiterreise ermöglichen, ohne das Schiff vollständig instand zu setzen.
- Nach einem Crash können wichtige Systeme ausfallen und Rettungsaufträge entstehen.

## 5. Medizin und Notfälle

- Medizinische Räume an Bord größerer Schiffe.
- NPC-Medics behandeln Crewmitglieder und Passagiere.
- Medizinische Schiffe können Notrufe beantworten.
- Verletzte NPCs werden transportiert und benötigen Versorgung.
- Der Spieler kann den Beruf Medic ausüben und Erfahrung sammeln.
- Medizinische Ausrüstung, Betten und Diagnosegeräte sind interaktive Stationsobjekte.

## 6. Schiffs- und Crew-Computer

Ein Bordterminal bündelt wichtige Informationen:
- Crew-Liste, Berufe und Schichtstatus.
- Passagierliste und Frachtmanifest.
- Energie- und Systemstatus.
- Schadensmeldungen und offene Reparaturaufträge.
- Route, Ziel und geschätzter Reiseabschnitt.
- ATC-Kommunikation und Dockingstatus.
- Notfallmeldungen und Rettungsanfragen.

## 7. Performance-Regeln

- Nur Räume und NPCs in der Nähe aktiver Spieler werden vollständig simuliert.
- Entfernte Crew verwendet vereinfachte Zeit- und Aufgabenfortschritte.
- Schiffssysteme werden in festen Intervallen aktualisiert, nicht jedes Render-Frame.
- Ein Schiff besitzt kompakte Systemdaten statt vieler ständig tickender Block-Entities.
- Nur wichtige interaktive Geräte benötigen eigene Block-Entity-Logik.
- NPC-Pfadfindung läuft nur bei Bedarf und innerhalb eines begrenzten Bereichs.
- Bei leerem Schiff werden Crew-Schichten und Systemzustände abstrakt fortgeschrieben.

## 8. Empfohlene Umsetzungsreihenfolge

1. Datenmodell für Schiff, Systeme und Crew erstellen.
2. Kleines Testschiff mit begehbarer Brücke, Kabine und Maschinenraum.
3. Türen, Sitzplätze und Bordterminals testen.
4. Energieanzeige und einfache Systemzustände hinzufügen.
5. Eine kleine NPC-Crew mit Schicht- und Ruheverhalten einbauen.
6. Diagnose und Reparatur durch Mechaniker ergänzen.
7. Lebenserhaltung, Schleusen und medizinische Versorgung hinzufügen.
8. Erst danach große Schiffe mit vollständigen Crew-Abläufen ausbauen.

## Status

**Geplant, noch nicht implementiert:** Crew-Alltag, Schichtpläne, begehbare Schiffsbereiche, Energieverwaltung, Lebenserhaltung, Diagnosen, Reparaturen, medizinische Räume und Bordcomputer.
