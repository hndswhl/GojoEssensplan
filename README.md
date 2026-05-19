# Gojos Essensplan 🐰

Eine kleine Java-Swing-Desktop-App, die den Futterplan für ein Kaninchen
("Gojo") übersichtlich macht: Tagespläne, Gemüse-Auswahl mit Ampelfarben
und ein Gewichtsverlauf-Diagramm mit Warnungen.

## Features

- **Start** – Hero-Karte, "Heute"-Übersicht (Heu / Frischfutter / Wasser),
  Vorschau auf die nächste geplante Portion.
- **Plan** – Wochen-Tabs (Mo–So). Mit einem Tap auf *Jetzt füttern*
  öffnet sich ein Dialog mit Suchfeld und ~90 Gemüsesorten, sortiert
  nach Ampelfarbe (grün / gelb / rot).
- **Gewicht** – Liniendiagramm mit Gradientfläche, ausklappbare
  Eintragsliste und Plausibilitätsprüfung. Warnt automatisch bei
  starker Ab- oder Zunahme (Ausnahmen: Jungtier <7 Monate, schwanger).
- **Gemüse-Datenbank** – In-Memory-Liste mit Hinweisen pro Sorte,
  basierend auf [kaninchenwiese.de](https://kaninchenwiese.de/ernaehrung/futterlisten/gemueseliste/).

## Screenshots

| Start | Plan | Gewicht |
| :---: | :---: | :---: |
| ![Start](docs/screenshots/01-start.png) | ![Plan](docs/screenshots/02-plan.png) | ![Gewicht](docs/screenshots/03-gewicht.png) |

## Tech-Stack

- Java 21 (kompatibel bis JDK 26 getestet)
- Swing + AWT, System-Look-and-Feel
- Custom-painted Karten, Buttons und Diagramm (Graphics2D)
- Keine externen Dependencies

## Projektstruktur

```
src/gojo/
├── MainFrame.java              # Hauptfenster + Start-Tab
├── PlanPanel.java              # Plan-Tab (Wochentage + Einträge)
├── AuswahlDialog.java          # Gemüse-Auswahl-Dialog
├── GewichtPanel.java           # Gewichts-Tab inkl. Diagramm
├── GemueseDB.java              # In-Memory-Gemüse-Datenbank
├── Gemuese.java                # Datenmodell Gemüse
├── Ampelfarbe.java             # Enum: GRUEN / GELB / ROT
├── FutterEintrag.java          # Datenmodell Futtereintrag
├── GewichtEintrag.java         # Datenmodell Gewichtseintrag
├── Portion.java                # Datenmodell Portion
├── FutterplanService.java      # Service-Interface (DB-Abstraktion)
├── FutterplanServiceImpl.java  # Vorläufige Implementierung
└── NavigationListener.java     # Interface für Tab-Navigation
```

## Build & Run

Voraussetzung: JDK 21 oder neuer.

```sh
# Kompilieren
mkdir -p bin
javac -d bin -sourcepath src src/gojo/*.java

# Starten
java -cp bin gojo.MainFrame
```

Alternativ kann das Projekt direkt in Eclipse importiert werden
(`.classpath` / `.project` sind nicht eingecheckt; Eclipse erkennt
das `src/`-Layout automatisch).

## Roadmap

- [ ] Persistenz: `FutterplanServiceImpl` an eine echte Datenbank hängen
- [ ] Notizen-Tab mit Funktionalität füllen
- [ ] Profil-Bildschirm (Alter, Schwangerschaft → Gewichts-Warnungen)
- [ ] Energie-/Nährwerte pro Gemüse für Übergewichts-Empfehlungen

---

*Schulprojekt – keine Lizenz vergeben.*
