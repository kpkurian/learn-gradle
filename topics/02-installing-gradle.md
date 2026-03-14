# Installing Gradle

## Option 1: Use Gradle Wrapper (Recommended)

Most projects include `gradlew`/`gradlew.bat`, which pins a Gradle version for consistent builds.

Run in a Gradle project:

```bash
./gradlew --version
```

## Option 2: System Installation

- Install via package manager or manual download.
- Verify with:

```bash
gradle --version
```

## Prerequisites

- Install a compatible JDK.
- Set `JAVA_HOME` when required by your environment.

## Tip

For learning and team projects, prefer the wrapper over globally installed Gradle.

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [What is Gradle?](01-what-is-gradle.md)
- Next: [Project Structure](03-project-structure.md)

## Related Topics

- [Gradle Wrapper](13-gradle-wrapper.md)
- [Common Commands Cheat Sheet](14-common-commands-cheat-sheet.md)
