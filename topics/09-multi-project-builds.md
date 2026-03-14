# Multi-Project Builds

Use multi-project builds to manage several modules in one repository.

## settings.gradle(.kts)

```kotlin
rootProject.name = "sample-platform"
include("app", "core", "common")
```

## Benefits

- Shared dependency and plugin conventions.
- Better separation of responsibilities.
- Reusable modules.

## Practice

- Create `core` library and `app` module.
- Make `app` depend on `core`.

## Guided Exercise (Using This Repository)

Use the project in `multi-module-sample/` to practice a 3-module dependency chain:

- `core`: shared implementation
- `api`: library facade depending on `core`
- `app`: executable app depending on `api`

Dependency flow: `app -> api -> core`

## Diagram: Module Dependency Architecture

```mermaid
graph LR
	APP[📱 app module] --> API[🔌 api module]
	WEB[🌐 web module] --> API
	API --> CORE[🧠 core module]
```

From `multi-module-sample/`, run:

```bash
./gradlew projects
./gradlew build
./gradlew :app:run
./gradlew :api:test
./gradlew :core:test
```

Expected result:

- Build succeeds for all modules.
- Running `:app:run` prints a greeting that comes from `core`, accessed through `api`.

## Challenge Task

Add a new `web` module and make it depend on `api`.

Try to complete the following:

1. Include `web` in `settings.gradle.kts`.
2. Create `web/build.gradle.kts` with the `application` plugin.
3. Add a simple `main` class in `web` that calls the API facade.
4. Run a full build and then run the `web` app.

Stretch goal:

- Add one test in `web` that verifies it can call the API module successfully.

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Build Scripts: Groovy vs Kotlin DSL](08-build-scripts-groovy-vs-kotlin-dsl.md)
- Next: [Testing and Quality Checks](10-testing-and-quality-checks.md)

## Related Topics

- [Project Structure](03-project-structure.md)
- [Tasks and Task Configuration](05-tasks-and-configuration.md)
- [Multi-Module Practice Project](../multi-module-sample/README.md)
