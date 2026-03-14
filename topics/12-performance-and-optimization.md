# Performance and Build Optimization

## Key Techniques

- Enable build cache.
- Use configuration cache when compatible.
- Avoid eager task creation.
- Keep dependency graph clean.

## `gradle.properties` Ideas

```properties
org.gradle.caching=true
org.gradle.parallel=true
org.gradle.configuration-cache=true
```

## Diagnostics

- Use Build Scan when available.
- Compare build times before/after changes.

## Diagram: Optimization Feedback Loop

```mermaid
flowchart TD
	A[⏱️ Measure Build Time] --> B[🔎 Identify Bottlenecks]
	B --> C[🛠️ Apply Optimizations]
	C --> D[🔁 Re-run Build]
	D --> A
```

## Navigation

- Home: [Learn Gradle](../README.md)
- Previous: [Publishing Artifacts](11-publishing-artifacts.md)
- Next: [Gradle Wrapper](13-gradle-wrapper.md)

## Related Topics

- [Gradle Build Lifecycle](04-build-lifecycle.md)
- [Testing and Quality Checks](10-testing-and-quality-checks.md)
