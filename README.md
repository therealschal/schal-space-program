# SCHAL SPACE PROGRAM

**Ein großes Weltraum-Mod für Minecraft Java 1.21.1 mit Fabric.**

SCHAL SPACE PROGRAM soll eine lebendige Science-Fiction-Welt erschaffen: mit Raumhäfen, Raumstationen, Mondbasen, Raumschiffen, NPC-Zivilisation, Berufen, Handel, Missionen, Crew-Alltag und dynamischen Ereignissen.

Die Welt soll auch dann weiterleben, wenn der Spieler gerade nichts unternimmt. NPCs arbeiten, reisen, handeln, transportieren Fracht, übernehmen Aufträge und reagieren auf Ereignisse.

> **Wichtig:** Diese README beschreibt den vollständigen geplanten Funktionsumfang. Ein Feature gilt erst dann als implementiert, wenn es im Mod-Code vorhanden und getestet ist. Viele der hier beschriebenen Systeme sind noch in Planung.

> **Aktueller Entwicklungsstatus:** Die Entwicklung von Home Laptop, SchalOS und den ersten Netzwerk-Komponenten ist in die erste Test- und Fehlerprüfungsphase übergegangen. Dabei werden die vorhandenen Prototypen auf Build-Fehler, Abstürze, Darstellungsprobleme und fehlerhafte Interaktionen untersucht. Noch nicht getestete oder nur als UI-Prototyp vorhandene Funktionen werden ausdrücklich nicht als fertig bestätigt.

---

## Entwicklungsziel: zuerst den vollständigen Funktionsumfang umsetzen

Das Entwicklungsziel ist, alle unten aufgeführten Features in die Mod zu integrieren, bevor der erste vollständige Gameplay-Test als Gesamtprojekt stattfindet. Die Entwicklung erfolgt trotzdem in verbundenen Modulen, damit jedes System einzeln gebaut, geprüft und später mit den anderen Systemen verbunden werden kann.

Geplante Entwicklungsbereiche:

1. Grundsysteme, Spielerdaten, Credits, Berufe, Aufträge und Fortschritt.
2. NPC-Zivilisation, sichtbare Bewohner, Tagesabläufe, Beziehungen und Axo.
3. Wirtschaft, Fracht, Handel, Lieferketten und autonome NPC-Arbeit.
4. Raumschiffe, NPC-Piloten, Crew, begehbare Innenräume und Schiffssysteme.
5. Raumhäfen, Hangars, Aufzüge, ATC, Raumstation und Mondwelt.
6. Passagierverkehr, Schiffsbesitz, Flottenverwaltung und Spezialberufe.
7. Notfälle, Rettung, Medizin, Abstürze, Reparaturen und dynamische Ereignisse.
8. Multiplayer, Performance-Optimierung, Konfiguration und Integration aller Systeme.

Kleinere Entwicklungs- und Build-Tests finden währenddessen weiterhin statt. Der vollständige Gameplay-Test ist für den Zeitpunkt vorgesehen, an dem der geplante Funktionsumfang integriert wurde.

---

# 1. Spielwelt und Orte

## 1.1 Raumhäfen auf der Erde / Overworld

### Raumhafen-Gastronomie und Spezialitäten

Die Restaurants und Kantinen in Zenithpolis, New Luno City und Astral Space Hub bieten regionale Speisen und Getränke an. Einige Spezialitäten können kleine, zeitlich begrenzte Vorteile für den nächsten Einsatz gewähren.

- Regionale Weltraum-Spezialitäten, beispielsweise Mond-Kristall-Drinks oder spezielle Schwerelosigkeits-Rationen.
- Kleine, nützliche Buffs können etwa den Sauerstoffverbrauch eines Raumanzugs reduzieren oder Reparaturarbeiten beschleunigen.
- Effekte, Dauer und Stärke hängen von der jeweiligen Speise oder dem Getränk ab.
- Buffs sollen ergänzend wirken und keine Ausrüstung, Fähigkeiten oder Teamarbeit ersetzen.
- Die Angebote unterscheiden sich je nach Standort und können Teil der lokalen Wirtschaft und NPC-Routinen sein.

Die Effekte sollen ausgewogen und klar angezeigt werden. Mehrere gleiche Effekte sollen nicht unbegrenzt stapelbar sein.


Es soll mehrere Größen und Klassen von Raumhäfen geben:

- **Klasse 1 – Außenposten:** kleiner Außenposten mit einem Landeplatz, Lager und wenigen NPCs.
- **Klasse 2 – Regionaler Raumhafen:** mehrere Landeplätze, Frachtterminal, Werkstatt und Händler.
- **Klasse 3 – Großer Raumhafen:** eine Mini-Stadt mit Hangars, Geschäften, Unterkünften und vielen Berufen.
- **Klasse 4 – Raumhafen-Stadt:** großer Komplex mit eigener Wirtschaft, mehreren Terminals und Platz für große Schiffe.

Weitere Einrichtungen:

- Frachtterminals und Lagerhallen.
- Geschäfte, Händler und Restaurants.
- Mechaniker-Werkstätten und Reparaturhangars.
- Unterkünfte und Aufenthaltsräume für Besatzungen.
- Medizinische Einrichtungen.
- Sicherheitsgebäude.
- Kontrolltürme und ATC-Arbeitsplätze.
- Beschäftigungsbüros und Crew-Terminals.
- Unterirdische Hangars mit Schiffsaufzügen.

NPCs sollen Raumhäfen selbstständig aufbauen, erweitern und weiterentwickeln können. Die Entwicklung richtet sich nach Verkehr, Nachfrage, verfügbaren Ressourcen und Wirtschaft.

## 1.2 Permanente Raumstation
### Schichtbetrieb und Feierabend auf dem ASTRAL SPACE HUB

Die NPC-Besatzung und das Stationspersonal sollen in geregelten Schichten arbeiten und erkennbare Freizeitphasen haben.

- NPCs besitzen Arbeitszeiten, Schichtpläne, Pausen und Ruhezeiten passend zu ihrem Beruf.
- Bei Schichtwechseln werden Arbeitsplätze und Aufgaben an die nächste Besatzung übergeben.
- In ruhigeren Abend- und Nachtphasen nimmt der Betrieb in manchen Hangars ab, während Kantinen und Aufenthaltsräume stärker besucht werden.
- NPCs können außerhalb ihrer Arbeitszeit Freizeitkleidung tragen, essen, sich unterhalten oder gemeinsam entspannen.
- Spieler können während bestimmter Schichtwechsel und Nachtzeiten besondere Frachtaufträge oder kurzfristige Transportangebote entdecken.
- Aufträge richten sich nach Bedarf, Personalverfügbarkeit und Stationsbetrieb; lukrative Nachtaufträge sind nicht garantiert.

Das System soll den ASTRAL SPACE HUB wie einen bewohnten Arbeitsplatz mit eigenem Tagesrhythmus wirken lassen und ist noch geplant.


**Name: ASTRAL SPACE HUB**

Die dauerhaft bewohnte Haupt-Raumstation trägt den Namen **ASTRAL SPACE HUB**. Ihr offizielles Logo ist das ausgewählte futuristische ASTRAL-SPACE-HUB-Logo: der Schriftzug „ASTRAL“ in eisigem Weiß mit blauen Leuchtakzenten, ein Sternsymbol mit umlaufenden Orbit-Bögen und „SPACE HUB“ als ergänzender Schriftzug. Es wird unter anderem an Terminals, Hangareingängen, Stationsbereichen und Raumschiffen angebracht.

Eine große, dauerhaft bewohnte Raumstation mit:

- Mehreren Hangars, Andockplätzen und Lande-/Anlegebereichen.
- Handelszentrum und Geschäften.
- Frachtzentrum und Lagerbereichen.
- Wohnbereichen, Crew-Kabinen und Aufenthaltsräumen.
- Forschungszentrum.
- Missionskontrolle.
- Restaurants und Versorgungseinrichtungen.
- Werkstätten und Reparaturhangars.
- Medizinischer Einrichtung.
- Sicherheits- und Kontrollbereichen.
- ATC und Docking-Kontrolle.

Die Station soll dauerhaft von NPCs bewohnt und betrieben werden.

### Zenithpolis – die große Overworld-Stadt

**ZENITHPOLIS** ist die große futuristische Metropole auf der Overworld. Sie ist ein bedeutender urbaner Standort im SCHAL SPACE PROGRAM und besitzt eine Verbindung zur Raumfahrt-Infrastruktur und zum Raumverkehrsnetz. Weitere Stadtviertel, Einrichtungen und Details werden im Verlauf der Planung ausgearbeitet.

### Städtischer Nahverkehr in Zenithpolis und New Luno City

Beide Großstädte erhalten ein eigenes öffentliches Nahverkehrsnetz, damit Bewohner und Besucher schnell zwischen Stadtvierteln, Raumhäfen und wichtigen Einrichtungen reisen können.

- **U-Bahnen:** Unterirdische Linien verbinden Wohnviertel, Einkaufsbereiche, Arbeitsplätze, Forschungszentren und wichtige Verkehrsknoten.
- **Monorails:** Erhöhte Strecken ergänzen die U-Bahn und verbinden größere Stadtbereiche sowie wichtige Ziele oberirdisch.
- **Stationen und Umstiege:** Haltestellen besitzen Bahnsteige, Zugänge, Beschilderung und Umsteigemöglichkeiten zwischen Linien.
- **NPC-Verkehr:** NPC-Bewohner und Besucher nutzen die Verkehrsmittel selbstständig passend zu ihren Zielen und Tagesabläufen.
- **Spieler:** Spieler können die Züge als reguläre Passagiere nutzen.
- **Stadtunterschiede:** Streckenführung, Stationendesign und Liniennetz werden an die jeweilige Stadt angepasst. In New Luno City werden die Anlagen in die Mondstadt und ihre Kuppel- beziehungsweise Druckbereiche integriert.

Die U-Bahnen und Monorails sind als geplantes Stadtverkehrssystem vorgesehen und noch nicht implementiert.

## 1.3 Minecraft-Mond
### Akustik im Vakuum und Übergänge durch Luftschleusen

Die Geräuschkulisse soll sich abhängig davon verändern, ob sich Spieler innerhalb eines druckbeaufschlagten Bereichs oder draußen im Vakuum befinden.

- Außerhalb der Druckkuppeln von NEW LUNO CITY und auf der Mondoberfläche werden Umgebungsgeräusche stark gedämpft beziehungsweise passend zur Vakuumumgebung ausgeblendet.
- Im Raumanzug bleiben ausgewählte eigene Geräusche hörbar, darunter Atemgeräusche und gedämpfte Schritt- beziehungsweise Stiefelvibrationen.
- Funkkommunikation mit Axo und anderen Crewmitgliedern bleibt über den Raumanzug-Kommunikationskanal hörbar.
- Beim Durchqueren einer Luftschleuse kehrt die normale Geräuschkulisse des Innenraums passend zum Druckaufbau zurück.
- Die Übergänge sollen weich und situationsabhängig sein, ohne wichtige Warnsignale oder Kommunikationshinweise unhörbar zu machen.

Das Akustiksystem ist geplant und noch nicht implementiert.


**Name der großen Mondstadt: NEW LUNO CITY**

NEW LUNO CITY ist die große futuristische Metropole auf dem Mond. Sie soll als bedeutender bewohnter Standort mit Wohnkuppeln, Stadtvierteln, Forschungszentren, Bergbauanlagen und einem eigenen Raumhafen entstehen. Die Stadt ist in das Raumverkehrsnetz zwischen Overworld und ASTRAL SPACE HUB eingebunden.

### Offizielle Stadtlogos

- **ZENITHPOLIS:** Das Logo zeigt eine futuristische Skyline mit einem besonders hohen zentralen Wolkenkratzer. Die Farbgestaltung verwendet Blau, Silber und Gold und unterstreicht den modernen, bedeutenden Charakter der großen Overworld-Metropole.
- **NEW LUNO CITY:** Das Logo zeigt eine Mondsichel über einer futuristischen Kuppelstadt. Silber und Hellblau prägen das Design und stellen den Bezug zur Mondstadt her.


Eine eigene Mondwelt mit:

- Grauem Mondstaub und Regolith.
- Kratern, Felsen und Gebirgszügen.
- Besonderen Mondmineralien und Eisvorkommen.
- Futuristischen Mondbasen und Wohnkuppeln.
- Raumhäfen und Landeplätzen.
- Forschungsstationen und abgelegenen Außenposten.
- Verlassenen Einrichtungen und Ausrüstung.
- Erkundungsmissionen und Rover-Strecken.
- Geringerer Schwerkraft und der Minecraft-Erde am Himmel.

Mondbasen sollen Handel, Forschung, Reparaturen, Versorgung und Expeditionen unterstützen.

### Dynamische Fußspuren und Regolith-Partikel

Die lockere Regolith-Oberfläche (Mondgestein/Mondsand) soll dynamische Spuren von Spielern und NPCs aufnehmen:

- Spieler hinterlassen beim Laufen erkennbare Stiefelabdrücke im Regolith.
- Auch laufende NPCs hinterlassen passende Fußspuren.
- Die Abdrücke orientieren sich an Bewegungsrichtung und Schrittfolge.
- Beim Auftreten werden kleine Regolith-Partikel aufgewirbelt.
- Beim Springen und Landen kann eine etwas größere, kurzlebige Staubwolke entstehen.
- Die Partikel sollen sich passend zur geringeren Mondgravitation bewegen.
- Rover können später eigene Reifenspuren und Staubaufwirbelungen hinterlassen.
- Spuren entstehen nur auf geeignetem lockerem Regolith, nicht auf massivem Mondstein.
- Anzahl, Lebensdauer und Aktualisierung der Spuren sowie Partikeleffekte werden begrenzt, damit das System auch auf schwächerer Hardware performant bleibt.

Diese Effekte sind geplant und noch nicht implementiert.

### Mondhöhlen, Mond-Erze und Weltraum-Schmiedeamboss

Die Mondwelt erhält ein eigenes Höhlen- und Bergbausystem. Unter der Oberfläche entstehen natürlich generierte Höhlen, tiefe Kraterkammern, Kristallbereiche und verlassene Bergbaustollen. Erzadern werden abhängig von Tiefe, Region und Seltenheit verteilt. Die Generierung erfolgt deterministisch aus Welt- und Chunkdaten und darf keine vollständigen Welt-Scans oder dauerhaften Hintergrundschleifen benötigen.

**Geplante Mond-Erze:**

- **Lunarium:** häufigeres blaues Mondmetall für grundlegende Mondwerkzeuge und Rüstungsteile.
- **Astralith:** ungewöhnlicher Kristallrohstoff für fortgeschrittene Ausrüstung.
- **Solarium:** seltenes goldfarbenes Metall für hochwertige Werkzeuge und Rüstung.
- **Voidsteel:** extrem seltenes Material für besonders hochwertige Ausrüstung.

