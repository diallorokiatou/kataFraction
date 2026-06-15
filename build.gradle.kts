val jvmVersion = "21"
val kotestVersion = "5.9.1"
val pitestJunit5PluginVersion = "1.2.1"

plugins {
    kotlin("jvm") version "2.0.21"
    id("info.solidsoft.pitest") version "1.15.0"
}

repositories {
    mavenCentral()
}

dependencies {
    implementation(kotlin("stdlib"))

    testImplementation("io.kotest", "kotest-runner-junit5", kotestVersion)
    testImplementation("io.kotest", "kotest-assertions-core", kotestVersion)
    testImplementation("io.kotest", "kotest-framework-datatest", kotestVersion)
    testImplementation("io.kotest", "kotest-property", kotestVersion)
}

repositories {
    mavenCentral()
}

tasks {
    test {
        useJUnitPlatform()
    }
}