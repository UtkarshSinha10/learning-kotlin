Resolve `unresolved reference: kotlinx` (kotlinx.coroutines) — options

Option A (recommended): Use Gradle

1. Install Gradle or use the Gradle wrapper.
2. From project root (where this README and `tutorial.kt` live) run:

   gradle run

This project includes a Gradle build that declares `org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3`.
Gradle will download the dependency and run the `main()` in `tutorial.kt`.

Option B: Compile manually with the coroutines JAR (PowerShell)

1. Download the coroutines JAR from Maven Central:

   $url = 'https://repo1.maven.org/maven2/org/jetbrains/kotlinx/kotlinx-coroutines-core/1.7.3/kotlinx-coroutines-core-1.7.3.jar'
   Invoke-WebRequest -Uri $url -OutFile 'kotlinx-coroutines-core-1.7.3.jar'

2. Compile `tutorial.kt` (uses kotlinc from your PATH):

   kotlinc .\tutorial.kt -cp .\kotlinx-coroutines-core-1.7.3.jar -include-runtime -d tutorial.jar

3. Run the program (include the coroutines JAR on the classpath):

   java -cp "tutorial.jar;kotlinx-coroutines-core-1.7.3.jar" TutorialKt

Note: the main class for a top-level `main()` in `tutorial.kt` is `TutorialKt` (capitalized file name + Kt). If you renamed the file, adjust accordingly.

If you prefer a Gradle wrapper for reproducible builds, run `gradle wrapper` once to generate the wrapper files, then use `./gradlew.bat run` on Windows.
