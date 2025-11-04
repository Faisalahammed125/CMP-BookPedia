// build-logic/build.gradle.kts (FIXED - No libs reference)
plugins {
    // This tells Gradle: "I’ll write my own Gradle plugins using Kotlin code"
    `kotlin-dsl`
}

repositories {
    // These are the places where Gradle will look for plugins or dependencies
    gradlePluginPortal()
    google()
    mavenCentral()
}

dependencies {
    // this are important the convention plugins
    // need these dependencies to access the plugin classes and APIs.
    compileOnly(libs.android.gradlePlugin)          // For Android Gradle plugin
    compileOnly(libs.kotlin.gradlePlugin)           // For Kotlin Multiplatform support
    compileOnly(libs.compose.gradlePlugin)          // For Compose Multiplatform
    compileOnly(libs.buildkonfig.gradlePlugin)      // For Build Config
    compileOnly("com.codingfeline.buildkonfig:buildkonfig-compiler:0.15.2")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.5.1")
}


// Register your own custom plugins
gradlePlugin {
    plugins {
        // Plugin #1: Handles KMP setup
        register("kotlinMultiplatformConvention") {
            id = "mycmpapp.kotlin.multiplatform" // You’ll use this ID in your modules
            implementationClass = "KotlinMultiplatformConventionPlugin"
        }

        // Plugin #2: Handles Android app setup
        register("androidApplicationConvention") {
            id = "mycmpapp.android.application"
            implementationClass = "AndroidConventionPlugin"
        }

        // Plugin #3: Handles Compose setup
        register("composeConvention") {
            id = "mycmpapp.compose"
            implementationClass = "ComposeConventionPlugin"
        }

        register("buildConfigConvention") {
            id = "mycmpapp.buildkonfig"
            implementationClass = "BuildConfigConventionPlugin"
        }
    }
}
