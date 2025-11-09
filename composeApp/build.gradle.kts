import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    id("mycmpapp.android.application")
    id("mycmpapp.kotlin.multiplatform")
    id("mycmpapp.compose")
    id("mycmpapp.buildkonfig")
    kotlin("plugin.serialization") version "2.0.0"
    id("com.google.gms.google-services") version "4.4.4"
}

android {
    namespace = "com.faisal.bookpedia"
    defaultConfig {
        applicationId = "com.faisal.bookpedia"
        versionCode = 1
        versionName = "1.0"
    }
}

kotlin {

    androidTarget {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }


    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "ComposeApp"
            isStatic = true
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(compose.preview)
        }

        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.materialIconsExtended)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
        }

        iosMain.dependencies {
            // iOS-specific dependencies here
        }
    }
}
