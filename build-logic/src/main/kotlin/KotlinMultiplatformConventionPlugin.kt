import com.example.build_logic.libs
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

class KotlinMultiplatformConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.multiplatform")
            extensions.configure<KotlinMultiplatformExtension> {
                androidTarget()
                iosArm64()
                iosSimulatorArm64()

                sourceSets.apply {

                    getByName("commonMain") {

                        dependencies {
                            implementation(libs.findLibrary("androidx-lifecycle-viewmodelCompose").get())
                            implementation(libs.findLibrary("androidx-lifecycle-runtimeCompose").get())
                            implementation(libs.findLibrary("jetbrains-compose-navigation").get())
                            implementation(libs.findLibrary("androidx-core-splashscreen").get())
                            implementation(libs.findLibrary("koin-compose").get())
                            implementation(libs.findLibrary("koin-compose-viewmodel").get())
                            implementation(libs.findLibrary("koin-core").get())
                            implementation(libs.findLibrary("kotlinx-serialization-json").get())
                            //implementation("")
                            implementation("io.github.mirzemehdi:kmpnotifier:1.6.0")

                            implementation(libs.findBundle("ktor").get())
                            implementation(libs.findBundle("coil").get())
                        }
                    }

                    getByName("androidMain") {
                        dependencies {
                            implementation(libs.findLibrary("androidx-activity-compose").get())
                            implementation(libs.findLibrary("koin-android").get())
                            implementation(libs.findLibrary("koin-androidx-compose").get())
                            implementation(libs.findLibrary("ktor-client-okhttp").get())
                        }
                    }

                    // Create iosMain source set
                    val iosMain = create("iosMain") {
                        dependsOn(getByName("commonMain"))
                        dependencies {
                            implementation(libs.findLibrary("ktor-client-darwin").get())
                        }
                    }

                    // Connect iOS targets to iosMain
                    getByName("iosArm64Main") {
                        dependsOn(iosMain)
                    }

                    getByName("iosSimulatorArm64Main") {
                        dependsOn(iosMain)
                    }
                }

            }
        }
    }
}