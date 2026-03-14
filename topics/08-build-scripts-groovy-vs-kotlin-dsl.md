# Build Scripts: Groovy vs Kotlin DSL

Gradle supports two DSLs:

- Groovy: `build.gradle`
- Kotlin: `build.gradle.kts`

## Groovy Example

```groovy
plugins {
    id 'java'
}
```

## Kotlin Example

```kotlin
plugins {
    java
}
```

## Which One to Use?

- Use Kotlin DSL for better IDE support and type safety.
- Use Groovy DSL if maintaining older existing projects.

## Diagram: DSL Comparison Flow

```mermaid
flowchart TD
    A[🧾 Gradle Build Script] --> B[🐘 Groovy DSL\nbuild.gradle]
    A --> C[🟦 Kotlin DSL\nbuild.gradle.kts]
    B --> D[🧩 Plugins]
    B --> E[📦 Dependencies]
    C --> D
    C --> E
```

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Plugins](07-plugins.md)
- Next: [Multi-Project Builds](09-multi-project-builds.md)

## Related Topics

- [Project Structure](03-project-structure.md)
- [Plugins](07-plugins.md)