Die Namen und Eigenschaften sind die festgelegten Startmaterialien; genaue Werte, Abbauwerkzeuge und Rezepte werden beim Balancing ausgearbeitet.

**Verarbeitung am Weltraum-Schmiedeamboss:**

- Mond-Erze werden zunächst zu geeigneten Rohmaterialien beziehungsweise Barren verarbeitet.
- Ausschließlich der spezielle **Weltraum-Schmiedeamboss** kann Mondmetalle zu Mondwerkzeugen und Mondrüstungen verarbeiten.
- Normale Werkbänke und normale Ambosse können diese Spezialrezepte nicht herstellen.
- Das Amboss-Menü zeigt benötigte Materialien, Rezept und Ergebnis an.
- Ausrüstung kann aus einem oder mehreren Mondmaterialien bestehen; seltene Materialien ermöglichen höherwertige Rezepte.
- Die Ausrüstung erhält eigene futuristische Designs. Werte und Spezialeffekte werden separat balanciert.

**Handel und Verkauf:**

- Roherze, verarbeitete Barren und fertige Ausrüstung können an NPC-Händler, Bergbauunternehmen, Fraktionen und Handelsstationen verkauft werden.
- Preise richten sich nach Seltenheit, lokalem Bestand, Angebot und Nachfrage sowie passenden Handelsverträgen.
- Fraktionen können eigene Minen betreiben und Mondrohstoffe für Produktion, Versorgung und Kriegswirtschaft benötigen.
- Bergbauanlagen können in dynamischen Fraktionskonflikten umkämpft werden; Besitzwechsel und Versorgung wirken sich auf die lokale Wirtschaft aus.

### Technischer Zwischenstand der Mondwelt

Bereits im Code vorhanden sind deterministische Berechnungen für Mondhöhen und Krater, ein Planer für Regolith-/Gesteinsschichten und Höhlenbereiche sowie die registrierten Blöcke **Mondgestein** und **Mondstein**. Die beiden Blöcke sind im Kreativinventar verfügbar. Ihre Texturen sind vorerst Platzhalter.

Die Dimension `schal_space_program:moon` verwendet jetzt einen eigenen registrierten Chunk-Generator. Er schreibt Mondstein und Regolith direkt in die Chunks und formt die Oberfläche ausschließlich durch deterministische Kraterbecken mit angehobenen Auswurfrändern. Die Krater werden beim Generieren der Chunks berechnet; Höhlen, Berge, Erze und Strukturen sind in diesem Schritt ausdrücklich noch nicht aktiv. Der Teleport-Befehl bleibt: `/execute in schal_space_program:moon run tp @s 0 97 0`.

**Noch offen:** Build und Ingame-Test sind noch nicht bestätigt. Die Blocktexturen sind weiterhin Platzhalter. Für bereits generierte Mond-Chunks in einer bestehenden Testwelt gilt: Die Welt muss mit einer neuen Welt getestet werden, wenn die Oberfläche dort schon flach generiert und gespeichert wurde; Minecraft generiert gespeicherte Chunks nicht automatisch neu.

### Kleinere Städte und Siedlungen – zufällig generierte Namen

Neben ZENITHPOLIS und NEW LUNO CITY gibt es kleinere Städte, Siedlungen und Außenposten. Ihre Namen werden bei der Weltgenerierung zufällig aus passenden Namensbausteinen zusammengesetzt. Die folgenden Namen sind Beispiele für mögliche Generierungen und keine fest platzierten Hauptstädte:

**Overworld – mögliche Städtenamen:**
- Aetherfall
- Novacrest
- Solhaven
- Meridian
- Westbridge
- Brightmoor
- Starford
- New Avalon

**Mond – mögliche Städtenamen:**
- Crater's Edge
- Selene Point
- Icehaven
- Vespera
- Silvercrater
- Moonridge
- Frostlight
- Cinder Bay

Kleinere Orte können je nach Welt und Generierung unterschiedlich heißen und in Größe, Bevölkerung und Ausstattung variieren. Einige entstehen als Wohnsiedlungen, Bergbauorte, Forschungsstandorte, Handelsplätze oder Versorgungsstützpunkte. Die Namenslisten dienen als Beispiele und können durch weitere zufällig kombinierte Namen erweitert werden.

## 1.3.1 Fraktionen, Kriege und Einsatzgebiete

Im Universum gibt es sechs große Fraktionen, die eigene NPC-Mitglieder, Interessen, Rufwerte, Fahrzeuge, Schiffe und Beziehungen zueinander besitzen:

- **THE FIRST EXPANSE**
- **NOVA LEGION**
- **BLUE ASCENDANCY**
- **SOLAR FRONT**
- **STARFORGE**
- **THE OUTER RING**

Die genaue Spezialisierung und politische Ausrichtung jeder Fraktion wird weiter ausgearbeitet. Fraktionen können miteinander konkurrieren, Bündnisse eingehen, kooperieren oder in besonderen dynamischen Kriegsereignissen gegeneinander kämpfen.


### Fraktionslogos

- **SOLAR FRONT:** Das Logo zeigt eine Sonne als zentrales Symbol.
- **NOVA LEGION:** Das Logo zeigt eine Supernova als zentrales Symbol.
- **STARFORGE:** Das Logo zeigt einen silbernen Stern innerhalb eines Schildes. Der Stern steht für Weltraum und Orientierung, der Schild für Schutz und Verteidigung. Cyanfarbene Akzente können den futuristischen Look ergänzen.
- **THE FIRST EXPANSE:** Das Logo zeigt Zenithpolis als zentrales Motiv.
- **BLUE ASCENDANCY:** Das Logo zeigt einen blauen Himmel mit einer strahlenden Sonne als zentrales Motiv.
- **THE OUTER RING:** Das Logo zeigt einen Planeten mit deutlich sichtbaren Ringen – angelehnt an einen Saturn.

Weitere Fraktionslogos werden festgelegt, sobald ihre Designs entschieden sind.

Fraktionen können außerdem gelegentlich eigenständig Bündnisse und Partnerschaften schließen:

- Bündnisse können zeitlich begrenzt oder langfristig sein und durch gemeinsame Interessen, Bedrohungen oder diplomatische Ereignisse entstehen.
- Verbündete Fraktionen können sich in Kriegen gegenseitig unterstützen, gemeinsame Konvois und Patrouillen organisieren, Ressourcen und Versorgung teilen oder gemeinsam strategische Einrichtungen schützen.
- Bündnisse müssen nicht dauerhaft bestehen. Veränderte Interessen, Vertragsenden oder diplomatische Ereignisse können eine Allianz verändern oder auflösen.
- Beziehungen werden für jedes Fraktionspaar getrennt verwaltet: Eine Fraktion kann mit einer anderen verbündet sein und gleichzeitig mit einer dritten konkurrieren oder im Konflikt stehen.

### Dynamische Fraktionskriege

- Kriege können als besondere Welt-Events beginnen und auch ohne direkte Beteiligung des Spielers stattfinden.
- NPC-Fraktionen stellen eigenständig passende Einheiten, Besatzungen und Flotten zusammen.
- Konflikte können auf der Overworld, auf dem Mond und im Weltraum stattfinden.
- Umkämpfte Ziele können beispielsweise Minenstandorte, Rohstoffvorkommen, Außenposten, Raumhäfen und strategische Einrichtungen sein.
- Kontrollpunkte und Einrichtungen können im Verlauf eines Konflikts den Besitzer wechseln.
- Spieler können sich an den Events beteiligen und unterschiedliche verfügbare Berufe und Crew-Rollen übernehmen.
- Nach Konflikten können Fraktionen Anlagen reparieren, Vorräte auffüllen und beschädigte Einrichtungen wiederaufbauen.
- Kriege können durch Waffenstillstände und Friedensverhandlungen enden.
- Fraktionsruf und die Beziehungen zwischen Organisationen reagieren auf tatsächliche Ereignisse und Entscheidungen.

### Ressourcenerschöpfung und Versorgung im Krieg

Kriege beeinflussen auch die Wirtschaft und die verfügbaren Vorräte der beteiligten Fraktionen. Eine Fraktion kann ihre Gegner im Verlauf eines Konflikts wirtschaftlich schwächen und ihnen Ressourcen entziehen.

- Fraktionen besitzen begrenzte Vorräte an Rohstoffen, Treibstoff, Ersatzteilen, Baumaterialien und Versorgungsgütern.
- Kriegsereignisse können Bestände und Nachschub beeinflussen. Umkämpfte Minen, Lager, Raumhäfen und Versorgungskonvois wirken sich auf die Ressourcenlage aus.
- Erfolgreiche Einsätze können dazu führen, dass eine Fraktion gegnerische Vorräte erbeutet oder gegnerische Lieferungen für eine begrenzte Zeit unterbindet.
- Ressourcen können durch Kriegsverluste, hohen Verbrauch und unterbrochenen Nachschub knapp werden.
- Ressourcenknappheit kann die Wirtschaft, Reparaturzeiten, Neubau, Fahrzeug- und Schiffsverfügbarkeit sowie die Einsatzbereitschaft einer Fraktion beeinträchtigen.
- Fraktionen können versuchen, ihre Versorgung durch alternative Handelsrouten, neue Lieferverträge, eigene Produktion oder Unterstützung von Verbündeten wiederherzustellen.
- Verbündete können Ressourcen und Versorgungsgüter teilen, um eine geschwächte Fraktion zu unterstützen.
- Nach einem Krieg können Fraktionen Vorräte auffüllen, beschädigte Infrastruktur wiederherstellen und ihre Wirtschaft erholen.
- Die Ressourcenbestände und Auswirkungen werden als abstraktes Spielwirtschaftssystem simuliert; es gibt keine unbegrenzten Vorräte oder sofortige, unbegrenzte Ressourcenverluste.

### Einsatzgebiete und Fahrzeugklassen

Fahrzeuge werden passend zu ihrem Einsatzgebiet eingesetzt. Normale Flugzeuge sind für die Overworld vorgesehen und werden nicht als Flugzeuge im Weltraum oder auf dem Mond verwendet.

**Overworld – Atmosphäre und Boden:**
- Kampfflugzeuge und Bomber-Flugzeuge.
- Transportflugzeuge und Helikopter.
- Kampfpanzer und Transportpanzer.
- Aufklärungs-, Unterstützungs- und weitere Bodenfahrzeuge.

**Mond – Bodenfahrzeuge:**
- Mondpanzer und andere gepanzerte Bodenfahrzeuge.
- Truppentransporter und Versorgungsfahrzeuge.
- Aufklärungsfahrzeuge und Rover.
- Artillerie- und Reparaturfahrzeuge.
- Medizinische und Bergungsfahrzeuge.

**Weltraum – Raumschiffe statt Flugzeuge:**
- Raumjäger und Bomber-Raumschiffe.
- Gunships und Dropships.
- Trägerschiffe und Schlachtschiffe.
- Patrouillen-, Transport- und Unterstützungsschiffe.

Alle genannten Militärfahrzeuge und militärischen Raumschiffklassen können in Fraktionskriegen und passenden Konflikt-Events eingesetzt werden. Die Auswahl richtet sich nach dem Einsatzgebiet: Flugzeuge in der Atmosphäre der Overworld, Bodenfahrzeuge auf dem Mond und Raumschiffe im Weltraum.

## 1.4 Raumverkehrsnetz

Ein dauerhaftes Verkehrsnetz verbindet:

- Raumhäfen auf der Overworld.
- Die orbitale Raumstation.
- Mondraumhäfen.
- Abgelegene Mond-Außenposten.

NPC-Frachter, Passagierschiffe und Spezialschiffe fliegen eigenständig zwischen diesen Orten. Der Spieler kann als Passagier oder Crewmitglied mitreisen.

---

# 2. Raumschiffe und Flotten

## 2.1 Schiffsklassen

| Raumschiff | Aufgabe |
|---|---|
| Frachtfrachter | Transportiert Waren und Container |
| Handelsschiff | Kauft und verkauft Waren |
| Luxushandelsschiff | Transportiert wertvolle Waren und bietet hochwertige Handelsbereiche |
| Schlachtschiff | Schützt Flotten und wichtige Einrichtungen |
| Raumjäger | Kleines, schnelles Kampfschiff |
| Trägerschiff | Transportiert und unterstützt Raumjäger |
| Medizinisches Schiff | Versorgt und transportiert Patienten |
| Rettungsschiff | Führt Rettungs- und Bergungseinsätze durch |
| Forschungsschiff | Erkundet Orte und sammelt Daten |
| Mechanikerschiff | Repariert und wartet andere Schiffe |
| Kopfgeldjägerschiff | Unterstützt Kopfgeld- und Sicherheitsaufträge |
| Passagierschiff | Transportiert Reisende |
| Refueler-Schiff | Liefert Treibstoff und betankt andere Schiffe |
| Rettungsshuttle | Erreicht kleinere Einsatzorte |
| Medizinisches Shuttle | Schneller lokaler medizinischer Transport |

## 2.1.1 Großes Passagier-Shuttle

Als erstes eigenes Passagier-Raumschiff ist ein großes Shuttle für **10–15 Passagiere** vorgesehen. Es erhält eine silber-graue Metallhülle, dunkle Cockpitfenster, dezente cyanfarbene Triebwerkslichter, kurze Tragflächen, ein ausfahrbares Fahrwerk und eine Einstiegsrampe. Das Cockpit wird vom NPC-Piloten genutzt; Passagiere erhalten einen begehbaren Innenraum mit Sitzreihen und Mittelgang.

Das Shuttle wird als eigenes Modell und später als serverseitig kontrollierte Fahrzeugeinheit mit clientseitigem Renderer umgesetzt. Boarding, Innenraum, Animationen und die erste NPC-geflogene Route von der Overworld zum Mond folgen in getrennten Entwicklungsschritten.

Die technische Modell- und Umsetzungsplanung steht in [docs/large-passenger-shuttle.md](docs/large-passenger-shuttle.md). **Der Eintrag beschreibt den Plan; das Shuttle-Modell und seine Flugmechanik sind noch nicht im Spiel implementiert.**

## 2.2 Schiffsfunktionen

- NPC-Piloten und Besatzungen.
- Automatisches Starten, Landen und Andocken.
- Eigene Flugrouten und Flugpläne.
- Selbstständige Reisen von NPC-Schiffen.
- Transport von Spielern als Passagiere.
- Begehbare Innenräume mit Korridoren und Räumen.
- Brücke, Crew-Kabinen, Kantine und Aufenthaltsräume.
- Maschinenraum und Energieversorgung.
- Frachtdeck, Lager und Transportcontainer.
- Medizinische Räume und Werkstätten, sofern die Schiffsklasse sie besitzt.
- Triebwerke, Schilde, Lebenserhaltung und Sensoren.
- Bedienbare Geschütztürme.
- Reparaturen, Wartung und Diagnose.
- Türen, Schleusen, Rampen und Landeausrüstung.
- Schiffscomputer und Statusanzeigen.

