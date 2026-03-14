# Gradle Wrapper

Gradle Wrapper ensures everyone uses the same Gradle version.

## Why It Matters

- Reproducible builds
- Easier onboarding
- CI consistency

## Generate or Update

```bash
gradle wrapper --gradle-version 8.12
```

Then use:

```bash
./gradlew build
```

## Diagram: Wrapper Execution Flow

```mermaid
flowchart LR
	A[👩‍💻 Developer/CI] --> B[📜 ./gradlew]
	B --> C[📌 Uses pinned Gradle version]
	C --> D[✅ Consistent Build Output]
```

## Files Added

- `gradlew`
- `gradlew.bat`
- `gradle/wrapper/gradle-wrapper.properties`
- `gradle/wrapper/gradle-wrapper.jar`

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Performance and Build Optimization](12-performance-and-optimization.md)
- Next: [Common Commands Cheat Sheet](14-common-commands-cheat-sheet.md)

## Related Topics

- [Installing Gradle](02-installing-gradle.md)
- [Common Commands Cheat Sheet](14-common-commands-cheat-sheet.md)
