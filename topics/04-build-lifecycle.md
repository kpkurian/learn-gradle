# Gradle Build Lifecycle

Gradle lifecycle has three main phases:

1. **Initialization**: Determines which projects participate.
2. **Configuration**: Evaluates build scripts and configures tasks.
3. **Execution**: Runs selected tasks and dependencies.

## Diagram: Build Lifecycle Flow

```mermaid
flowchart LR
	A[🚀 Initialization] --> B[⚙️ Configuration]
	B --> C[▶️ Execution]
	B --> D[🕸️ Task Graph Created]
	D --> C
```

## Important Detail

Task configuration happens before task execution, so avoid expensive work directly in configuration blocks.

## Practice

- Run: `./gradlew help --scan` (if available)
- Observe configured tasks and execution behavior.

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Project Structure](03-project-structure.md)
- Next: [Tasks and Task Configuration](05-tasks-and-configuration.md)

## Related Topics

- [Tasks and Task Configuration](05-tasks-and-configuration.md)
- [Performance and Build Optimization](12-performance-and-optimization.md)