**Der Spieler kann keine Raumschiffe selbst steuern.** Alle Schiffe werden von NPC-Piloten geflogen. Der Spieler kann als Passagier mitfliegen, als Crewmitglied arbeiten, Befehle erteilen, Systeme bedienen und Geschütztürme besetzen.

## 2.3 NPC-Piloten und Commander

### Funk-Durchsagen und Bord-Atmosphäre

Passagier- und Transportschiffe erhalten ein dynamisches Durchsagesystem über ihre Bordlautsprecher. NPC-Captains und Crewmitglieder informieren Passagiere passend zur aktuellen Flugphase.

- Begrüßung und Sicherheitsinformationen vor dem Start.
- Durchsagen zu Startfreigabe, Abflug, Flugroute und erwarteter Ankunft.
- Informationen zu Verzögerungen, Umleitungen oder besonderen Ereignissen während des Flugs.
- Ankündigung des bevorstehenden Anflugs und der Landung.
- Die Texte berücksichtigen den tatsächlichen Flugstatus und aktuelle Bedingungen, statt immer dieselbe Ansage abzuspielen.
- Während der Reise können Passagiere aus den Kabinenfenstern hinaussehen: Beim Flug zum Mond wird die Erde zunehmend kleiner und der Mond sichtbar größer.

Die Ansagen sollen die Bord-Atmosphäre stärken und mit ATC, Wetter, Flugverkehr und den tatsächlichen Reisephasen zusammenarbeiten. Beispielhafte Ansagen sind nur Illustrationen; konkrete Texte werden im Spiel dynamisch ausgewählt.


Jedes regulär betriebene Spielerschiff benötigt einen NPC-Captain/Piloten und einen Commander.

- **Captain / Ship Pilot:** NPC, der das Schiff physisch fliegt und Start, Flug, Anflug, Landung und Andocken übernimmt.
- **Commander:** Gibt operative Befehle, bestimmt Ziele und Missionsprioritäten und koordiniert die Crew. Der Commander fliegt nicht.
- Der Commander kann ein Spieler oder NPC sein.
- Der Captain prüft Befehle auf Flugroute, Sicherheit, Schiffszustand und ATC-Freigaben.
- Ein Schiff ohne qualifizierten NPC-Captain kann keinen normalen Flug starten.
- Ein Schiff ohne Commander kann keine normale spielergesteuerte Flottenmission beginnen.

## 2.4 Schiffseigentum und Flotten

### Schiffsversicherung und Blackbox-Nachweise

Eigene Schiffe können gegen bestimmte Schäden und Totalverluste versichert werden. Der Versicherungsschutz muss vor einem Vorfall abgeschlossen werden und hängt vom gewählten Vertrag ab.

- Versicherungsverträge können unterschiedliche Deckung, Selbstbeteiligungen und Kosten besitzen.
- Nach einem versicherten Verlust kann die Versicherung einen Nachweis zum Unfallhergang verlangen.
- Dafür kann die Blackbox des Schiffs aus dem Wrack geborgen und bei einer zuständigen Stelle ausgewertet werden.
- Blackbox-Daten enthalten beispielsweise Flugroute, Systemstatus und aufgezeichnete Warnmeldungen vor dem Vorfall.
- Die Daten helfen dabei, Unfälle, technische Defekte und absichtliche Beschädigungen voneinander zu unterscheiden.
- Spieler können Bergungsaufträge annehmen oder selbst zum Wrack fliegen, um die Blackbox zu sichern.
- Ohne verwertbare Nachweise kann sich die Prüfung verzögern oder die Auszahlung je nach Vertrag eingeschränkt sein.

Versicherung, Wrackbergung und Blackbox-Auswertung sollen mit dem Schiffsbesitz, dem Schrottsammler-Beruf und dem Fraktionssystem zusammenarbeiten.


Spieler können Schiffe mit Ingame-Credits erwerben, zum Beispiel über Händler, Terminals und Aufträge.

Jedes Schiff speichert unter anderem:

- Eindeutige Schiffs-ID und Besitzer.
- Modell, Klasse, Name und Registrierung.
- Aktuellen Standort und Status.
- Rumpfzustand und Systemschäden.
- Treibstoff, Wartungsbedarf und Ausrüstung.
- Fracht und aktive Aufträge.
- Zugewiesenen NPC-Captain und Crew.

Ein Flotten-Terminal ermöglicht:

- Eigene Schiffe anzeigen, umbenennen und verwalten.
- NPC-Piloten und Crew zuweisen.
- Schiffe einlagern, abrufen und verlegen.
- Treibstoff, Schäden, Fracht und Wartung prüfen.
- Zugriffsrechte verwalten.
- Einsatzbereitschaft und aktive Routen anzeigen.


## 2.4.1 Schiffs-Mietsystem

Spieler und NPC-Organisationen können Schiffe zeitlich begrenzt mieten, ohne sie dauerhaft kaufen zu müssen. Die Vermietung läuft vollständig über Ingame-Credits.

- Mietangebote bei Schiffshändlern, Raumhäfen und Flotten-Terminals.
- Auswahl verschiedener Schiffsklassen, abhängig von Ruf, Qualifikation und Verfügbarkeit.
- Anzeige von Mietpreis, Mietdauer, Kaution, Treibstoffzustand und erlaubter Nutzung vor Vertragsabschluss.
- Kurzzeitmiete für einzelne Aufträge sowie längere Mietverträge für Expeditionen oder regelmäßige Einsätze.
- Bei Übergabe wird der Zustand des Schiffs gespeichert und im Mietvertrag festgehalten.
- Der Spieler kann einen NPC-Captain und eine Crew zuweisen; der Spieler bleibt Passagier oder Crewmitglied und steuert das Schiff nicht selbst.
- Mietschiffe können für erlaubte Fracht-, Passagier-, Erkundungs- und Unterstützungsaufträge eingesetzt werden.
- Während der Mietzeit trägt der Mieter die vereinbarten laufenden Kosten, zum Beispiel Treibstoff und reguläre Nutzungsgebühren.
- Schäden, fehlende Ausrüstung oder nicht zurückgegebene Mietgegenstände werden bei der Rückgabe anhand des gespeicherten Übergabezustands geprüft.
- Bei ordnungsgemäßer Rückgabe wird die Kaution zurückerstattet. Offene Gebühren oder vertraglich festgelegte Schäden können davon abgezogen werden.
- Verlängerung ist möglich, wenn das Schiff nicht bereits für einen anderen Auftrag oder Kunden reserviert ist.
- Bei verspäteter Rückgabe können zusätzliche Ingame-Gebühren entstehen; ein aktiver Notfall oder eine vom Betreiber verursachte Verzögerung wird gesondert behandelt.
- Mietverträge besitzen eine eindeutige ID, Start- und Endzeit, Schiff-ID, Mieter, Preis, Kaution, Rückgabestatus und dokumentierten Zustand.
- Ein Miet-Terminal zeigt aktive Verträge, verbleibende Mietzeit, Rückgabeort, Kosten und mögliche Verlängerungen.
- NPCs können Schiffe ebenfalls mieten, wenn ihre Aufgabe oder Organisation dies benötigt. Verfügbarkeit und Mietpreise richten sich nach dem lokalen Bestand und der Nachfrage.
- Mietschiffe dürfen nicht gleichzeitig an mehrere Mieter vergeben oder doppelt für unvereinbare Aufträge gebucht werden.

Mietschiffe bleiben Eigentum des Vermieters und werden nach Vertragsende zurückgegeben. Das Mietsystem ergänzt den dauerhaften Schiffskauf und ersetzt ihn nicht.

## 2.5 Schiffsanimationen

Schiffe erhalten zustandsbasierte Animationen:

- Fahrwerke fahren vor der Landung aus und nach dem Start ein.
- Hangar- und Schleusentüren öffnen und schließen.
- Frachttüren, Laderampen und Frachtheber bewegen sich beim Be- und Entladen.
- Beschädigte Bauteile können hängen bleiben oder nur teilweise funktionieren.
- Bewegungen werden serverseitig als Zustand verwaltet und clientseitig flüssig dargestellt.

## 2.6 Hangars mit Aufzügen

Große Raumhäfen können unterirdische Hangars mit Schiffsaufzügen besitzen.

- Das Schiff steht in einem unterirdischen Hangar auf einer Plattform.
- Nach einer Abrufanfrage wird der Bereich geprüft und vorbereitet.
- Hangartore öffnen sich und die Plattform fährt sichtbar nach oben.
- Oben wird die Plattform verriegelt und das Schiff freigegeben.
- Beim Einlagern landet das Schiff auf der Plattform, wird gesichert und fährt nach unten.
- Sicherheitsbereiche, Verriegelungen, Warnlichter und Notstopps verhindern gefährliche Bewegungen.
- Zu große oder beschädigte Schiffe nutzen geeignete Oberflächenhangars oder Landeplätze.
- Orbitale Hangars verwenden passende Docking-Systeme statt Bodenaufzügen.

---


## 2.7 Raumschiff-Hersteller und Schiffsfirmen

Im Universum gibt es sechs große Raumschiff-Hersteller. Jede Firma besitzt eine eigene Identität, Spezialisierung, Designsprache, Preisklasse und eigene Schiffmodelle. Die Firmen konkurrieren um Kunden, Aufträge und Marktanteile.

### ASTRION Dynamics
**Spezialisierung:** Premium- und Luxusschiffe.
- Luxushandelsschiffe und hochwertige Passagierschiffe.
- Elegante Langstrecken- und Erkundungsschiffe.
- Komfortable Innenräume und fortschrittliche Bordtechnik.
- Eher hohe Preise und anspruchsvolle Kunden.

### IRONCLAD Industries
**Spezialisierung:** Industrie, Fracht und schwere Arbeitsschiffe.
- Große Frachtfrachter und Containertransporter.
- Bergungs- und Abschleppschiffe.
- Mechaniker- und Reparaturschiffe.
- Robuste Konstruktionen, hohe Nutzlast und wartungsfreundliche Systeme.

### VANGUARD Aerospace
**Spezialisierung:** Militär- und Sicherheitsschiffe.
- Schlachtschiffe und Trägerschiffe.
- Raumjäger und Begleitschiffe.
- Patrouillen- und Sicherheitsfahrzeuge.
- Schwerpunkt auf Schutz, Widerstandsfähigkeit und taktischen Systemen.

### NOVACORE Systems
**Spezialisierung:** Medizin, Rettung und fortschrittliche Systeme.
- Medizinische Schiffe und Hospitalschiffe.
- Rettungsshuttles und schnelle Einsatzschiffe.
- Forschungs- und Spezialschiffe.
- Fortschrittliche Sensorik, medizinische Ausstattung und effiziente Bordsysteme.

### HELIX Propulsion
**Spezialisierung:** Treibstoffversorgung und Antriebstechnik.
- Refueler-Schiffe und mobile Tanker.
- Treibstoff- und Versorgungstransporter.
- Spezialschiffe für Antriebswartung.
- Schwerpunkt auf Treibstoffkapazität, effizienten Antrieben und Versorgungssystemen.

### ORBITAL Frontier
**Spezialisierung:** Erkundung und Expeditionen.
- Langstrecken-Erkundungsschiffe.
- Wissenschafts- und Forschungsschiffe.
- Expeditionsschiffe und mobile Außenposten-Unterstützung.
- Schwerpunkt auf Reichweite, Sensoren, Forschungslaboren und autonomer Versorgung.

### Gemeinsame Wirtschaft und Werften
- Jede Firma besitzt eigene Händler, Werften und Verkaufsangebote an passenden Raumhäfen oder Stationen.
- Firmen entwickeln und verkaufen eigene Schiffmodelle mit individuellen Namen, Klassen, Lackierungen und Innenraumdesigns.
- Schiffe können je nach Modell gekauft, gemietet oder über besondere Verträge verfügbar werden.
- Firmen konkurrieren anhand von Preis, Qualität, Lieferzeit, Verfügbarkeit und Ruf.
- Der Ruf des Spielers bei einer Firma kann Rabatte, bessere Angebote, exklusive Modelle und besondere Aufträge freischalten.
- NPC-Organisationen kaufen, mieten und betreiben Schiffe dieser Hersteller und beeinflussen dadurch die Nachfrage.
- Werften können sichtbare Bau- und Wartungsbereiche besitzen. Der Baufortschritt wird als begrenzter, serverseitig gespeicherter Prozess simuliert.
- Firmen können auf Nachfrage reagieren und ihr Angebot im Laufe der Spielweltentwicklung anpassen.


# 3. Begehbare Schiffe und Bordleben

Spieler sollen sich während der Reise frei in begehbaren Schiffen bewegen können.

## 3.1 Räume

- Brücke und Cockpit.
- Crew-Kabinen und Schlafräume.
- Kantine und Aufenthaltsraum.
- Maschinenraum und Reaktorkammer.
- Frachtdeck und Lager.
- Medizinischer Raum.
- Sicherheitsraum.
- Schleusen und Dockingbereich.
- Beobachtungsraum mit Fenstern.
- Arbeitsplätze und Terminals.

## 3.2 Interaktionen

- Türen, Schleusen und Aufzüge bedienen.
- Terminals für Energie, Navigation, Fracht und Diagnose verwenden.
- Container öffnen und Fracht bewegen.
- Sitzplätze und Arbeitsstationen benutzen.
- Schäden vor Ort untersuchen und reparieren.
- Mit NPC-Crew sprechen und zusammenarbeiten.

## 3.3 Passagierkamera

Während der Spieler in einem Schiff sitzt, kann er zwischen zwei Ansichten wechseln:

- Innenansicht im Schiff.
- Dritte-Person-Außenkamera, die das Schiff von außen zeigt.

Die Außenkamera kann um das Schiff gedreht und gezoomt werden. Sie folgt der tatsächlichen Schiffsposition und -ausrichtung und soll Kollisionen mit Wänden und Umgebung vermeiden. Die Kamera ändert nicht die Flugsteuerung: Der NPC-Captain bleibt am Steuer.

## 3.4 Energie und Lebenserhaltung

### Raumanzüge und Sauerstoff-Management

Auf dem Mond und bei Weltraum-Spaziergängen außerhalb von Astral Space Hub benötigen Spieler und NPCs geeignete Raumanzüge. Raumanzüge verfügen über einen begrenzten Sauerstoffvorrat, der während des Aufenthalts außerhalb sicherer, unter Druck stehender Bereiche verbraucht wird.

- Raumanzüge schützen vor der lebensfeindlichen Umgebung auf dem Mond und im freien Weltraum.
- Der Sauerstoffvorrat ist begrenzt und muss rechtzeitig nachgefüllt werden.
- Astral Space Hub erhält Luftschleusen und Sauerstoff-Nachfüllstationen.
- New Luno Citys bewohnbare Kuppeln und Außenbereiche erhalten eigene Luftschleusen und Nachfüllmöglichkeiten.
- Das Verlassen und Betreten sicherer Bereiche soll über passende Schleusenabläufe erfolgen.
- Sauerstoffverbrauch und Nachfüllung sollen für Spieler und NPCs nachvollziehbar und performant simuliert werden.

