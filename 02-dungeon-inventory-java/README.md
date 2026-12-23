# Dungeon Inventory — Java

A small runnable inventory domain, not a full videogame. The model uses immutable item and stack records, exact decimal weights/values, typed item categories and predicate-based search. It enforces capacity, stacking, distinct equipment, positive quantities and consistent item identities without exposing mutable collections.

## Run

Install Java 21 JDK. From this directory use Bash:

```bash
bash run.sh
bash test.sh
```

The example displays the inventory and calculated weight/value. Tests cover stacking, capacity boundaries, immutability, filtering, removal and invalid input.

## Provenance

The original [exercise](EXERCISE.md) is preserved. This implementation was completed by Leona / ChatGPT at Anthony's request in December 2026. **AI-assisted reference solution**, not evidence of an independently completed student exercise. Bug Zoo retains its original separate authorship.

## Engineering checks

`bash mvnw verify` (Java 21) runs JUnit tests, including the original
regression checks, boundary overflow, immutable snapshots and failed-mutation
atomicity. JaCoCo produces a report under `target/site/jacoco/`.
The original dependency-free `test.sh` remains available.
