# Multi-Module Gradle Sample

This sample demonstrates a Gradle multi-project setup with four modules:

- `core`: Java library module containing shared logic
- `api`: Java library module depending on `core`
- `app`: Application module depending on `api`
- `web`: Application module depending on `api`

Dependency flow: `app -> api -> core` and `web -> api -> core`

## Run Commands

```bash
# From multi-module-sample/
./gradlew projects
./gradlew build
./gradlew :app:run
./gradlew :web:run
./gradlew :api:test
./gradlew :core:test
./gradlew :web:test
./gradlew helloMulti
```

## Learning Mapping

- Topic 09: Multi-project builds
- Topic 05: Task configuration (`helloMulti`)
- Topic 10: Testing across modules