Das System soll Erkundung und Außenmissionen planbarer machen, ohne unnötige Wartezeiten oder unfaire Überraschungen zu erzeugen.


- Reaktor oder Energiequelle versorgt Triebwerke, Schilde, Beleuchtung, Sensoren und Lebenserhaltung.
- Energieverbrauch und Reserven werden angezeigt.
- Bei Energiemangel können Systeme priorisiert werden.
- Sauerstoffversorgung und Druck werden in bewohnten Bereichen überwacht.
- Schleusen trennen Innen- und Außenbereiche.
- Türen können bei Druckverlust automatisch schließen.
- Triebwerke und Schilde besitzen Zustände, die diagnostiziert und repariert werden können.

## 3.5 Crew-Alltag

- Schichtpläne, Pausen, Essen und Schlaf.
- Crew-Unterkünfte und persönliche Bereiche.
- Kantinen und Gemeinschaftsräume.
- Gespräche, Freundschaften und Rivalitäten.
- NPCs gehen zu Arbeitsplätzen und nutzen passende Stationsblöcke.
- Entfernte Crew wird vereinfacht simuliert.


## 3.6 Freundschaften, Crew-Wohnungen und Einladungen

### Bord-Entertainment und Kantine

Auch während längerer Flüge sollen Passagiere und Crew das Schiff als bewohnten Ort erleben können. Dafür erhalten größere Schiffe Aufenthaltsbereiche und einfache Unterhaltungsmöglichkeiten.

- Eine Kantine bietet Weltraum-Proviant und passende Getränke an.
- Spieler und NPC-Crewmitglieder können während geeigneter Flugphasen essen und Zeit in Gemeinschaftsbereichen verbringen.
- Ein Schiffscomputer bietet kleine, optionale Minispiele zur Unterhaltung an.
- Eine Live-Flugkarte zeigt die Route sowie bekannte aktive Schiffe und den Verkehr im System.
- Die Flugkarte aktualisiert sich mit den verfügbaren Verkehrsdaten und kann zur Orientierung und Beobachtung genutzt werden.
- Kantine, Computer und Gemeinschaftsbereiche sollen in begehbaren Schiffen als echte interaktive Räume umgesetzt werden.

Die Funktionen sollen während Langstreckenflügen – etwa zur Mondwelt und in einer späteren Mars-Erweiterung – für mehr Bordleben sorgen. Sie dürfen die eigentliche Flugsteuerung durch den NPC-Captain nicht ersetzen und sollen die Leistung auf schwächeren Geräten berücksichtigen.


Crew-Mitglieder sind nicht nur Arbeitskräfte, sondern können echte Freunde des Spielers werden. Beziehungen entwickeln sich durch gemeinsame Reisen, Gespräche, Missionen und den Alltag an Bord.

- Jedes Crew-Mitglied kann eine eigene Persönlichkeit, Vorlieben, Interessen und eine individuelle Beziehung zum Spieler besitzen.
- Durch gemeinsame Einsätze, Gespräche, Hilfe und Zeit miteinander kann eine Freundschaft entstehen und sich weiterentwickeln.
- Crew-Mitglieder haben normalerweise ein eigenes Apartment oder Zuhause an einem ihrer Lebensorte:
  - auf der Erde / Overworld,
  - auf dem Mond,
  - oder auf der orbitalen Raumstation.
- Die Wohnung bleibt ihr persönlicher Rückzugsort. Dort können sie außerhalb ihrer Schicht Zeit verbringen, sich ausruhen und andere NPCs treffen.
- Der Wohnort wird dauerhaft gespeichert. Crew-Mitglieder können zwischen Wohnung, Arbeitsplatz, Raumhafen und aktiven Einsätzen reisen.
- Befreundete Crew-Mitglieder können den Spieler freiwillig zu Geburtstagen, Feiern, gemeinsamen Essen oder anderen persönlichen Veranstaltungen einladen.
- Einladungen enthalten Ort, Zeit und Anlass und können über Nachrichten, Terminals oder direkte Gespräche übermittelt werden.
- Der Spieler kann zusagen oder absagen. Bei einer Zusage wird der Termin vorgemerkt und die Crew berücksichtigt Reisezeit, Schichten und aktive Missionen.
- Geburtstage werden für NPCs individuell gespeichert und können jedes Jahr wiederkehren. Freunde können kleine Geschenke, Glückwünsche oder eine Feier vorbereiten.
- Der Spieler kann Crew-Mitglieder ebenfalls zu eigenen Feiern oder Treffen einladen.
- Auch Crew-Mitglieder können untereinander Freundschaften schließen und eigene Treffen oder Feiern organisieren.
- Nicht jede Einladung ist garantiert: Schichtdienst, Reisen, Notfälle und persönliche Verfügbarkeit können Termine verändern.
- Beziehungen sollen natürlich wirken. Freundschaft ist freiwillig und entsteht nicht automatisch durch das bloße Anheuern eines NPCs.
- Ein Beziehungs- und Kalender-System speichert Freundschaftsstufe, wichtige gemeinsame Erlebnisse, Geburtstage, Einladungen und zugesagte Termine.

Das System ist mit Crew-Verwaltung, NPC-Tagesabläufen, Wohnungen, Passagierverkehr und dem Rufsystem verbunden. Es soll dafür sorgen, dass man seine Crew auch außerhalb der Arbeit als Personen kennenlernt.

---

# 4. Lebendige NPC-Zivilisation

NPCs sollen richtige Bewohner und wirtschaftliche Akteure sein, keine bloßen Dekorationsfiguren.

Jeder NPC kann besitzen:

- Eindeutige ID, Namen und eine individuell gespeicherte Persönlichkeit.
- Beruf, Fähigkeiten und Erfahrungsstufen.
- Tagesabläufe, Schichten, Pausen und Ruhezeiten.
- Freundschaften, Beziehungen und Rivalitäten.
- Inventar und Ausrüstung.
- Eigene Aufträge und Handelsbeziehungen.
- Zugewiesene Schiffe, Fahrzeuge und Crew-Teams.
- Wohnort, Arbeitsplatz und Reiseziele.

### Persönlichkeit und Tagesabläufe

NPC-Persönlichkeiten sollen sich aus mehreren individuellen Charakterzügen zusammensetzen. Das aktuelle Grundmodell kennt unter anderem:

- Friendly – freundlich und kontaktfreudig.
- Curious – neugierig und erkundungsfreudig.
- Quiet – ruhig und zurückhaltend.
- Ambitious – ehrgeizig und zielorientiert.
- Cheerful – fröhlich und optimistisch.
- Serious – ernst und sachlich.
- Helpful – hilfsbereit.
- Adventurous – abenteuerlustig.

Die Tagesplanung richtet sich nach Beruf und Zeit. Bürger können Arbeitsphasen, Pausen, Freizeit und Ruhezeiten haben. Bestimmte Tätigkeiten – etwa Sicherheits- oder Schichtdienste – können auch nachts stattfinden. Die Simulation soll nur einen begrenzten Teil der Bürger pro Durchlauf verarbeiten, damit große NPC-Bevölkerungen nicht jeden Server-Tick belasten.

**Wichtig zum Entwicklungsstand:** Persönlichkeitsdaten und eine erste berufabhängige Aktivitätsplanung sind bereits als Daten- und Simulationsgrundlage vorhanden. Sichtbare NPCs laufen dadurch noch nicht automatisch zu Arbeitsplätzen oder Wohnungen. Dafür fehlen noch die Weltinteraktionen, Wegeplanung und vollständige Verknüpfung mit Gebäuden.

NPCs sollen selbstständig:

- Arbeiten und Berufe ausüben.
- Waren kaufen, verkaufen und transportieren.
- Aufträge annehmen und abschließen.
- Zwischen Raumhäfen, Stationen und Mondbasen reisen.
- Schiffe und Crew verwalten.
- Auf Notrufe und Ereignisse reagieren.
- Raumhäfen und Einrichtungen nutzen und weiterentwickeln.
- Mit anderen NPCs interagieren.

## 4.1 NPC-Berufe

Beispiele:

- Frachtarbeiter / Cargo Operator.
- Mechaniker und Ingenieur.
- Sanitäter / Medic.
- Rettungskraft.
- Kopfgeldjäger.
- Entdecker.
- Sicherheitskraft.
- Geschützturmbediener.
- Raumschiffpilot.
- ATC-Controller.
- Refueler.
- Navigator und Kommunikationsoffizier.
- Händler und Passagierbetreuer.
- Dock-Arbeiter und Stationsoperator.

## 4.2 Axo – persönlicher KI-Begleiter

Axo ist ein menschlich aussehender Minecraft-Begleiter mit dunkelgrauer Rüstung und leuchtend cyanfarbenen Details.

Axo soll:

- Dem Spieler folgen und ihn verteidigen.
- In der Nähe selbstständig erkunden.
- Kämpfen und Gefahren erkennen.
- Ausgewählte nützliche Gegenstände sammeln.
- Ausrüstung verbessern.
- Ein eigenes Inventar besitzen.
- Auf Gesundheit und Nahrung achten.
- Vor Gefahren warnen.
- Mit dem Spieler sprechen und auf Befehle reagieren.
- Als Teamkollege an Missionen teilnehmen.

Befehle:

- Folgen.
- Verteidigen.
- Erkunden.
- Sammeln.
- Warten.
- Interagieren.

Axo kann außerdem einen eigenen Beruf ausüben oder vom Spieler einem Auftrag zugewiesen werden. Er erledigt echte Verträge, erhält Credits und Berufserfahrung und kann entweder ein gemeinsames Konto mit dem Spieler oder ein eigenes Konto verwenden. In der Ferne wird Axo vereinfacht simuliert.

---

# 5. Berufe, Karriere und Fortschritt

Spieler und NPCs können Berufe ausüben und darin aufsteigen.

**Verbindliche Rollenregel:** Alle Berufe und Crew-Rollen stehen Spielern und NPCs offen – mit genau einer Ausnahme: **Captain / Ship Pilot ist NPC-only.** Spieler können also Commander, Mechaniker, Medic, Navigator, Geschützturmbediener, ATC-Controller, Refueler und alle anderen unterstützten Rollen übernehmen, aber niemals ein Schiff fliegen.

## 5.1 Karrierefunktionen

- Berufserfahrung und eigene XP pro Beruf.
- Erfahrungsstufen und Ränge.
- Bezahlung in Ingame-Credits.
- Beförderungen.
- Neue Aufträge und längerfristige Arbeitsverträge.
- Neue Ausrüstung und Arbeitsmöglichkeiten.
- Zugang zu weiteren Einrichtungen.
- Ruf bei Organisationen und Fraktionen.
- Berufsspezifische Anforderungen und Qualifikationen.


## 5.1.1 Rufabhängige Bezahlung und bessere Verträge

Der Ruf des Spielers soll sich direkt auf seine Verdienstmöglichkeiten auswirken. Wer zuverlässig arbeitet, Aufträge erfolgreich abschließt und sich einen guten Namen macht, kann bessere Bezahlung und attraktivere Arbeitsverträge erhalten.

- Arbeitgeber und Organisationen berücksichtigen den Ruf des Spielers bei der Berechnung von Angeboten.
- Mit steigendem Ruf können Grundlöhne, Auftragsbelohnungen und Schichtzulagen steigen.
- Hoch angesehene Fachkräfte können Zugang zu besser bezahlten Aufträgen, verantwortungsvolleren Positionen und langfristigen Verträgen erhalten.
- Besonders gute Leistungen können Boni auslösen, zum Beispiel für pünktliche Lieferungen, erfolgreiche Rettungen, sorgfältige Reparaturen oder schwierige Einsätze.
- Unterschiedliche Fraktionen und Arbeitgeber bewerten den Spieler getrennt. Ein hoher Ruf bei einer Handelsorganisation garantiert nicht automatisch Top-Bezahlung bei einer Sicherheitsfirma.
- Berufserfahrung und Qualifikationen bleiben ebenfalls wichtig: Ruf allein ersetzt keine erforderlichen Fähigkeiten oder Zertifikate.
- Schlechte Zuverlässigkeit, Vertragsabbrüche oder vermeidbare Schäden können Angebote verschlechtern oder bestimmte Arbeitgeber abschrecken.
- Bereits vereinbarte Löhne werden nicht nachträglich heimlich geändert. Neue Konditionen gelten transparent vor Annahme eines Auftrags oder Vertrags.
- NPC-Arbeitgeber nutzen nachvollziehbare Gehaltsstufen und begrenzte Budgets, damit die Wirtschaft stabil bleibt.
- Das System zeigt vor Vertragsannahme Grundlohn, mögliche Boni, Zuschläge und Gesamtbelohnung an.

Ruf soll sich also lohnen: Ein Spieler, der sich einen guten Namen aufbaut, verdient langfristig mehr und bekommt Zugang zu besseren beruflichen Möglichkeiten.

## 5.2 Crew-Rollen

### Kommando und Navigation
- Commander.
- Captain / Ship Pilot (nur NPC).
- First Officer.
- Navigator.
- Communications Officer.

### Technik und Wartung
- Engineer.
- Mechanic.
- Systems Operator.
- Refueler.

### Sicherheit und Taktik

#### Zoll- und Sicherheitskontrollen an Raumhäfen

Raumhäfen und wichtige Grenzübergänge zwischen Fraktionszonen erhalten Zoll- und Sicherheitskontrollen für Passagiere und Fracht.

- NPC-Sicherheitskräfte kontrollieren Passagiere und untersuchen ausgewählte Fracht vor dem Boarding oder vor dem Verlassen einer Fraktionszone.
- Scanner können verbotene Waren und Schmuggelware erkennen.
- Fraktionen können eigene Einfuhr- und Ausfuhrregeln sowie Listen verbotener Güter besitzen.
- Bei auffälligen Funden können zusätzliche Kontrollen, Beschlagnahmungen oder weitere Sicherheitsmaßnahmen folgen.
- Spieler können selbst als **Security Officer** an Kontrollpunkten und Gates arbeiten.
- Sicherheitskontrollen sollen mit Passagierterminals, Frachtverwaltung, Fraktionsruf und den jeweiligen Regeln der Zielzone verbunden sein.

Kontrollen sollen nachvollziehbar und fair ablaufen. Nicht jede Fracht wird automatisch als verdächtig behandelt; Umfang und Häufigkeit hängen von den geltenden Regeln und der jeweiligen Situation ab.

- Turret Operator.
- Security Officer.
- Tactical Officer.

### Fracht, Passagiere und Handel
- Cargo Operator.
- Quartermaster.
- Passenger Attendant.
- Trader.

### Medizin und Notfälle
- Medic.
- Rescue Worker.
- Search Operator.

### Raumhafen und Station
- ATC Controller.
- Dock Worker.
- Station Operator.
- Explorer.

