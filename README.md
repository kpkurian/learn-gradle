# Learn Gradle

A practical, topic-by-topic guide to learning Gradle from fundamentals to common real-world workflows.

## Table of Contents

1. [What is Gradle?](topics/01-what-is-gradle.md)
2. [Installing Gradle](topics/02-installing-gradle.md)
3. [Project Structure](topics/03-project-structure.md)
4. [Gradle Build Lifecycle](topics/04-build-lifecycle.md)
5. [Tasks and Task Configuration](topics/05-tasks-and-configuration.md)
6. [Dependencies and Repositories](topics/06-dependencies-and-repositories.md)
7. [Plugins](topics/07-plugins.md)
8. [Build Scripts: Groovy vs Kotlin DSL](topics/08-build-scripts-groovy-vs-kotlin-dsl.md)
9. [Multi-Project Builds](topics/09-multi-project-builds.md)
10. [Testing and Quality Checks](topics/10-testing-and-quality-checks.md)
11. [Publishing Artifacts](topics/11-publishing-artifacts.md)
12. [Performance and Build Optimization](topics/12-performance-and-optimization.md)
13. [Gradle Wrapper](topics/13-gradle-wrapper.md)
14. [Common Commands Cheat Sheet](topics/14-common-commands-cheat-sheet.md)
15. [Next Steps and Practice Projects](topics/15-next-steps-and-practice-projects.md)

## Practice Sample Project

- Start here: [sample-project](sample-project/README.md)
- This includes a minimal Java app, tests, and a custom Gradle learning task.

## Multi-Module Practice Project

- Start here: [multi-module-sample](multi-module-sample/README.md)
- This includes `app`, `api`, `core`, and `web` modules to practice topic 09.

## Quick Navigation

- Start learning: [Topic 01](topics/01-what-is-gradle.md)
- Jump to multi-module deep dive: [Topic 09](topics/09-multi-project-builds.md)
- Run a single-module practice app: [sample-project](sample-project/README.md)
- Run a multi-module practice app: [multi-module-sample](multi-module-sample/README.md)

## Learning Journey Diagram

```mermaid
flowchart TD
	A[📘 Topic 01-03\nFoundations] --> B[🛠️ Topic 04-08\nCore Build Skills]
	B --> C[🧩 Topic 09\nMulti-Project Builds]
	B --> D[✅ Topic 10-14\nQuality, Publish, Optimize]
	C --> E[🚀 sample-project\nSingle-module practice]
	C --> F[🏗️ multi-module-sample\napp/api/core/web]
	D --> G[🎯 Topic 15\nNext Steps]
	E --> G
	F --> G
```

## How to Use This Repository

- Read one topic at a time in order.
- Try the commands and snippets in a sample project.
- Keep personal notes under each section.
- Revisit optimization and multi-project topics after basics are clear.
