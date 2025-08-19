@file:OptIn(ExperimentalWasmDsl::class)

import org.gradle.kotlin.dsl.version
import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl

plugins {
    kotlin("multiplatform") version "2.2.0"
    kotlin("plugin.serialization") version "2.2.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)

    wasmJs {
        nodejs()
        binaries.executable()
    }

    val ktor = "3.2.3"
    sourceSets {
        wasmJsMain.dependencies {
             implementation("io.ktor:ktor-server-cio:$ktor")
             implementation("io.ktor:ktor-server-core:$ktor")
            implementation("io.ktor:ktor-server-content-negotiation:$ktor")
            implementation("io.ktor:ktor-serialization-kotlinx-json:$ktor")
        }
    }
}