Welche Positionen benötigt werden, hängt von der Schiffsklasse und dem Auftrag ab. Ein kleines Shuttle benötigt weniger Crew als ein großer Frachter, ein Träger oder ein medizinisches Schiff.

## 5.3 Crew-Verwaltung

Ein Crew Management Terminal ermöglicht:

- NPC-Crew anwerben und einstellen.
- Crew-Mitglieder entlassen.
- Rollen, Schiffe, Abteilungen und Missionen zuweisen.
- Haupt- und Nebenqualifikationen verwalten.
- Fähigkeiten, XP, Verfügbarkeit, Schichten und Lohn anzeigen.
- Ruhezeiten und Schichtpläne festlegen.
- Crew-Mitglieder befördern.
- Teams und Vorlagen für Missionstypen speichern.
- Fehlende Qualifikationen und Ersatzpersonal erkennen.
- Arbeitsverlauf, Verträge und Leistung prüfen.

Ein NPC darf nicht gleichzeitig zwei aktive Aufgaben haben. Konsequente Änderungen wie Entlassung oder Versetzung während eines laufenden Einsatzes benötigen eine Bestätigung.

## 5.4 Captain und Commander

- Jedes regulär betriebene Spielerschiff braucht einen NPC-Captain und einen Commander.
- Der NPC-Captain fliegt das Schiff.
- Der Commander gibt Befehle, wählt Ziele und koordiniert die Crew.
- Der Spieler kann selbst Commander sein.
- Mehrere Spieler können unterschiedliche qualifizierte Rollen auf demselben Schiff übernehmen.
- Spieler können an sicheren Arbeitsplätzen oder Crew-Terminals zwischen freien, qualifizierten Rollen wechseln.

---

# 6. Fracht, Handel und Wirtschaft

Das Universum besitzt eine dynamische Ingame-Wirtschaft.

Geplante Funktionen:

- Frachtaufträge und Transportcontainer.
- Lagerhäuser und Frachtterminals.
- Warenbestände und Warenpreise.
- Händler und Handelsangebote.
- Lieferketten und Handelsrouten.
- Frachter-Konvois.
- Seltene Waren und besondere Lieferaufträge.
- Selbstständige NPC-Bestellungen.
- Lieferungen zwischen Raumhäfen, Raumstation und Mondbasen.
- Frachtstatus: intakt, verspätet, beschädigt oder verloren.
- Angebot und Nachfrage beeinflussen Preise und Auftragsbelohnungen.
- NPCs kaufen, verkaufen und transportieren Waren eigenständig.
- Spieler können als Frachtarbeiter, Händler, Quartermaster oder Mechaniker arbeiten.

Die Wirtschaft verwendet begrenzte Inventare und regelmäßige Aktualisierungen, damit nicht jedes einzelne Item und jeder entfernte NPC ständig simuliert werden muss.

---

# 7. Passagierverkehr und Tickets

NPC-gesteuerte Passagierschiffe verbinden Raumhäfen, Raumstation und Mondbasen.

- Regelmäßige Fahrpläne und geplante Abfahrten.
- Sonderfahrten, Charter und Notfalltransporte.
- Abfahrtstafeln mit Ziel, Schiff, Gate/Hangar und Status.
- Tickets werden mit Ingame-Credits bezahlt.
- Sitzplätze und Passagierkapazität werden verwaltet.
- NPC-Passagiere warten, steigen ein, reisen und steigen aus.
- Spieler können Tickets kaufen und als Passagiere mitreisen.
- Spieler können als Passenger Attendant oder Terminalpersonal arbeiten.
- Verspätungen, Ausfälle, Umleitungen und Erstattungen.
- Boarding über Gate, Hangar, Schleuse oder Dockingbrücke.
- Spieler können sich in freigegebenen Passagierbereichen bewegen und Sitzplätze wählen.
- Außenkamera während der Reise ist verfügbar.
- NPC-Piloten bleiben für alle Flüge verantwortlich.

Es gibt keine Echtgeldkäufe oder Echtgeld-Paywalls für Reisen.

---

# 8. ATC, Hangar-Anfragen und Docking

Vor einer Landung oder einem Andockvorgang muss eine Hangar- oder Landeplatzanfrage bei ATC gestellt werden.

- Jeder autorisierte Crew-Angehörige kann eine Anfrage stellen – Spieler, Axo oder NPC.
- ATC prüft Schiffsgröße, Hangartyp, Belegung und Verkehr.
- ATC weist einen geeigneten Hangar oder Landeplatz zu.
- Bei Belegung gibt es Warteschlangen, Alternativen oder eine Ablehnung.
- Nach der Landung bleibt der Platz für das Schiff reserviert.
- Für den Abflug wird eine Startfreigabe benötigt.
- Notfälle erhalten Priorität und werden mit der verfügbaren Infrastruktur koordiniert.

ATC ist ein Beruf für Spieler und NPCs. Spieler können im Kontrollturm oder auf der Raumstation Anfragen bearbeiten, Plätze zuweisen, Warteschlangen verwalten und Freigaben erteilen.

---

# 9. Refueling und Treibstoffversorgung

Der Refueler-Beruf steht Spielern und NPCs offen.

- Mobile Refueler-Schiffe liefern Treibstoff.
- Betankung an Raumhäfen, Raumstationen und geeigneten Einsatzorten.
- Treibstoffverträge und Lieferaufträge.
- Treibstoffbestände und Verbrauch werden gespeichert.
- Refueler-Crew bedient Ausrüstung und überwacht den Transfer.
- NPC-Refueler können selbstständig Aufträge übernehmen.
- Spieler können als Refueler arbeiten und Credits sowie Berufserfahrung verdienen.

---

# 10. Zufällige Ereignisse und dynamische Welt

## 10.1 The Sky Armada – Die Himmelsarmada

Eine große Flotte aus tatsächlichen Raumschiffen erscheint im Universum. Sie kann bestehen aus:

- Frachtern und Handelsschiffen.
- Luxushandelsschiffen.
- Schlachtschiffen und Raumjägern.
- Trägerschiffen.
- Medizinischen und Rettungsschiffen.
- Forschungsschiffen.

Die Flotte kann Raumstationen besuchen, Hangars oder Landeplätze anfragen, landen oder andocken, Handel treiben, NPCs aussteigen lassen, Missionen anbieten und später wieder abfliegen.

## 10.2 Absturz- und Notfallereignisse

Schiffe können in verschiedenen Gebieten in Not geraten oder abstürzen:

- Auf der Overworld.
- Auf dem Mond.
- Im Wasser.
- In Wäldern und Gebirgen.
- Im Weltraum oder Orbit.

Mögliche Folgen:

- Persistente Wracks mit gespeichertem Schiffszustand.
- Beschädigte Rumpfteile und wichtige abgetrennte Komponenten.
- Verstreute Frachtcontainer.
- Überlebende NPCs an sicheren Sammelpunkten oder in Rettungskapseln.
- Notrufe und Rettungsaufträge.
- Bergung, Reparatur und Abschleppen.

Für Performance werden nur wenige wichtige Teile als echte bewegliche Objekte simuliert. Die meisten Wracks werden nach dem Ereignis zu statischen, interaktiven Orten.

## 10.3 Weitere Ereignisse

- Meteoritenschauer.
- Stromausfälle auf Raumstationen.
- Rettungseinsätze.
- Notlandungen.
- Begleitschutz für Frachter-Konvois.
- Weltraumfestivals.
- Motorausfälle und Systemschäden.
- Erkundung verlassener Raumschiffe.
- Notrufe von NPCs.
- Ausfälle von Hangars oder Raumhafen-Systemen.


---

# 11. Rettung, Medizin und Notfallsystem

## 11.1 Notfall-Evakuierung und Rettungskapseln im Multiplayer

Schiffe erhalten für schwere Notfälle geeignete Rettungskapseln. Wenn ein Schiff im Koop-Modus stark beschädigt wird und kritische Systeme – beispielsweise der Reaktor – einen gefährlichen Zustand erreichen, kann die Crew gemeinsam evakuiert werden.

- Spieler und NPC-Crew können bei einem geeigneten Notfall die Rettungskapseln erreichen und das Schiff verlassen.
- Rettungskapseln bringen ihre Insassen in einen sicheren Abstand zum beschädigten Schiff.
- Über den Notruf-Funk können die Überlebenden ihre Position und den Rettungsbedarf melden.
- NPC-Rettungsschiffe können auf den Notruf reagieren und die Gruppe aufnehmen.
- Andere Spieler und befreundete Crews können ebenfalls zur Hilfe kommen und eine Bergung durchführen.
- Gerettete Spieler können anschließend zu einem Raumhafen oder einer geeigneten Station transportiert werden.
- Rettungskapseln, Notrufe und Rettungsstatus müssen im Multiplayer für alle Beteiligten synchronisiert sein.

Die Evakuierung soll eine koordinierte Koop-Situation schaffen. Sie ist kein Ersatz für vorbeugende Wartung, Sicherheitsabläufe oder eine funktionierende Rettungsorganisation.


Spieler und NPCs können Notrufe senden.

Ein Notruf enthält unter anderem:

- Schiffs-ID und Standort.
- Art und Dringlichkeit des Notfalls.
- Bekannten Crew- und Passagierstatus.
- Fracht- und Schadensstatus.

Ein Dispatch-Terminal zeigt aktive Einsätze und ihren Status:

- Eingegangen.
- Team zugewiesen.
- Unterwegs.
- Am Einsatzort.
- Gerettet / geborgen.
- Abgeschlossen.

Einsatzmöglichkeiten:

- Rettungsteams reagieren auf Notrufe.
- Medizinische Schiffe versorgen und transportieren Patienten.
- Mechaniker untersuchen beschädigte Raumschiffe.
- Frachtteams bergen Waren.
- Sicherheitskräfte sichern Einsatzorte.
- NPC-Teams können selbstständig Rettungsaktionen durchführen.
- Spieler können als Medic, Rescue Worker, Mechaniker, Security oder Frachtarbeiter teilnehmen.
- ATC koordiniert Notfalllandungen und geeignete Hangars.

Medizinische Abläufe werden ohne grafische Verletzungsdarstellung umgesetzt und konzentrieren sich auf Versorgung, Transport und Erholung.

---

# 12. Mechaniker, Wartung und Bergung

## 12.1 Schrottsammler und Schiffsw rack-Bergung

Nach Fraktionskämpfen, Schiffsabstürzen oder Meteoritenschauern können Wrackteile im Orbit treiben oder auf dem Mond zurückbleiben. Spieler und NPCs können solche Fundstellen mit geeigneten Bergungs- und Schrottsammlerschiffen untersuchen und verwerten.

- Der Schrottsammler ist ein eigener spielbarer Beruf für Spieler und NPCs.
- Bergungsschiffe können Wrackteile sichern und verwertbare Komponenten ausbauen.
- Mögliche Funde sind alte Reaktorkerne, Schildkomponenten, Metalllegierungen und andere Schiffsteile.
- Geborgene Materialien und Komponenten können an Werften, Händler oder Fraktionen verkauft oder für Reparaturen und andere Projekte verwendet werden.
- Art und Wert der Beute hängen vom Wrack, seinem Zustand und seiner Herkunft ab.
- Spezialisierte Bergungsschiffe verschiedener Hersteller und Fraktionen sind vorgesehen, beispielsweise Modelle von IRONCLAD Industries.
- Bergungsaufträge können nach Kriegen, Abstürzen und Weltraumereignissen entstehen.

Bergung soll mit dem bestehenden Fracht-, Wirtschafts-, Fraktions- und Wartungssystem verbunden sein. Seltene Komponenten sollen besondere Funde bleiben und nicht garantiert in jedem Wrack vorkommen.


Mechaniker-Berufe sind für Spieler und NPCs verfügbar.

- Triebwerke, Energie, Schilde, Lebenserhaltung und Docking-Systeme diagnostizieren.
- Beschädigte Komponenten mit Ersatzteilen reparieren.
- Schiffe in Hangars oder an geeigneten Orten im Feld reparieren.
- Notfallreparaturen während einer Reise durchführen.
- Komponenten aus Wracks bergen.
- Schiffe abschleppen oder Bergung organisieren.
- Reparaturverträge mit benötigten Teilen, Arbeitsschritten, Fristen und Belohnungen.

---

# 13. Mond-Erkundung und Rover

## 13.1 Astronomie- und Tiefenraum-Scanner

Forschungsschiffe erhalten Teleskop- und Scannerterminals, mit denen Spieler und NPC-Forschungsteams den Orbit und den Mond nach interessanten Entdeckungen absuchen können.

- Scans können vom Orbit oder von geeigneten Standorten auf dem Mond durchgeführt werden.
- Mögliche Entdeckungen sind bislang unbekannte Anomalien, verlassene oder treibende Geisterschiffe und seltene Asteroidenfelder.
- Entdeckungen werden mit Koordinaten, Scan-Daten und einer Einschätzung der Fundart dokumentiert.
- Spieler können verwertbare Entdeckungsdaten an Bergungsunternehmen, Bergbaufirmen oder Forschungseinrichtungen verkaufen.
- Bergungs- und Bergbauunternehmen können daraus neue Aufträge und Fundstellen ableiten.
- Forschungsschiffe von Herstellern wie ORBITAL Frontier können für solche Missionen spezialisiert sein.
- Seltene Funde sollen nicht bei jedem Scan garantiert sein; Scannerqualität, Gebiet und Auftrag beeinflussen die Ergebnisse.

Das System verbindet Erkundung, Forschung, Bergung und Wirtschaft und soll auch für NPC-Forschungsschiffe funktionieren.


- Rover für Spieler und NPC-Expeditionen.
- Krater untersuchen und Gelände kartieren.
- Gesteinsproben sammeln.
- Eisvorkommen finden.
- Forschungs- und Navigationsbeacons aufstellen.
- Verlassene Ausrüstung untersuchen.
- Abgelegene Außenposten mit Lager, Aufladung und Notunterkunft.
- Rover-Reparaturen und Bergungseinsätze.
- Erkundungsverträge mit Credits und Explorer-XP.

Rover sind Bodenfahrzeuge und getrennt von Raumschiffen. Entfernte NPC-Roverfahrten werden vereinfacht simuliert.

---

## Schal Industries – Online-Bestellungen und persönliche Lieferungen

Über den **In-Home-Laptop** können Spieler Produkte bei Schal Industries bestellen, Lieferungen verfolgen und frühere Bestellungen einsehen. Bestellte Waren werden von Cargo Ships transportiert und durch Liefermitarbeiter zugestellt.

### Home Laptop, WLAN-Router und mobiles Internet

Das Betriebssystem des Home Laptops heißt **SchalOS**. Es bildet die Desktop-Oberfläche und soll später eigene Apps, Einstellungen und Online-Funktionen bereitstellen.

