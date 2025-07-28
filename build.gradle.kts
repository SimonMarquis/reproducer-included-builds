plugins {
    id("root.project")
    kotlin("jvm") version "2.2.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // HERE! This line is no longer correctly recognized by the IDE (on AndroidStudio, go-to-definition still works)
    implementation(libs.jetbrains.annotations)
    // HERE! This line is perfectly fine for the IDE, go-to-definition works, but does not compile (shows up as unresolved reference, whereas it was flagged as "internal" on Android Studio)
    // implementation(libs.`jetbrains-annotations`)
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(24)
}
