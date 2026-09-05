# Point-of-Sale Receipt Management System

A Java OOP exercise modeling a store receipt: articles with different
pricing rules, receipt lines, and a running total.

## Domain model

- **`articles.Article`** — abstract base for a sellable item (code, name,
  unit price), with `equals`/`hashCode` based on `code`.
  - **`articles.Subventionne`** — a subsidised article, priced simply as
    `quantity * unitPrice`.
  - **`articles.NonSubventionne`** — a non-subsidised article whose pricing
    rule depends on its unit of measure:
    - `Piece` — full price per unit
    - `Kilo` — 2% discount per kg
    - `PaquetDeTrois` — priced by packs of three
- **`unites.UniteMesure`** — functional interface (`calculer(prix, qte)`)
  for a unit-of-measure pricing strategy; `Piece`, `Kilo`, and
  `PaquetDeTrois` each implement it.
- **`recus.LigneRecu`** — one line of a receipt: an article, a quantity, and
  the computed line total.
- **`recus.Recu`** — a receipt: a fixed-size array of lines plus the running
  total.

## Project structure

```
Point-of-Sale-Receipt-Management-System/
├── pom.xml
└── src/main/java/
    ├── articles/   Article, Subventionne, NonSubventionne
    ├── unites/     UniteMesure, Piece, Kilo, PaquetDeTrois
    ├── recus/      LigneRecu, Recu           # Recu.main() has the original scripted demo
    └── app/        App.java                  # interactive console front end (new)
```

## Running it

### Interactive front end
```bash
mvn compile exec:java
```

or without Maven:

```bash
javac -d out $(find src -name "*.java")
java -cp out app.App
```

`App` lets you register articles (subsidised, or non-subsidised with a
pricing rule), add lines to a running receipt, print it, and export it as a
small standalone `receipt.html` file.

### Original scripted demo
```bash
java -cp out recus.Recu
```

## Notes on changes made

- Reorganized from a single flat folder into a standard Maven layout,
  matching the packages already declared in the original files.
- `NonSubventionne.calculerPrix()` picks its pricing rule by checking
  `unite.getClass().getSimpleName()` against `"Piece"` / `"Kilo"`. In the
  original code, `Piece`, `Kilo`, and `PaquetDeTrois` were empty classes
  (their pricing logic was commented out) and the demo in `Recu.main()`
  actually passed plain lambdas for `UniteMesure` — since a lambda's class
  name never matches `"Piece"`/`"Kilo"`, this silently fell through to the
  pack-of-three formula every time, regardless of which rule was intended.
  To make the new `App` front end (and the unit system in general) behave
  correctly, `Piece`, `Kilo`, and `PaquetDeTrois` now implement
  `UniteMesure` using the logic that was already sketched out (commented)
  in each file, and are used as real objects instead of lambdas. No other
  business logic was changed.
