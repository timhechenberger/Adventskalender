# 🎄 Adventskalender

Ein digitaler Adventskalender als JavaFX-Desktop-App. 24 Türchen, hinter jedem steckt ein Video – dazu ein Weihnachts-MediaPlayer und wechselbare Custom-Cursor.

*Schulprojekt – 3AHINF / POS*

## Features

- **24 Türchen** – Klick auf ein Türchen öffnet die Detail-Ansicht mit dem passenden Video (`Play` / `Pause` / `Reset`)
- **Settings-Screen** mit MediaPlayer für 5 Weihnachtssongs (`Play`, `Pause`, `Reset`, `Prev`, `Next`)
- **Custom-Cursor** – Schneemann, Stern oder Mistelzweig per Klick auf die Icons oben links
- Weihnachtliches UI mit animiertem GIF-Hintergrund

## Tech-Stack

| | |
|---|---|
| Sprache | Java 20 |
| UI | JavaFX 20 (Controls, FXML, Media) |
| Build | Maven (Wrapper dabei) |
| Tests | JUnit 5 |

## Starten

```bash
./mvnw clean javafx:run       # Windows: .\mvnw.cmd clean javafx:run
```

Voraussetzung: **JDK 20+** (aktuell im System: JDK 11 → reicht nicht, `pom.xml` kompiliert auf Release 20).

Alternativ direkt aus IntelliJ: `AdventskalenderApplication` als Main-Klasse starten.

## Aufbau

```
src/main/
├── java/org/example/adventskalender/
│   ├── AdventskalenderApplication.java     # Entry Point, lädt Hauptansicht (800x570)
│   ├── AdventskalenderController.java      # Kalender-Grid: baut 24 Türen, Routing, Cursor
│   ├── AdventskalenderTür.java             # Model: URL + Titel eines Türchens
│   ├── AdventskalenderTürController.java   # Video-Ansicht eines Türchens
│   ├── SettingsController.java             # Song-Player
│   └── myURL.java                          # Singleton, reicht die Video-URL zwischen Screens durch
└── resources/
    ├── org/example/adventskalender/*.fxml  # 3 Views: Adventskalender / Türchen / Settings
    ├── mp4/1.mp4 … 24.mp4                  # ein Video pro Türchen
    ├── Music/song1–5.mp3                   # Songs für den Settings-Player
    └── *.png/*.jpg/*.gif                   # Hintergründe, Icons, Cursor
```

**Navigation:** Alle drei Views teilen sich eine `Stage` – gewechselt wird per `stage.setScene(...)`. Beim Klick auf ein Türchen wird die Video-URL über das Singleton `myURL` an den `AdventskalenderTürController` übergeben, die Türnummer per `displayName()`.

## Bekannte Stolpersteine

- **`pom.xml`:** `mainClass` zeigt noch auf `HelloApplication` (Vorlagen-Rest) → `mvn javafx:run` bricht ab. Korrekt wäre `org.example.adventskalender/org.example.adventskalender.AdventskalenderApplication`.
- **`SettingsController`:** Der Musik-Ordner ist als absoluter Pfad hartcodiert (`C:\Users\timhe\...`) → läuft nur auf diesem Rechner. Besser über `getClass().getResource("/Music")` laden.
- **Cursor-Wechsel:** `SetMouseSnowMan()` & Co. greifen auf das Feld `scene` zu, das erst nach einem Screen-Wechsel gesetzt wird → NPE, wenn man direkt nach dem Start klickt.
- Türchen lassen sich unabhängig vom Datum öffnen (kein Kalender-Check).
