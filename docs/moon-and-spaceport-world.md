# Mond, Orbitalstationen und Spaceports

Dieses Dokument beschreibt die geplante Welt- und Stationsstruktur von SCHAL SPACE PROGRAM. Es ist eine Spezifikation für die spätere Implementierung, keine Behauptung, dass diese Inhalte bereits im Spiel vorhanden sind.

## Grundprinzip

Die Weltraumwelt besteht aus drei verbundenen Hauptbereichen:

1. **Erde / Overworld:** Ausgangspunkt mit einem großen Spaceport und kleineren regionalen Raumhäfen.
2. **Orbit:** Eine dauerhaft begehbare Orbital-Raumstation als Verkehrsknotenpunkt.
3. **Mond:** Eigene Mondlandschaft mit Kratern, Basen, Forschungsorten und einem großen Mond-Spaceport.

Verbindungen und Reisen zwischen diesen Bereichen werden von NPC-Piloten durchgeführt. Der Spieler kann als Passagier oder Crewmitglied mitreisen, aber keine Raumschiffe selbst steuern.

---

## 1. Mond-Terrain

Der Mond soll eine eigene Minecraft-artige Landschaft und nicht nur eine graue flache Welt sein.

### Landschaftsformen

- Weite graue Staub- und Geröllflächen.
- Kleine und große Einschlagkrater mit abgestuften Rändern.
- Kraterfelder und alte Einschlagbecken.
- Felsformationen, scharfkantige Brocken und verstreute Steine.
- Hügel, Bergrücken und hohe Mondgebirge.
- Tiefe Senken und geschützte Täler für Außenposten.
- Unterirdische Höhlen und natürliche Hohlräume als optionale spätere Erweiterung.

### Materialien und Ressourcen

- Mondstaub / Regolith als häufiges Oberflächenmaterial.
- Mondgestein und härtere Gesteinsvarianten.
- Seltene Erzadern und Forschungsproben.
- Wassereis in ausgewählten kalten Kraterregionen.
- Mineralvorkommen für Forschung, Handel und Schiffswartung.

Ressourcen sollen nicht überall gleich verteilt sein. Eis und seltene Proben kommen nur in bestimmten Regionen vor und geben Erkundungs- und Frachtaufträgen einen Zweck.

### Atmosphäre und Bewegung

- Schwarzer Himmel mit Sternen und sichtbarer Minecraft-Erde.
- Keine normale atembare Außenluft: Spieler benötigen außerhalb geschützter Räume geeignete Lebenserhaltung.
- Niedrigere Schwerkraft als auf der Erde.
- Staubige Oberfläche und dezente Partikeleffekte.
- Fahrzeuge und NPCs benötigen passende Bewegungs- und Navigationsregeln.

### Mond-Außenposten

Kleine Forschungs- und Bergbau-Außenposten können über die Landschaft verteilt sein:
- Druckdichte Wohn- und Forschungsräume.
- Kleine Landeplätze für Shuttles.
- Solarpaneele und Energieversorgung.
- Rover-Parkplätze und Materiallager.
- Funk- und Notfallbaken.
- Verbindungswege oder geschützte Tunnel, wo sinnvoll.

---

## 2. Spaceports auf der Erde

Der Haupt-Spaceport der Erde ist eine belebte Mini-Stadt. Er ist der wichtigste Einstieg in das Transportsystem.

### Bereiche

- Kontrollturm und Flug-/Orbit-Verkehrskontrolle.
- Mehrere Landeplattformen und Shuttle-Gates.
- Große Hangars für Frachter und Wartung.
- Frachtterminal mit Lagerhallen und Containerumschlag.
- Passagierterminal mit Wartebereichen und Anzeigen.
- Werkstätten und Ersatzteillager.
- Medizinische Station und Rettungsleitstelle.
- Sicherheitsbüros.
- Crew-Unterkünfte, Kantinen, Läden und Aufenthaltsräume.

### Kleinere Raumhäfen

Zusätzlich zum Haupt-Spaceport gibt es regionale Spaceports unterschiedlicher Größe. Sie können als Außenposten, regionale Stationen oder große Spaceport-Städte auftreten.

### Lebendige NPC-Abläufe

- Frachtarbeiter bewegen Container zwischen Lager, Terminal und Schiff.
- NPC-Piloten erhalten Flugaufträge und fliegen Schiffe.
- Mechaniker warten Schiffe in Hangars.
- Sanitäter und Rettungsteams reagieren auf Notfälle.
- Passagiere warten auf Abflug und steigen in Schiffe ein.
- Händler bieten Waren und Aufträge an.
- Sicherheitskräfte kontrollieren Bereiche und reagieren auf Vorfälle.

Spaceports sollen sich mit der Zeit ausbauen können. Eine kleine Anlage kann durch Handel, Verkehr und NPC-Aktivität zu einem größeren Standort wachsen. Ausbau muss kontrolliert und budgetiert sein, damit nicht unbegrenzt Gebäude und NPCs entstehen.

---

## 3. Orbital-Raumstation

Die Orbitalstation ist ein dauerhaftes, begehbares Zentrum im Erdorbit und der zentrale Umsteigepunkt zwischen Erde und Mond.

### Stationsbereiche

