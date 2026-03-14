# Publishing Artifacts

Use the `maven-publish` plugin to publish JARs and metadata.

## Basic Setup

```kotlin
plugins {
    `maven-publish`
}

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }
}
```

## Destinations

- Local: `mavenLocal()`
- Remote repository managers (Nexus/Artifactory/GitHub Packages)

## Diagram: Publishing Pipeline

```mermaid
flowchart LR
    A[💻 Source Code] --> B[📦 Jar Artifact]
    B --> C[🚚 maven-publish]
    C --> D[🏠 mavenLocal]
    C --> E[☁️ Remote Repository]
```

## Practice

Run: `./gradlew publishToMavenLocal`

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Testing and Quality Checks](10-testing-and-quality-checks.md)
- Next: [Performance and Build Optimization](12-performance-and-optimization.md)

## Related Topics

- [Dependencies and Repositories](06-dependencies-and-repositories.md)
- [Gradle Wrapper](13-gradle-wrapper.md)
