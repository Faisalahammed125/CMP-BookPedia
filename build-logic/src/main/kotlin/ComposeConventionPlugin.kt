import org.gradle.api.Plugin
import org.gradle.api.Project

class ComposeConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        // Apply JetBrains Compose Multiplatform plugin
        target.pluginManager.apply("org.jetbrains.compose")

        // Since Kotlin 2.0.0, Compose Multiplatform requires the Kotlin compiler plugin to be applied as well
        // See: https://www.jetbrains.com/help/kotlin-multiplatform-dev/compose-compiler.html#migrating-a-compose-multiplatform-project
        target.pluginManager.apply("org.jetbrains.kotlin.plugin.compose")

        // Optionally, you can add more compose settings here in the future.
    }
}