**Interaktive Laptop-Kameraansicht beim Öffnen von SchalOS:** Wenn der Spieler den eingeschalteten Laptop benutzt, fährt die Kamera weich näher an das Gerät heran. Der Laptop bleibt dabei sichtbar im Bild, während sein Bildschirm deutlich größer und gut lesbar dargestellt wird. Die Ansicht soll wie ein Blick auf den echten Laptop-Bildschirm wirken und nicht wie ein gewöhnliches Vollbild-Menü. Beim Schließen von SchalOS fährt die Kamera sanft zurück zur normalen Spielerperspektive. Die Kamerabewegung ist clientseitig und soll auch auf schwächerer Hardware leichtgewichtig bleiben. Diese Funktion ist geplant und noch nicht implementiert.

Der **Home Laptop** ist ein platzierbarer Laptop-Block und kein bloßes Item, das beim Benutzen direkt ein Menü öffnet. Spieler können ihn auf geeigneten Oberflächen, beispielsweise einem Schreibtisch, platzieren und als dauerhaftes Möbel- beziehungsweise Technikobjekt in ihrer Wohnung oder ihrem Hangar verwenden. Er muss mit Spiel-Credits gekauft werden und ist nicht kostenlos zum Spielstart verfügbar.

**Wie Spieler ihren ersten Home Laptop bekommen**

- In der Hauptstadt **ZENITHPOLIS** auf der Overworld gibt es öffentliche Schal-Industries-Bestellgeräte. Spieler können dort den Shop öffnen und Produkte bestellen, auch wenn sie noch keinen eigenen Laptop besitzen.
- Diese Bestellgeräte stehen an den **Schal-Industries-Landepads**. Die Landepads dienen als ausgewiesene Anlaufstellen für Schal-Industries-Cargo-Ships und deren Lieferbetrieb.
- **Kartenanmeldung:** Bevor der Shop geöffnet wird, steckt der Spieler seine Ingame-Bankkarte in das Bestellgerät und gibt seinen persönlichen PIN ein. Erst nach erfolgreicher Prüfung wird der Zugang zum Bestellmenü freigeschaltet.
- Das Bestellgerät zeigt anschließend den Shop und das verfügbare Credit-Guthaben des Spielers an. Die Anmeldung verwendet ausschließlich die im Spiel verwaltete Bankkarte und PIN-Daten, keine echten Zahlungsdaten.
- Die Bestellgeräte bieten Zugriff auf den Shop, ohne dass der Spieler vorher einen Laptop besitzen oder eine eigene Internetverbindung einrichten muss.
- **Prüfung verdächtiger Käufe:** Schal Industries kontaktiert die Bank nur dann, wenn eine Bestellung als verdächtig eingestuft wird. Normale, unauffällige Käufe lösen keine zusätzliche Bankkontakt-Prüfung durch Schal Industries aus. Die Bank kann den Vorgang anschließend überprüfen und nach ihren Spielregeln bestätigen oder ablehnen.
- **Bestellungen abbrechen und Zahlungsproblem melden:** Spieler können eine aufgegebene Bestellung abbrechen. Außerdem können sie Schal Industries mitteilen, dass sie ihre Bankkarte oder aktuell keinen Zugriff auf ihr Bankkonto haben. Diese Meldung wird als wichtiger Hinweis zur Bestellung beziehungsweise zum Kundenkonto hinterlegt, damit Schal Industries den Fall entsprechend bearbeiten kann.
- **Identitätsprüfung bei Zahlungsproblemen:** Wenn ein Spieler meldet, dass er seine Bankkarte verloren hat oder keinen Zugriff auf sein Bankkonto besitzt, prüft Schal Industries zunächst, ob tatsächlich der Kontoinhaber die Meldung abgibt. Die Identität wird über ein geeignetes Prüfverfahren in Zusammenarbeit mit der Bank bestätigt, bevor kontobezogene Änderungen oder weitere geschützte Schritte freigegeben werden. Diese Identitätsprüfung ist vom gesonderten Verfahren bei verdächtigen Käufen getrennt.
- Der Home Laptop wird dort gegen Credits gekauft und anschließend von Schal Industries geliefert. Die passende Lieferart richtet sich nach Größe und Lieferort; große Technikgeräte können zum Hangar geliefert werden.
- Sobald der Spieler einen Home Laptop besitzt und ihn mit dem Internet verbunden hat, kann er denselben Schal-Industries-Shop bequem direkt über den Laptop öffnen und weitere Laptops sowie andere Produkte bestellen.
- Damit gibt es zwei gleichwertige Zugangswege zum Shop: öffentliche Schal-Industries-Terminals für den Einstieg und den eigenen Home Laptop für spätere Online-Bestellungen.

**Modell und Gestaltung**

- Der Home Laptop erhält ein eigenes, speziell für SCHAL SPACE PROGRAM erstelltes 3D-Modell und wird nicht nur als umgefärbter Standardblock umgesetzt.
- Spieler können die Farbe beziehungsweise das Farbschema des Laptops anpassen.

- **Zwei sichtbare Zustände:** Der Laptop kann zugeklappt oder aufgeklappt sein. Beim Platzieren ist er standardmäßig zugeklappt.
- **Rechtsklick auf den zugeklappten Laptop:** Klappt den Laptop auf.
- **Rechtsklick auf den aufgeklappten Laptop:** Öffnet die Laptop-Oberfläche beziehungsweise den Desktop.
- **Sneaken + Rechtsklick auf den aufgeklappten Laptop:** Schließt den Laptop und lässt ihn als geschlossenen Block stehen.
- **Erneut Sneaken + Rechtsklick auf den geschlossenen Laptop:** Hebt ihn auf und gibt das Home-Laptop-Item zurück. Schließen und Aufheben sind bewusst zwei getrennte Aktionen.
- Das Modell zeigt im geöffneten Zustand Bildschirm und Tastatur; im geschlossenen Zustand ist der Deckel heruntergeklappt.

**WLAN-Router**

- Für den Internetzugang kann ein eigener WLAN-Router als platzierbares Item beziehungsweise Block aufgestellt werden.
- Ein Home Laptop in Reichweite eines eingeschalteten und funktionsfähigen Routers kann dessen WLAN-Verbindung nutzen.
- Router können sich später in Reichweite, Qualität und unterstützter Anzahl gleichzeitiger Verbindungen unterscheiden.
- Ohne WLAN-Verbindung und ohne aktive mobile Verbindung bleiben Internetdienste offline.

**SIM-Karte und mobiles Internet**

- Der Home Laptop kann alternativ eine SIM-Karte aufnehmen.
- Mit einer aktiven SIM-Karte und einem gültigen Datentarif kann der Laptop auch ohne WLAN-Router auf Internetdienste zugreifen.
- WLAN und mobile Daten sind voneinander unabhängige Verbindungswege. Ist das WLAN nicht verfügbar, kann eine aktive SIM-Karte weiterhin Internet bereitstellen.
- Der Spieler soll erkennen können, ob der Laptop über WLAN, mobile Daten oder gar nicht verbunden ist.

**Online- und Offline-Funktionen**

- Mit Internetverbindung können Spieler den Schal-Industries-Online-Shop öffnen, Produkte bestellen, Downloads durchführen und einen Internetbrowser beziehungsweise weitere Online-Dienste nutzen.
- Ohne Internetverbindung sind diese Online-Funktionen nicht verfügbar. Die lokale Laptop-Oberfläche und ausdrücklich dafür vorgesehene Offline-Funktionen bleiben weiterhin nutzbar.
- Bestellungen, Lieferstatus und weitere Online-Daten werden über die Internetverbindung synchronisiert.

Das Home-Laptop-, WLAN- und SIM-System ist **geplant und noch nicht implementiert**.


**Offizielles Schal-Industries-Logo**

**Unternehmensslogan:** *„Your order. Our mission. Always delivered.“*

Der Slogan steht für den Anspruch von Schal Industries, jede Bestellung als eigenen Auftrag zu behandeln und Waren zuverlässig bis zum vorgesehenen Lieferort zu bringen.

Das Unternehmenslogo zeigt einen **Diamanten mit einer Box als Symbol, um den ein Schal gewickelt ist**. Der Schal umrahmt den Diamanten als unverwechselbares Markenzeichen und stellt zugleich den Bezug zum Namen Schal Industries her. Die Box steht für Bestellungen, Waren und Lieferungen. Das Logo erscheint unter anderem auf dem In-Home-Laptop, Bestellbestätigungen, Verpackungen, Liefer-Cargo-Ships und den Uniformen der Mitarbeiter.

### Lieferarten

- **Hauslieferung:** Das Cargo Ship landet an einem geeigneten Ort in der Nähe des Hauses. Ein Liefermitarbeiter nimmt das Paket und bringt es bis zur Haustür.
- **Hangar-Lieferung:** Große oder sperrige Waren – insbesondere Möbel – werden grundsätzlich zum Hangar des Spielers geliefert. Die Möbel werden nicht einfach vor der Tür abgestellt.

### Persönliche Hauslieferung

1. Das Cargo Ship landet an einem geeigneten Lieferpunkt.
2. Ein Mitarbeiter holt das Paket aus dem Schiff und geht zur Haustür.
3. Der Mitarbeiter klingelt und wartet, ob der Spieler die Tür öffnet.
4. Ist der Spieler da, wird das Paket persönlich übergeben.
5. Ist niemand erreichbar, legt der Mitarbeiter das Paket an einem geeigneten, sicheren Ablageplatz ab und meldet die Zustellung.
6. Der In-Home-Laptop erhält eine Benachrichtigung mit Bestellnummer und Lieferstatus.

- **Verabschieden:** Nach der Übergabe kann der Spieler die Liefermitarbeiter freundlich verabschieden, zum Beispiel mit einer kurzen Gruß- oder Winke-Interaktion.
- **Trinkgeld geben:** Der Spieler kann den Mitarbeitern freiwillig Trinkgeld in Spiel-Credits geben. Die Höhe bestimmt der Spieler selbst; Trinkgeld ist optional und hat keinen Einfluss darauf, ob die Lieferung erfolgreich abgeschlossen wird.
- Die Mitarbeiter reagieren passend auf die Verabschiedung oder das Trinkgeld und bedanken sich, bevor sie zu ihrem Cargo Ship zurückkehren.

### Möbeltransport zum Hangar – gemeinsames Trage-Minispiel

Bei einer Möbelbestellung wird die Lieferung zum Hangar gebracht. Ist der Spieler dort anwesend, tragen die Liefermitarbeiter das Möbelstück gemeinsam mit ihm zum gewünschten Ablage- beziehungsweise Aufstellort.

- Die Mitarbeiter sprechen den Spieler an und fragen, ob er beim Tragen helfen möchte.
- Beim gemeinsamen Transport startet ein kleines kooperatives Minispiel.
- Spieler und Mitarbeiter müssen das Möbelstück gemeinsam und abgestimmt bewegen, beispielsweise durch passende Eingaben und das Beachten von Hindernissen auf dem Weg.
- Gute Zusammenarbeit sorgt für einen ruhigeren, schnelleren Transport. Unkoordiniertes Tragen kann den Transport verlangsamen oder einen kurzen Stopp zum Neu-Ausrichten auslösen.
- Das Minispiel soll fair und entspannt bleiben: Es gibt keinen Zeitdruck, der die Lieferung dauerhaft scheitern lässt.
- Am Ziel wird das Möbelstück abgestellt; je nach Produkt kann anschließend die gewünschte Position ausgewählt oder das Möbel gemeinsam ausgerichtet werden.
- Ist der Spieler bei der Hangar-Lieferung nicht anwesend, stellen die Mitarbeiter die Möbel ordentlich in einem festgelegten Lieferbereich des Hangars ab und senden eine Benachrichtigung.

### Ruf bei Schal Industries – die gute Seite des Unternehmens

Spieler können sich bei Schal Industries einen persönlichen Ruf aufbauen. Dieser Ruf hängt davon ab, wie sie mit dem Unternehmen und seinen Mitarbeitern umgehen und welche positiven Erfahrungen sie im Laufe der Zeit sammeln.

- Freundlicher und respektvoller Umgang mit Liefermitarbeitern, höfliche Verabschiedungen und faire Trinkgelder können den persönlichen Ruf bei Schal Industries verbessern.
- Auch zuverlässige Zusammenarbeit bei Möbeltransporten und ein fairer Umgang mit dem Lieferteam zählen zu den positiven Interaktionen.
- Mit steigendem Ruf können sich zusätzliche kleine Vorteile freischalten, zum Beispiel gelegentliche Geschenke, kleine Bestellrabatte oder besondere Kundenangebote.
- Höhere Rufstufen können seltene Überraschungen oder persönliche Dankeschöns von Schal Industries ermöglichen.
- Belohnungen bleiben ausgewogen: Der Ruf bietet nette Extras, soll aber keine Pflicht sein und keinen großen spielerischen Vorteil gegenüber anderen Spielern erzeugen.
- Unfreundliches Verhalten kann den Ruf beeinflussen; einzelne Situationen sollen aber nicht übermäßig bestraft werden.
- Der Ruf wird separat gespeichert und ist an die Beziehung des Spielers zu Schal Industries gebunden. Er ist nicht automatisch mit dem Ruf bei Fraktionen oder anderen Unternehmen identisch.

Das Schal-Industries-Rufsystem ist **geplant und noch nicht implementiert**.

### Lieferstatus und NPC-Abläufe

- Der In-Home-Laptop zeigt Bestellstatus, voraussichtliche Ankunft und abgeschlossene Lieferungen an.
- Liefermitarbeiter holen Waren aus dem Cargo Ship, führen die Zustellung aus und melden den Abschluss ihrer Tour.
- Nach der Lieferung kehren sie zum Schiff zurück; das Cargo Ship kann anschließend wieder abfliegen.
- Große oder sperrige Produkte werden automatisch als Hangar-Lieferung eingeplant.
- **Dynamische Cargo-Ship-Größe:** Die Größe des Liefer-Cargo-Ships richtet sich nach dem Umfang der Bestellung. Kleine Bestellungen werden mit kleinen Lieferfahrzeugen transportiert; größere Warenmengen benötigen entsprechend größere Cargo Ships.
- Die Auswahl berücksichtigt unter anderem Anzahl, Gesamtvolumen und Gewicht der bestellten Produkte sowie besondere Anforderungen wie Möbel oder sperrige Waren.
- Bei besonders großen Bestellungen kann ein großes Frachtschiff mit mehr Laderaum und einer entsprechend größeren Crew eingesetzt werden. Das Schiff landet weiterhin nur mit sichtbarer Landeanimation, wenn es im Sichtfeld des Spielers ist; außerhalb davon wird der Transport ressourcenschonend simuliert.
- Die Schiffsgröße soll zur tatsächlichen Ladung passen und nicht allein durch die Anzahl einzelner Bestellpositionen bestimmt werden.
- **Sichtbare Lande- und Abhebeanimationen:** Cargo Ships führen bei Schal-Industries-Lieferungen vollständige, sichtbare Lande- und Startanimationen aus. Das Schiff nähert sich, sinkt kontrolliert ab und setzt auf; nach Abschluss der Lieferung hebt es wieder ab und fliegt davon.
- Diese aufwendigeren Animationen werden nur abgespielt, wenn sich das Cargo Ship im Sichtfeld beziehungsweise in der relevanten Nähe des Spielers befindet. Außerhalb davon wird der Flug ressourcenschonend im Hintergrund als einfacher Liefer- und Positionsstatus simuliert.
- Die Sichtbarkeitsprüfung soll unnötige Animationen und Entity-Aktivität vermeiden, ohne den tatsächlichen Lieferfortschritt zu unterbrechen.
- Lieferungen und NPC-Abläufe in nicht geladenen Bereichen werden ressourcenschonend im Hintergrund simuliert.

