# Dependencies and Repositories

## Repositories

Define where artifacts are downloaded from:

```kotlin
repositories {
    mavenCentral()
}
```

## Dependencies

```kotlin
dependencies {
    implementation("com.google.guava:guava:33.0.0-jre")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.2")
}
```

## Common Configurations

- `implementation`
- `api` (for library projects)
- `testImplementation`
- `runtimeOnly`

## Diagram: Dependency Resolution Path

```mermaid
graph LR
    A[📦 Project] --> B[📚 implementation]
    A --> C[🧪 testImplementation]
    A --> D[🏃 runtimeOnly]
    B --> E[🌐 Maven Central]
    C --> E
    D --> E
```

## Practice

Run: `./gradlew dependencies`

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Tasks and Task Configuration](05-tasks-and-configuration.md)
- Next: [Plugins](07-plugins.md)

## Related Topics

- [Publishing Artifacts](11-publishing-artifacts.md)
- [Common Commands Cheat Sheet](14-common-commands-cheat-sheet.md)
