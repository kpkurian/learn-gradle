# Plugins

Plugins add ready-made build behavior.

## Apply Core Plugins

```kotlin
plugins {
    java
    application
}
```

## Apply Community Plugins

```kotlin
plugins {
    id("com.github.ben-manes.versions") version "0.51.0"
}
```

## Tips

- Keep plugin versions explicit.
- Use only plugins you need.
- Check plugin docs for compatible Gradle versions.

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Dependencies and Repositories](06-dependencies-and-repositories.md)
- Next: [Build Scripts: Groovy vs Kotlin DSL](08-build-scripts-groovy-vs-kotlin-dsl.md)

## Related Topics

- [Tasks and Task Configuration](05-tasks-and-configuration.md)
- [Build Scripts: Groovy vs Kotlin DSL](08-build-scripts-groovy-vs-kotlin-dsl.md)
