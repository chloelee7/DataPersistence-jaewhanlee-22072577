# DataPersistence-jaewhanlee-22072577

Data Persistence PoC for the semiconductor sample assignment.

## Goal

This project proves that Sample data can be saved to JSON, loaded again after application restart, and managed through a repository-style CRUD API.

## Package Responsibilities

- `model`: domain data. `Sample` uses the same field shape planned for the final system.
- `persistence`: JSON file loading and saving. `JsonFileStore` owns file I/O and Jackson serialization.
- `repository`: CRUD boundary. `FileSampleRepository` uses the persistence layer but exposes Sample-specific operations.
- `app`: small console entry point for manual verification.

## Data File

Sample data is stored in:

```text
data/samples.json
```

The file contains a JSON array. Missing or empty files are loaded as empty collections.

## Run

```bash
./gradlew run
```

The demo run creates `SAMPLE-DEMO` when it does not exist and prints all stored samples.

## Test

```bash
./gradlew test
```

The tests cover save, find, update, delete, reload from disk, missing file loading, and empty file loading.
