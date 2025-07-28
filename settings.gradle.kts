pluginManagement {
    includeBuild("build-logic")
}

plugins {
    id("root.settings")
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}

rootProject.name = "reproducer-included-builds"