Das Schal-Industries-Bestell- und Liefersystem einschließlich des Möbeltransport-Minispiels ist **geplant und noch nicht implementiert**.


### NPC-Bestellungen und ATC-Koordination

- NPCs können Schal Industries genauso wie Spieler nutzen: Sie bestellen Möbel, Einrichtungsgegenstände und weitere Waren für ihre Wohnungen, Hangars oder Arbeitsbereiche.
- NPCs verfolgen ihre Bestellungen, nehmen Lieferungen entgegen und können beim gemeinsamen Möbeltransport-Minispiel mithelfen.
- NPCs können selbst miteinander interagieren: Mitarbeiter liefern Waren an NPC-Haushalte oder Einrichtungen, und Bewohner richten ihre Räume nach und nach ein.
- **ATC erhält automatisch eine Liefermeldung**, sobald eine Schal-Industries-Bestellung für den jeweiligen Raumhafen eingeht.
- Die bestellende Person – Spieler oder NPC – gibt bei der Bestellung selbst ihre Lieferdaten an: **Name, Hangar und Raumnummer**. NPCs können ihre eigenen Angaben also eigenständig auswählen und übermitteln.
- ATC sieht diese bereits angegebenen Informationen in der Liefermeldung. Der ATC-Spieler muss den angegebenen Hangar und die Raumnummer prüfen beziehungsweise für die Ankunft zuweisen und die Lieferdaten anschließend an **Schal Industries** weiterleiten.
- Dadurch weiß das Cargo Ship, für welche Person und welchen Hangar beziehungsweise Raum die Bestellung bestimmt ist. ATC koordiniert weiterhin den passenden Landeplatz und den anfliegenden Cargo-Ship-Verkehr.
- Schal-Industries-Lieferungen werden im normalen ATC-Ablauf bevorzugt berücksichtigt, damit bestellte Waren zuverlässig an ihrem vorgesehenen Ort ankommen. Sicherheitsabstände und akuter Flugverkehr bleiben dabei wichtig.
- **Der Name des Bestellers wird automatisch in jeder Liefermeldung angezeigt.** So weiß ATC immer, zu wem die Bestellung gehört; weder NPCs noch Spieler müssen ihren Namen dafür extra angeben.
- NPC-Besteller können bei ihrer Bestellung selbst den gewünschten Hangar und die zugehörige Raumnummer angeben.
- Sind Hangar und Raumnummer vollständig angegeben und bereits korrekt an Schal Industries übermittelt, muss die ATC-Schicht diese Angaben nicht erneut eintragen.
- **Fehlen Hangar- oder Raumnummer oder hat der NPC die Zuordnung nicht selbst abgeschlossen, übernimmt die Person, die gerade den ATC-Beruf ausübt.** Das gilt gleichermaßen, wenn ATC von einem NPC oder einem Spieler besetzt wird: Die zuständige ATC-Person sieht den automatisch angezeigten Namen des Bestellers, wählt dessen Hangar und trägt die passende Raumnummer ein. Anschließend sendet sie die Lieferzuordnung an Schal Industries.
- Die Pflicht zur Bearbeitung und die Leistungsbewertung gelten für den jeweiligen ATC-Dienst unabhängig davon, ob ein NPC oder ein Spieler die Rolle übernimmt. Werden offene, bearbeitbare Meldungen ohne gültigen Grund ignoriert, erhält die zuständige ATC-Person beziehungsweise der ATC-Dienst **Minuspunkte für die ATC-Leistung**. Sicherheitsgründe und Notfälle haben weiterhin Vorrang.
- Eine korrekt abgeschlossene Koordination zählt positiv zur ATC-Leistungsbewertung. Bereits vollständig übermittelte Hangar- und Raumnummern werden nicht doppelt bearbeitet.
- Das gilt für Bestellungen von NPCs und Spielern sowie für die dazugehörigen Schal-Industries-Cargo-Ships.

---

# 14. Benutzeroberfläche und Terminals
### Digitale Bordkarten, Reise-Pass und Besucherstempel

Spieler erhalten ein digitales Reise-Logbuch, das besuchte Raumhäfen, Städte und Außenposten dokumentiert.

- Beim Einchecken, bei der Zollkontrolle oder bei der Ankunft kann ein digitaler Bordkarten- beziehungsweise Reiseeintrag erstellt werden.
- Besuchte Ziele wie ZENITHPOLIS, ASTRAL SPACE HUB und NEW LUNO CITY erhalten eigene Einträge oder Stempel.
- Spätere Ziele, darunter Mars und abgelegene Außenposten, können ebenfalls gesammelt werden.
- Einträge können Reisezeit, Ziel, Route und besuchte Einrichtung festhalten.
- Spieler können ihre gesammelten Reiseeinträge mit Freunden vergleichen und sehen, wer bereits mehr oder abgelegenere Orte besucht hat.
- Das Logbuch wird pro Spieler gespeichert und im Multiplayer korrekt synchronisiert.

Das Reise-Pass-System ist geplant und noch nicht implementiert.


Das Mod soll verschiedene Menüs, Anzeigen und interaktive Terminals besitzen:

- Hologramm-Menüs und zentrale Missionsübersicht.
- Job- und Auftragsterminals.
- Fracht- und Handelsterminals.
- Raumhafen-Kontrollsystem und ATC-Konsole.
- Schiffsstatusanzeigen und Bordcomputer.
- Notruf-Funk und Dispatch-Terminal.
- NPC-Dialoge und Interaktionsmenüs.
- Frachtinventar und Frachtmanifest.
- Ruf- und Fraktionsanzeigen.
- Besucher- und Bekanntheitsanzeigen mit Besuchsanfragen und Fan-Interaktionen.
- Crew Management Terminal.
- Flotten- und Schiffsverwaltung.
- Miet-Terminal für Schiffsangebote, Mietverträge, Verlängerungen und Rückgaben.
- Passagierterminals und Abfahrtstafeln.
- Forschungs- und Missionsanzeigen.
- Einstellungen und Performance-Optionen.

---

# 15. Ruf, Fraktionen und galaktische Nachrichten

- Ruf wird bei verschiedenen Organisationen und Diensten getrennt geführt.
- Erfolgreiche Lieferungen verbessern den Handelsruf.
- Rettungseinsätze verbessern den Ruf bei Rettungsdiensten.
- Mechanikeraufträge verbessern den Ruf bei Werkstätten und Werften.
- Sicherheitsaufträge verbessern den Ruf bei Sicherheitsorganisationen.
- Ruf kann neue Aufträge, Einrichtungen, Rabatte und Zugangsrechte freischalten.
- Ein Nachrichten-Terminal berichtet über tatsächlich gespeicherte Ereignisse: Konvois, Rettungen, vermisste oder geborgene Schiffe, neue Hangars, Sky Armada, Meteoritenschauer und Stationsausfälle.

---


## 15.1 Besucher, Fans und Bewunderer

Der Ruf des Spielers soll nicht nur Aufträge und Zugangsrechte beeinflussen, sondern auch bestimmen, wie andere Bewohner auf ihn reagieren.

- Je nach Ruf, bekannten Erfolgen und abgeschlossenen Missionen besuchen NPCs den Spieler an passenden Orten, zum Beispiel an seinem Raumhafen, in einer Unterkunft oder an einem öffentlichen Treffpunkt.
- Bei niedrigem oder neutralem Ruf gibt es normale Besucher, neugierige Bewohner und gelegentliche Interessenten.
- Mit wachsendem Ruf können Fans und Bewunderer auftauchen, die den Spieler erkennen, begrüßen, nach Geschichten fragen oder sich für seine Arbeit interessieren.
- Besonders bekannte Spieler können seltenere Besuchergruppen, Gratulationen oder Einladungen zu öffentlichen Veranstaltungen erhalten.
- Besucher können um ein Gespräch bitten, Fragen stellen, kleine Geschenke oder Nachrichten überbringen oder um Hilfe bei einem passenden Auftrag bitten.
- Fans können um ein Autogramm, ein gemeinsames Bild im Spiel oder eine kurze Unterhaltung bitten. Diese Interaktionen bleiben freiwillig und können abgelehnt werden.
- NPCs reagieren auf konkrete Taten: erfolgreiche Rettungen, wichtige Lieferungen, Erkundungen, Unterstützung von Raumhäfen und andere im Spiel dokumentierte Leistungen.
- Unterschiedliche Organisationen und Bevölkerungsgruppen können den Spieler unterschiedlich bewerten. Ein guter Ruf bei einer Fraktion bedeutet nicht automatisch, dass jeder NPC ihn bewundert.
- Besucher respektieren sichere Bereiche, Arbeitszeiten und Privatsphäre. Sie sollen den Spieler nicht dauerhaft verfolgen, blockieren oder beim Spielen stören.
- Ein Besuchs- und Bekanntheitssystem verwaltet Besuchsanfragen, NPC-Identitäten, Gründe des Besuchs und den Ruf, auf dem die Reaktion basiert.
- Besucherzahlen werden begrenzt und entfernte Besucher vereinfacht simuliert, damit das System performant bleibt.

Das System ist an Ruf, Fraktionen, galaktische Nachrichten und die Karriere gekoppelt. Es soll sich so anfühlen, als würden die Taten des Spielers in der Welt bekannt werden – ohne dass jeder NPC automatisch ein Fan wird.

# 16. Multiplayer und gemeinsame Welt

Multiplayer ist von Anfang an ein wichtiges Architekturziel.

- Spielerdaten, Credits, Aufträge, Schiffe und Crew werden serverseitig verwaltet.
- Mehrere Spieler können auf demselben Schiff unterschiedliche Rollen übernehmen.
- Alle Spieler an Bord sehen denselben Zustand von Türen, Fracht, Crew und Schiffssystemen.
- Spieler können gemeinsam Missionen und Rettungseinsätze durchführen.
- Schiffe, Tickets, Hangars, Aufträge und Ereignisse besitzen eindeutige IDs.
- Serverseitige Prüfungen verhindern doppelte Zuweisungen, Sitzplätze oder Aufträge.
- Clients erhalten nur die für sie relevanten Aktualisierungen.

---

# 17. Leistung und Optimierung

Die Mod soll auch auf schwächerer Hardware möglichst gut funktionieren.

Geplante Maßnahmen:

- NPCs in der Nähe werden vollständig simuliert.
- Entfernte NPCs werden vereinfacht berechnet.
- Andere Dimensionen und entfernte Orte werden im Hintergrund abstrakt simuliert.
- Begrenzung gleichzeitig aktiver Raumschiffe.
- Begrenzung der NPC-Anzahl und aktiven Crew-KI.
- Begrenzung von Partikeln, Projektilen und beweglichen Wrackteilen.
- Vereinfachte Flugrouten und Zeitintervalle für Statusupdates.
- Begrenzung gleichzeitig vorhandener Absturzwracks.
- Keine dauerhafte Pfadfindung für weit entfernte NPCs.
- Nur besetzte oder nahe Schiff-Innenräume werden vollständig simuliert.
- Begrenzte aktive Rettungsteams und Ereignisse.
- Einstellbare Leistungsstufen und Simulationsbudgets.
- Server-authoritative Zustände und clientseitige Darstellung von Animationen.
- Messung von Server-Tickzeit und Client-Framerate.

### Geplante Grafikmodi

Zusätzlich zu den Simulationsbudgets soll es später auswählbare Grafikmodi geben. Beide Modi verwenden dieselbe Spielwelt und dieselben Gameplay-Systeme; sie unterscheiden sich nur in der clientseitigen Darstellung.

**Performance-Modus:**
- Für schwächere Geräte ausgelegt.
- Die Erde am Mondhimmel wird als leichtgewichtige 2D-Darstellung gerendert.
- Partikel- und Grafikeffekte werden sparsam eingesetzt.
- Visuelle Details und Effekte werden so begrenzt, dass die Framerate möglichst stabil bleibt.

**Advanced-Modus:**
- Für leistungsfähigere Geräte.
- Die Erde am Mondhimmel wird als detaillierter 3D-Planet dargestellt.
- Höher aufgelöste Texturen und zusätzliche visuelle Details.
- Aufwendigere Partikel und Grafikeffekte, soweit die Hardware sie bewältigt.

Die Auswahl soll manuell möglich sein; eine optionale automatische Empfehlung anhand der verfügbaren Hardware kann später ergänzt werden. Der Advanced-Modus ist eine spätere Grafik-Erweiterung und keine Voraussetzung für V1. Die Grafikmodi sind geplant und noch nicht implementiert.

---

# 18. Technischer Aufbau der eigenen Mod

Die eigene Fabric-Mod soll in getrennte, erweiterbare Module gegliedert werden.

| Modul | Aufgabe |
|---|---|
| Grundsystem | Zentrale Daten, Registrierung und gemeinsame Systeme |
| Welt | Raumhäfen, Raumstation, Mond und Außenposten |
| Terrain- und Mondgenerierung | Eigene Monddimension, Terrain, Krater, Biome und Höhlen | 
| Strukturgenerierung | Minen, Fraktionsbasen, Forschungsanlagen, Siedlungen und Raumhäfen | 
| Mondbergbau | Lunarium, Astralith, Solarium, Voidsteel, Weltraum-Schmiedeamboss und Handel |
| Raumschiffe | Schiffsklassen, Routen, Flugstatus und Animationen |
| Schiff-Innenräume | Begehbare Räume, Boarding und Bordinteraktionen |
| NPCs | Bürger, Berufe, Beziehungen und Tagesabläufe |
| Axo | KI-Begleiter, Befehle, Inventar und Karriere |
| Crew | Rollen, Schichtpläne, Einstellung und Verwaltung |
| Fracht | Container, Lager, Lieferungen und Logistik |
| Schal Industries | Online-Bestellungen, Cargo-Ship-Lieferungen, Hauszustellung und gemeinsamer Möbeltransport |
| Wirtschaft | Händler, Preise, Nachfrage und Handelsrouten |
| Karriere | Berufe, Erfahrung, Credits, Verträge und Ruf |
| Bekanntheit | Besucher, Fans, Bewunderer und rufbasierte NPC-Reaktionen |
| Passagiere | Fahrpläne, Tickets, Sitzplätze und Boarding |
| ATC | Hangaranfragen, Verkehrssteuerung und Freigaben |
| Flotten | Schiffseigentum, Hangars, Aufzüge und Verwaltung |
| Vermietung | Mietangebote, Verträge, Kautionen, Verlängerung und Rückgabe von Schiffen |
| Ereignisse | Zufällige Ereignisse und The Sky Armada |
| Rettung | Notrufe, Dispatch, Rettungs- und Bergungseinsätze |
| Medizin | Patientenversorgung und medizinische Transporte |
| Benutzeroberfläche | Menüs, Terminals, Anzeigen und Dialoge |
| Multiplayer | Gemeinsamer Serverzustand und Synchronisierung |
| Optimierung | Simulationsbudgets, LOD und Leistungseinstellungen |

