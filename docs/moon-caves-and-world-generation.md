# Mond-, Höhlen- und Strukturgenerierung

## Ziel

Die Mondwelt ist eine eigene Dimension und wird vollständig durch SCHAL SPACE PROGRAM generiert. Es werden keine externen Weltgenerierungs- oder Strukturmods vorausgesetzt. Die Overworld bleibt die bestehende Minecraft-Erde.

## Mondterrain

- Eigene Dimension mit Mondhimmel, sichtbarer Erde, reduzierter Schwerkraft und eigenem Terrain.
- Regolith als Grundmaterial, Felsplateaus, Kraterfelder, Gebirgsrücken, Täler und Eisregionen.
- Biome steuern Oberflächenmaterial, Felsdichte, Eisvorkommen, Höhlenhäufigkeit und Erzverteilung.
- Kraterformen werden aus deterministischen Weltkoordinaten abgeleitet: Einschlagbecken, Randwall und umliegende Auswurfzone.
- Die Terrainfunktion muss chunkweise deterministisch sein: dieselben Weltkoordinaten ergeben unabhängig von Lade-Reihenfolge dieselben Werte.

## Höhlen und Minen

- Natürliche Höhlen entstehen aus mehreren überlagerten 3D-Rauschfeldern und regionalen Schwellenwerten.
- Große Kammern, schmale Verbindungsgänge und tiefe Kraterhöhlen erhalten unterschiedliche Parameter.
- Erzadern werden nur innerhalb gültiger Gesteinsbereiche platziert und nach Tiefe, Biom und Seltenheit gewichtet.
- Verlassene Minen, Stollen, Förderräume und kleine Bergbauanlagen werden als eigene Strukturen generiert.
- Strukturelle Minen können Lager, Fördermaschinen, Schienen-/Transportwege, Beleuchtung und verschlossene Forschungsbereiche enthalten.
- Keine vollständigen Welt- oder Chunk-Scans; nur der aktuell generierte Chunk und begrenzte Nachbarschaftsdaten dürfen beteiligt sein.

## Mond-Erze und Verarbeitung

Startmaterialien:
- Lunarium – häufiges blaues Mondmetall.
- Astralith – ungewöhnlicher Kristallrohstoff.
- Solarium – seltenes goldfarbenes Metall.
- Voidsteel – extrem seltenes Material.

Roherze können abgebaut, verarbeitet, gelagert und verkauft werden. Mondwerkzeuge und Mondrüstungen werden ausschließlich am Weltraum-Schmiedeamboss hergestellt. Normale Werkbänke und Ambosse erhalten keine Rezepte für diese Ausrüstung. Händler, Bergbauunternehmen, Fraktionen und Handelsstationen kaufen Rohstoffe und Ausrüstung; Preise reagieren auf Bestand und Nachfrage.

## Strukturen und Siedlungen

Strukturtypen:
- Kleine und große Mondminen.
- Forschungsbasen und geologische Messstationen.
- Fraktionsbasen mit Fraktionskennung und kontrolliertem Gebiet.
- Außenposten, Versorgungsdepots und Rover-Garagen.
- Kleine prozedurale Siedlungen.
- LUNARIA als besonderer, fest definierter Hauptstandort mit eigenem Layout.
- Raumhäfen und Landeanlagen.

ZENITHPOLIS bleibt ein festgelegter Overworld-Standort; ASTRA SPACE HUB bleibt eine permanente orbitale Station. Diese besonderen Orte werden nicht zufällig als generische Strukturen dupliziert.

## Fraktionen und Kriegsereignisse

Strukturen speichern eine stabile Standort-ID, Strukturklasse, Besitzerfraktion, Zustand und Inventar-/Versorgungsdaten. Dynamische Kriege können Minen, Außenposten und Basen als Ziele auswählen. Ein Besitzerwechsel aktualisiert Kontrollstatus und lokale Wirtschaft, ohne die Struktur unnötig neu zu generieren. Zerstörung und Reparatur werden zunächst über begrenzte Zustandsdaten und gezielte Blockänderungen modelliert.

## Performance und Multiplayer

- Deterministische Seeds und stabile IDs für reproduzierbare Ergebnisse.
- Begrenzte Kandidatenprüfung pro Region; keine globale Suche.
- Strukturabstände und Ausschlusszonen verhindern Überlappungen.
- Große Strukturen werden chunkweise und nur bei Bedarf platziert.
- Entfernte Fraktionsaktivitäten werden abstrakt simuliert.
- Serverseitige Weltzustände sind maßgeblich; Clients erhalten nur nötige Aktualisierungen.
- Konfigurierbare Dichte für Höhlen, Erze, Minen und Siedlungen.
- Keine dauerhafte Tick-Schleife für Terrain oder natürliche Strukturen.

## Implementierungsstatus

Dieses Dokument beschreibt Zielarchitektur und Regeln. Die Hilfsklassen im Code bilden zunächst deterministische mathematische Grundlagen und Platzierungskandidaten ab. Sie sind noch keine vollständige Dimension, kein registrierter Chunk-Generator und keine fertig platzierbaren Strukturen. Die Integration in Minecrafts Worldgen-Registrierung, Biome, Feature- und Structure-Registries folgt in getrennten, testbaren Schritten.

### Aktueller Code-Stand

- `MoonTerrainSampler` berechnet reproduzierbare Oberflächenhöhen mit mehreren Rausch-Skalen und Kraterformen.
- `MoonColumnPlanner` leitet daraus pro X/Z-Säule eine Regolithschicht von 2–4 Blöcken, darunterliegendes Mondgestein und begrenzte Höhlenbereiche ab.
- `MoonTerrainMath` liefert die deterministischen Höhlen- und Kraterberechnungen.
- Die Blöcke `lunar_regolith` (Mondgestein/Regolith) und `moon_stone` (Mondstein) sind registriert und im Kreativinventar verfügbar.
- Beide Blockmodelle verwenden derzeit noch Minecraft-Texturen als Platzhalter.

**Wichtig:** Der Column Planner ist eine Generierungsgrundlage, aber noch kein Minecraft-Chunk-Generator. Die Mondoberfläche wird dadurch noch nicht automatisch in einer eigenen Dimension erzeugt. Als nächster Integrationsschritt folgen Dimension-/Biome-Registrierung und ein Chunk-Generator, der diese Spaltenentscheidungen tatsächlich in Chunks schreibt.
