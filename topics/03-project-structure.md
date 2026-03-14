# Project Structure

A basic Gradle project commonly includes:

- `settings.gradle` or `settings.gradle.kts`
- `build.gradle` or `build.gradle.kts`
- `gradle.properties` (optional)
- `gradle/` wrapper files
- `src/main/...` and `src/test/...`

## Example Layout

```text
my-app/
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── gradle/
├── gradlew
├── gradlew.bat
└── src/
    ├── main/java
    └── test/java
```

## Diagram: Project Layout

```mermaid
graph TD
    A[📦 Project Root] --> B[⚙️ settings.gradle.kts]
    A --> C[🧾 build.gradle.kts]
    A --> D[🔧 gradle.properties]
    A --> E[🧰 gradle wrapper files]
    A --> F[📁 src/main]
    A --> G[🧪 src/test]
```

## Notes

- `settings` defines project names/modules.
- `build` defines plugins, dependencies, and tasks.

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Installing Gradle](02-installing-gradle.md)
- Next: [Gradle Build Lifecycle](04-build-lifecycle.md)

## Related Topics

- [Multi-Project Builds](09-multi-project-builds.md)
- [Gradle Wrapper](13-gradle-wrapper.md)
