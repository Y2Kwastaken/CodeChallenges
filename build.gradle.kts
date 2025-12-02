plugins {
    kotlin("jvm") version "2.2.21"
}

group = "sh.miles.aoc"
version = "1.0.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://central.sonatype.com/repository/maven-snapshots")
}

dependencies {
    implementation("org.jgrapht:jgrapht-core:1.5.3-SNAPSHOT")
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(21)
}
