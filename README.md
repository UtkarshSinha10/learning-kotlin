# Kotlin Tutorial

This workspace contains `tutorial.kt` — a single-file Kotlin tutorial covering:

- Basics: variables, types, control flow
- Functions: higher-order, lambdas, default and named args
- Collections and functional operations
- Data classes and destructuring
- OOP: classes, inheritance, interfaces
- Error handling using sealed classes
- Concurrency examples (Executor/Threads)
- Coroutines example (commented out, requires dependency)
- Best practices notes
- Design patterns: Factory, Singleton, Strategy, Observer, Adapter, Decorator, Facade, Builder, Prototype, Command, State, Template Method
- Sequential programming example

How to run (Windows PowerShell):

1. Using kotlinc (Kotlin compiler) if installed:

```powershell
kotlinc tutorial.kt -include-runtime -d tutorial.jar; kotlin tutorial.jar
```

2. Or use Gradle / IntelliJ: create a Kotlin/JVM Gradle project and include `tutorial.kt` in `src/main/kotlin`.

Coroutines:

- To run the coroutine example, add the dependency:
  - Gradle: implementation "org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3"
- Then uncomment the coroutine block in `tutorial.kt` and run via Gradle or kotlinc with the library on the classpath.

Notes:

- The file is intentionally self-contained and uses stdout for demonstration.
- Design pattern examples are minimal and intended to teach the concept; adapt for production-quality code.

Happy learning!
