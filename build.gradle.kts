plugins {
    kotlin("jvm") version "2.4.21"
}

group = "com.ginsberg"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("tools.aqua:z3-turnkey:4.14.0")
    testImplementation(kotlin("test"))
    testImplementation("org.assertj:assertj-core:3.27.7") {
        because("I prefer these assertions over JUnit or Hamcrest matchers")
    }
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(25)
}
