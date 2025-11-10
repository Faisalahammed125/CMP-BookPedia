import com.codingfeline.buildkonfig.gradle.BuildKonfigExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import java.io.FileInputStream
import java.util.Properties
import com.codingfeline.buildkonfig.compiler.FieldSpec.Type.STRING

class BuildConfigConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {

        with(target) {
            pluginManager.apply("com.codingfeline.buildkonfig")
            val localProperties = Properties()
            val localPropertiesFile = rootProject.file("local.properties")
            if (localPropertiesFile.exists()) {
                localProperties.load(FileInputStream(localPropertiesFile))
            }

            extensions.configure<BuildKonfigExtension> {
                packageName = "com.faisal.bookpedia"

                defaultConfigs {
                    buildConfigField(
                        STRING,
                        "BASE_URL",
                        localProperties.getProperty("book.base.url", "")
                    )
                    buildConfigField(
                        STRING,
                        "API_KEY",
                        localProperties.getProperty("book.api.key", "")
                    )
                }

            }
        }
    }


}