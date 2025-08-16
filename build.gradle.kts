plugins {
    kotlin("jvm") version "1.9.10"
    application
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
}

application {
    // The Kotlin compiler generates a class for top-level functions.
    // For `tutorial.kt` the generated class is `TutorialKt` (capitalized file name + Kt).
    mainClass.set("TutorialKt")
}