- Haupt-Dockingring für Shuttles und Frachter.
- Große Andockbuchten für schwere Schiffe.
- Passagierterminal und Transitbereich.
- Frachtdecks, Containerlager und Sortierbereiche.
- Kontrollzentrum und Verkehrskontrolle.
- Werkstätten und Reparaturhangars.
- Medizinischer Bereich.
- Crew-Unterkünfte, Kantine und Erholungsbereiche.
- Forschungsabteilung und Beobachtungsfenster.
- Sicherheitsbereich und Notfallausrüstung.

### Stationsleben

- NPC-Crews wechseln zwischen Schiffen und Station.
- Frachter liefern Waren an und nehmen neue Fracht auf.
- Passagiere reisen zwischen Erde, Station und Mond.
- Mechaniker reparieren angedockte Schiffe.
- Händler und Auftraggeber bieten Verträge an.
- Medizinische und Rettungsschiffe können dort stationiert sein.
- Schiffsverkehr wird über Slots und Docking-Freigaben koordiniert.

Die Station soll in mehreren Ausbaustufen wachsen können. Neue Module werden nur bei Bedarf und innerhalb eines festgelegten Bau- und Performancebudgets hinzugefügt.

---

## 4. Spaceport auf dem Mond

Der Mond-Spaceport ist eine größere Basis und zugleich ein kleines Stadtzentrum.

### Bereiche

- Mehrere Shuttle-Landeplätze.
- Große Hangars und Reparaturbereiche.
- Frachtterminal und Lager für Mondressourcen.
- Passagierterminal.
- Forschungszentrum und Probenlabor.
- Missionskontrolle und Kommunikationsanlage.
- Medizinische Einrichtung.
- Wohn- und Crew-Dome.
- Rover-Garagen.
- Energieanlagen und Lebenserhaltung.
- Unterirdische Schutz- und Technikbereiche.

Der Mond-Spaceport ist mit der Orbitalstation verbunden. NPC-Frachter und Shuttles transportieren Passagiere, Ersatzteile, Eis, Erze und Forschungsgüter.

---

## 5. Verkehr und Stationsnetz

Geplantes Netzwerk:

`Earth Spaceport <-> Orbital Station <-> Moon Spaceport`

Weitere regionale Spaceports und Mond-Außenposten können an dieses Netz angebunden werden.

### NPC-Verkehr

- NPC-Piloten wählen verfügbare Routen und erhalten Start-/Docking-Slots.
- Schiffe laden Fracht und Passagiere, reisen und entladen am Ziel.
- Konvois können gemeinsam fliegen.
- Medizinische und Rettungsschiffe erhalten Priorität bei Notfällen.
- Der Spieler kann Reisen buchen, als Crew mitarbeiten oder Aufträge übernehmen.
- Der Spieler übernimmt niemals selbst das Steuer.

### Fracht- und Passagierfluss

Jede Route besitzt eine einfache Nachfrage- und Angebots-Simulation. Warenmengen, Passagieraufkommen, Treibstoff-/Energiebedarf und verfügbare Schiffe beeinflussen, welche Aufträge entstehen. Außerhalb der aktiven Umgebung wird der Verkehr abstrakt simuliert.

---

## 6. Performance- und Multiplayer-Regeln

- Nur nahe und relevante Bereiche werden vollständig simuliert.
- Entfernte Spaceports und Stationen verwenden vereinfachte Zustände statt dauerhafter Entity-Aktivität.
- NPC-Routen, Lagerbestände und Baufortschritt werden in Intervallen aktualisiert.
- Keine dauerhafte Pfadfindung für alle NPCs in allen Dimensionen.
- NPCs werden in Gruppen und Arbeitsbudgets verarbeitet.
- Stationsmodule und Bauabschnitte werden begrenzt; kein unbegrenztes autonomes Wachstum.
- Partikel, Lichtanimationen, bewegliche Container und Schiffsverkehr erhalten feste Obergrenzen.
- Server ist für Stationszustand, NPC-Aufträge, Inventare und Schiffspositionen autoritativ.
- Clientseitige Kamera- und Darstellungsdetails dürfen den Server nicht zusätzlich belasten.

### Performance-Profile

Vorgesehene Optionen:
- **Niedrig:** Weniger aktive NPCs, Schiffe und Effekte; starke Fernsimulation.
- **Ausgewogen:** Standardanzahl mit vereinfachter Simulation außerhalb der Nähe.
- **Hoch:** Mehr sichtbarer Verkehr und aktivere NPCs, sofern die Hardware es schafft.

Die Profile müssen später anhand echter Messungen angepasst werden; es werden keine festen FPS garantiert.

---

## 7. Implementierungsreihenfolge

1. Mond-Dimension bzw. Mondwelt mit Grundterrain und Schwerkraft-Prototyp.
2. Ein kleiner begehbarer Mond-Außenposten mit Lebenserhaltung.
3. Ein einfacher Spaceport-Bereich auf der Erde.
4. Eine kleine begehbare Orbitalstation mit Docking-Test.
5. Ein kleiner Mond-Spaceport.
6. NPC-Shuttle-Verbindung zwischen den drei Orten.
7. Fracht- und Passagieraufträge auf dieser Route.
8. Größere Stationen, Mini-Städte, Ausbau und autonome Verkehrssimulation.
9. Weitere Mondregionen, Ressourcen, Außenposten und Ereignisse.

Jeder Schritt soll einzeln kompilieren und testbar sein, bevor der nächste große Bereich ergänzt wird.

## Status

**Geplant, noch nicht implementiert:** Mondterrain, Mondressourcen, Mond-Außenposten, Erd-Spaceports, Orbitalstation, Mond-Spaceport, autonome Routen und Stationsausbau.
