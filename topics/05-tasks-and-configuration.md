# Tasks and Task Configuration

Tasks are the building blocks of Gradle builds.

## Create a Simple Task

```kotlin
tasks.register("hello") {
    doLast {
        println("Hello, Gradle!")
    }
}
```

## Useful Patterns

- `tasks.register(...)` for lazy creation.
- `dependsOn(...)` to define execution order.
- `mustRunAfter(...)` for ordering constraints.

## Diagram: Task Relationships

```mermaid
graph TD
    A[🏗️ build] --> B[🧱 compileJava]
    A --> C[🧪 test]
    C --> B
    D[👋 hello] --> E[⚡ doLast action]
```

## Practice

- Add `hello` task.
- Run: `./gradlew hello`

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Gradle Build Lifecycle](04-build-lifecycle.md)
- Next: [Dependencies and Repositories](06-dependencies-and-repositories.md)

## Related Topics

- [Plugins](07-plugins.md)
- [Testing and Quality Checks](10-testing-and-quality-checks.md)