---

# 19. Aktueller Implementierungsstand

Dieser Abschnitt trennt vorhandenen Code von geplanten Features.

## Bereits im Repository vorhanden

- Fabric-Grundgerüst für Minecraft Java 1.21.1.
- Getrennte Common- und Client-Quellbereiche.
- Java-21- und Gradle-Build-Konfiguration.
- GitHub-Actions-Buildworkflow.
- Persistente Spielerdaten mit Credits und Berufsdaten.
- Job Terminal GUI als erster Test-Arbeitsplatz.
- Einfacher wiederholbarer Fracht-Testauftrag.
- `/credits` zum Anzeigen des Guthabens.
- Operator-Befehl `/credits add <amount>`.
- Persistente NPC-Bürgerdaten als Datensätze.
- Individuell gespeicherte NPC-Persönlichkeitsdaten und erste berufabhängige Aktivitäts-/Tagesplanung.
- Budgetbegrenzte Hintergrundsimulation, die höchstens acht Bürgerdatensätze pro Simulationsdurchlauf verarbeitet.
- NPC-Testbefehle zum Erstellen und Auflisten von Bürgerdatensätzen.
- Erster sichtbarer NPC-Prototyp auf Basis einer Minecraft-Villager-Entity mit eigenem Namen und Kennzeichnung.
- Spawn-Befehl `/spp npc spawn "<name>" <profession>` für sichtbare Test-NPCs.

## Aktuelle Testphase: Home Laptop, SchalOS und Netzwerk

Die ersten Bestandteile des Home-Laptop- und SchalOS-Systems sind im Repository vorhanden. **Diese Systeme befinden sich jetzt in der ersten Test- und Fehlerprüfungsphase.** Dabei sollen Fehler im Code, beim Öffnen und Schließen, in den Menüs, bei der Darstellung und bei der späteren Verbindung der Netzwerk-Komponenten gesucht und behoben werden.

### Bereits im Code vorhanden – noch nicht vollständig im Spiel bestätigt

- **Home Laptop:** registrierter, platzierbarer Laptop-Block mit Zuständen für geöffnet und geschlossen sowie eigenen Blockmodellen.
- **SchalOS-Oberfläche:** erster Startbildschirm mit SchalOS-Schriftzug, hellblauem Hintergrund und Ladeanzeige.
- **Konto-Oberflächen-Prototyp:** Registrierungs- und Anmeldeansichten mit Eingabefeldern. Die Registrierung ist derzeit noch keine dauerhaft gespeicherte, gerätegebundene Kontofunktion.
- **SchalOS-Desktop:** erste Desktop-Oberfläche mit App-Kacheln und anklickbaren Einträgen für Schal Music und Schal Settings.
- **Schal Music:** erste App-Oberfläche mit Musikbibliothek, drei vorläufigen Titeln, Titelauswahl, Play/Pause-Schaltfläche und Premium-Platzhalter. Echte Audiowiedergabe und ein funktionierendes Premium-Abonnement sind noch nicht angeschlossen.
- **Schal Settings:** Einstellungsübersicht mit den Kategorien WLAN & Netzwerk, Darstellung, Sprache und Konto. Die Kategorien zeigen derzeit teilweise nur Platzhalterhinweise.
- **WLAN-Netzwerkseite:** erste Oberfläche mit Schaltern für WLAN und mobile Daten. Router-Erkennung, echte Signalstärke und automatische Verbindung sind noch nicht umgesetzt.
- **WLAN-Router:** registrierter Router-Block mit eigenem 3D-Modell und einer blau-weißen Schal-Industries-Farbgestaltung samt Statusleuchten.
- **SchalSIM:** registriertes SIM-Karten-Item mit eigener Pixeltextur. Einsetzen in den Laptop, Datentarif und tatsächliche mobile Datenverbindung fehlen noch.
- **Schal-Music-Spielregel:** `/gamerule schalMusicAds` steuert den vorgesehenen Werbe-Schalter. Die eigentliche Werbeauslieferung und die Premium-Erkennung sind noch nicht verbunden.

### Was in dieser Testphase geprüft wird

- Ob die Mod mit den neuen Laptop-, SchalOS-, Router- und SIM-Komponenten fehlerfrei baut und startet.
- Ob der Laptop korrekt platziert, geöffnet, geschlossen und wieder aufgenommen werden kann.
- Ob Startbildschirm, Registrierung, Anmeldung, Desktop und App-Fenster ohne Darstellungs- oder Interaktionsfehler funktionieren.
- Ob Router und SchalSIM korrekt im Spiel registriert und dargestellt werden.
- Ob die Netzwerkoberfläche verlässlich zwischen Platzhalterzuständen unterscheidet und keine echte Verbindung vortäuscht.
- Ob gefundene Fehler gezielt korrigiert und anschließend erneut geprüft werden.

**Wichtig zum Status:** Die vorhandenen Oberflächen und Modelle sind teilweise Prototypen. Ein vorhandener Code oder ein erfolgreicher Build beweist noch nicht, dass die Funktion im Spiel korrekt arbeitet. Ingame-Bestätigung wird erst nach einem tatsächlichen Test eingetragen.

## Noch geplant / nicht implementiert

Die vollständigen sichtbaren NPCs, Axo, autonome NPC-Berufe, Raumhäfen, Raumstation, Mondwelt, Raumschiffe, NPC-Piloten, begehbare Schiffe, Crew-Terminals, Schiffssysteme, Hangaraufzüge, Schiffsvermietung, Besucher und Bewunderer, ATC, Refueling, Handel, Tickets, Rettung, Medizin, Abstürze, Ereignisse und die übrigen oben beschriebenen Systeme müssen noch entwickelt werden.

Ein Eintrag in dieser README oder in einem Planungsdokument bedeutet nicht, dass die Funktion bereits im Spiel verfügbar ist.

---


## 19.1 Bugfixes, Stabilität und offene Fehler

Neben neuen Funktionen werden bestehende Systeme laufend auf Fehler geprüft. Bugfixes werden getrennt von geplanten Features dokumentiert, damit nachvollziehbar bleibt, was bereits im Code korrigiert wurde und was noch auf einen Test wartet.

### Dokumentierte Korrekturen

- **Mond-Rendering:** Wolken- und Wetterdarstellung werden clientseitig in der Mond-Dimension unterdrückt. Der GitHub-Actions-Build für diese Änderung war erfolgreich. Ein erfolgreicher Build bestätigt jedoch noch nicht jeden Ingame-Fall.
- **Erde-Textur am Mondhimmel:** Die Erzeugung der Earth-Textur wurde verzögert, damit Grafikressourcen erst während des Renderns und nicht zu früh beim Start angelegt werden. Die Änderung wurde erfolgreich gebaut.

### Offene Prüfungen

- **Shuttle-Hitbox:** Größe und Ausrichtung müssen mit dem sichtbaren Modell verglichen und im Spiel getestet werden.
- **Mondlandung:** Ankunftshöhe und Bodenkontakt müssen in einer frisch generierten Mondwelt geprüft werden.
- **Mondkrater:** Die Verteilung muss in mehreren Regionen kontrolliert werden, damit nicht versehentlich große kraterarme Bereiche entstehen.
- **Mondhimmel:** Position von Erde und Sonne sowie mögliche Überlagerungen müssen visuell geprüft werden.
- **Mondwetter:** Neben der ausgeblendeten Darstellung muss noch separat bestätigt werden, dass kein serverseitiger Wetterzyklus auf dem Mond aktiv bleibt.

### Statusregeln

Jeder Bugfix erhält einen nachvollziehbaren Status:

- **Untersucht:** Die mögliche Ursache wird im Quellcode geprüft.
- **Korrigiert:** Eine konkrete Codeänderung wurde committed.
- **Build erfolgreich:** GitHub Actions hat den betreffenden Commit erfolgreich gebaut.
- **Ingame bestätigt:** Der Fehler wurde mit dem gebauten Mod-JAR im Spiel überprüft.

Ein erfolgreicher Build ist nicht automatisch ein bestätigter Ingame-Fix. Unbestätigte Änderungen werden nicht als vollständig behoben ausgegeben.


# 20. Roadmap nach V1

V1 konzentriert sich auf den vollständigen Funktionsumfang, der in den vorherigen Abschnitten dieser README beschrieben ist. Die folgenden Erweiterungen sind für spätere Versionen vorgesehen und gehören ausdrücklich **nicht** zum V1-Umfang.

## Fest eingeplante Gewitter auf der Erde

Gewitter auf der Overworld gehören fest zum geplanten Funktionsumfang von SCHAL SPACE PROGRAM. Sie werden unabhängig davon aufgenommen, ob die spätere optionale Tornado-/Staubwirbel-Erweiterung für die Erde umgesetzt wird.

- Gewitter können die Sicht und die Wetterbedingungen an Raumhäfen beeinflussen.
- ATC kann Starts und Landungen bei gefährlichen Bedingungen verzögern oder vorübergehend ablehnen.
- NPC-Piloten reagieren vorsichtiger, warten auf bessere Bedingungen oder nutzen geeignete Ausweichlandeplätze.
- Passagiere erhalten Informationen über Verspätungen; Frachttransporte können sich ebenfalls verzögern.
- Wetter und Flugverkehr sollen zusammenarbeiten, damit Gewitter spürbare, aber faire Auswirkungen auf den Betrieb haben.

Diese Gewitter sind fest eingeplant und keine optionale Community-Abstimmung. Die genaue Umsetzung und Versionszuordnung wird im Entwicklungsverlauf festgelegt.

## V2 – Mars-Erweiterung

Nach V1 soll eine eigene Mars-Erweiterung folgen. Mars erhält eine eigene Welt beziehungsweise Dimension mit passenden Landschaften, Erkundungsorten und einem eigenständigen Wettersystem.

Geplante Mars-Wetterfunktionen:

- Ein eigenes Wettersystem, das unabhängig vom Wetter der Overworld und des Mondes arbeitet.
- Regionale Unterschiede bei Wetter und Wind.
- Staubstürme mit veränderter Sicht und Auswirkungen auf Außenaktivitäten.
- Staubablagerungen und weitere passende Umwelteffekte.
- Staubwirbel und tornadoähnliche Mars-Wetterereignisse, sofern sie technisch sinnvoll und performant umgesetzt werden können.
- Wetterabhängige Anpassungen für Raumhäfen und Flugbetrieb, zum Beispiel Einschränkungen bei besonders schlechter Sicht.

Die konkreten Wettertypen und ihre Auswirkungen werden während der V2-Entwicklung ausgearbeitet. Mars und sein Wettersystem sind nachgelagerte Erweiterungen und keine Voraussetzung für V1.

## V2.1 – Optionale Wetter-Erweiterung für die Erde

Wenn die tornadoähnlichen Staubwirbel auf dem Mars technisch gut funktionieren und Spieler sich eine entsprechende Erweiterung für die Erde wünschen, kann das System in V2.1 angepasst und auf der Overworld ergänzt werden.

- Die Übertragung auf die Erde ist abhängig von technischer Umsetzbarkeit und dem Feedback der Spieler.
- Das Erd-Wettersystem soll dabei passend zur Overworld umgesetzt werden und nicht einfach die Mars-Wetterkonfiguration übernehmen.
- Mögliche Auswirkungen auf Sicht, Raumhafenbetrieb und ATC werden bei der Umsetzung berücksichtigt.

Die Erweiterung ist ausdrücklich optional und noch nicht fest zugesagt. Sie wird erst nach V2 und anhand der Spielerwünsche entschieden.

# 21. Build und Entwicklung

Voraussetzungen:

- Minecraft Java 1.21.1.
- Fabric Loader für 1.21.1.
- Fabric API.
- Java 21.
- Gradle 8.10.2.

Build im Repository-Hauptverzeichnis:

```bash
gradle build
```

GitHub Actions baut das Projekt bei entsprechenden Pushes und stellt das erzeugte Mod-JAR als Build-Artefakt bereit.

---

# 22. Aktuelle Tests

## Job Terminal

1. Fabric Loader für Minecraft 1.21.1 und Fabric API installieren.
2. Das gebaute `schal_space_program-*.jar` in den `mods`-Ordner legen.
3. Das Job Terminal im Kreativ-Inventar unter Functional Blocks suchen oder folgenden Befehl verwenden:

```mcfunction
/give @s schal_space_program:job_terminal
```

4. Terminal öffnen, einen Beruf wählen und den Fracht-Testauftrag annehmen und abschließen.
5. Mit `/credits` das Guthaben prüfen.

Operator können zum Testen Credits hinzufügen:

```mcfunction
/credits add <amount>
```

## NPC-Datentest

Operator können Bürgerdatensätze erstellen und auflisten:

```mcfunction
/spp npc create "Mara" cargo
/spp npc list
```

Für einen sichtbaren NPC-Prototypen kann ein Villager mit eigenem Namen gespawnt werden:

```mcfunction
/spp npc spawn "Mara" cargo
/spp npc spawn "Alex" mechanic
/spp npc spawn "Nova" medic
```

Der Spawn-Befehl unterstützt die im NPC-System registrierten Berufskennungen, darunter `commander`, `first_officer`, `navigator`, `communications`, `engineer`, `mechanic`, `systems_operator`, `refueler`, `turret_operator`, `security`, `tactical`, `cargo`, `quartermaster`, `passenger_attendant`, `trader`, `medic`, `rescue_worker`, `search_operator`, `atc`, `dock_worker`, `station_operator`, `explorer` und `pilot`.

Der sichtbare Villager ist momentan ein erster Platzhalter-Prototyp: Er besitzt Name und Berufskennzeichnung, führt aber noch keine vollständigen beruflichen Aufgaben oder individuellen NPC-Animationen aus.

Die Hintergrundsimulation verarbeitet höchstens acht Bürgerdatensätze pro 100 Server-Ticks. Sie scannt keine Chunks, sucht nicht nach Entities und führt keine Pfadfindung aus. Bürgerdatensätze werden in der Overworld PersistentState gespeichert und sind auf dem Server für alle Spieler gemeinsam. Persönlichkeits- und Aktivitätsdaten gehören zur persistenten NPC-Grundlage.

---

**SCHAL SPACE PROGRAM – eine lebendige Minecraft-Weltraumwelt, in der nicht nur der Spieler unterwegs ist, sondern das ganze Universum.**
