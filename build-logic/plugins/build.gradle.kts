plugins {
    `kotlin-dsl`
    kotlin("jvm") version "2.2.0"

}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(23)
}

gradlePlugin {
    plugins {
        register("root-project") {
            id = "root.project"
            implementationClass = "org.example.RootProjectPlugin"
        }
    }
}