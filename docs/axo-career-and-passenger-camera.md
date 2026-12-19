# Axo als Bürger mit Beruf und Außenkamera für Schiffe

Dieses Dokument erweitert die Planung von SCHAL SPACE PROGRAM. Es beschreibt gewünschtes Verhalten und ist noch keine Implementierung.

## 1. Axos eigenes Berufsleben

Axo ist nicht nur ein Kampf- oder Erkundungsbegleiter. Er ist ein eigenständiger Bewohner der Spielwelt und kann beruflich tätig sein.

### Berufsmöglichkeiten

Der Spieler kann Axo direkt einen Beruf zuweisen, zum Beispiel:
- Cargo Operator
- Space Mechanic
- Medic
- Security Officer
- Explorer
- Rescue Worker

Wenn die automatische Berufswahl aktiviert ist, kann Axo selbst nach einer passenden Stelle suchen und einen Beruf annehmen. Er soll dabei seine Fähigkeiten, bisherige Erfahrung und die aktuelle Verfügbarkeit von Aufträgen berücksichtigen.

### Arbeit und Fortschritt

- Axo nimmt echte Aufträge an und erledigt passende Arbeitsschritte.
- Er erhält Credits und Berufserfahrung für abgeschlossene Aufträge.
- Seine Stufe und Erfahrung bleiben gespeichert.
- Er kann mit der Zeit bessere Aufträge und anspruchsvollere Aufgaben übernehmen.
- Der Spieler kann seinen Beruf wechseln oder die automatische Berufswahl erlauben bzw. deaktivieren.

### Geldverwaltung

Es gibt zwei einstellbare Modelle:
1. **Gemeinsames Konto:** Axos Arbeitslohn wird dem Spielerkonto gutgeschrieben.
2. **Eigenes Konto:** Axo verwaltet seine Credits selbst und kann sie später für erlaubte Ausrüstung, Reparaturen oder Upgrades ausgeben.

Die Auszahlung erfolgt nur für tatsächlich erledigte Aufträge. Es darf keine passive Geldgenerierung ohne Arbeit geben. Kontostand, Beruf, XP und laufender Auftrag müssen gespeichert werden.

### Performance

- Axo arbeitet in der Nähe des Spielers mit detaillierter Simulation.
- Ist Axo weit entfernt, werden Arbeitsfortschritt und Reise vereinfacht berechnet.
- Keine dauerhafte Voll-KI für jeden Arbeitsschritt außerhalb geladener Bereiche.
- Aufträge haben klare Zustände wie angenommen, unterwegs, in Arbeit und abgeschlossen.

## 2. Außenkamera für Passagiere

Wenn der Spieler an Bord eines Raumschiffs sitzt, kann er zwischen Innenansicht und einer Third-Person-Außenkamera wechseln.

### Bedienung und Darstellung

- **Innenansicht:** normale Sitz- bzw. Cockpitperspektive.
- **Außenansicht:** Kamera zeigt das vollständige Schiff von außen, vorzugsweise leicht hinter und oberhalb des Schiffs.
- **Kameradrehung:** Spieler kann die Ansicht um das Schiff herum bewegen.
- **Zoom:** Kameraabstand kann angepasst werden.
- **Zurückwechseln:** erneuter Tastendruck bringt den Spieler in die Innenansicht zurück.

Die Außenkamera ist rein zur Beobachtung gedacht. Der NPC-Pilot behält die Kontrolle; der Spieler wird dadurch nicht zum Piloten.

### Technische Leitlinien

- Die Kamera folgt der tatsächlichen Position und Ausrichtung des Schiffs.
- Kamera-Kollision verhindert, dass die Ansicht durch Wände oder Gelände schneidet.
- Im Schiffsinneren bleibt die normale Minecraft-Spielerbewegung aktiv.
- Die Außenansicht soll keine zweite vollständige Schiffs-Simulation erzeugen.
- Für große Schiffe werden dieselben sparsamen Außenmodelle und LOD-/Darstellungsregeln wie bei der normalen Schiffsansicht verwendet.
- Multiplayer muss berücksichtigt werden: Die Kamera ist lokal für den jeweiligen Passagier; Schiffszustand und Bewegung bleiben serverautoritativ.

## 3. Empfohlene Implementierungsreihenfolge

1. Axos gespeicherte Berufs-, XP- und Kontodaten ergänzen.
2. Manuelle Berufszuteilung und gemeinsames/eigenes Konto implementieren.
3. Einen einfachen, tatsächlich abschließbaren Axo-Arbeitsauftrag hinzufügen.
4. Optionale automatische Jobsuche und vereinfachte Fernsimulation ergänzen.
5. Bei einem kleinen Testschiff Sitz- und Innenansicht umschalten.
6. Außenkamera mit Drehung, Zoom und Kollisionsprüfung testen.
7. Multiplayer testen und erst danach auf große Frachter und weitere Schiffsklassen erweitern.

**Status:** Planung. Axos Berufssystem und die Passagier-Außenkamera sind noch nicht im Spiel implementiert.
