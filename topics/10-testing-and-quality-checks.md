# Testing and Quality Checks

## Testing

If using JUnit 5:

```kotlin
tasks.test {
    useJUnitPlatform()
}
```

Run tests:

```bash
./gradlew test
```

## Quality Tools

Typical integrations:

- Checkstyle
- PMD
- SpotBugs
- JaCoCo

## Practice

- Add one failing test.
- Run `test`, fix the code, rerun.

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Multi-Project Builds](09-multi-project-builds.md)
- Next: [Publishing Artifacts](11-publishing-artifacts.md)

## Related Topics

- [Tasks and Task Configuration](05-tasks-and-configuration.md)
- [Performance and Build Optimization](12-performance-and-optimization.md)
