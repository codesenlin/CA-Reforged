import org.gradle.api.plugins.JavaPluginExtension
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    base
    id("org.jetbrains.kotlin.jvm") apply false
}

subprojects {
    group = "com.xero.mcpews"
    version = "1.0.0"

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release.set(8)
    }

    plugins.withId("java") {
        extensions.configure<JavaPluginExtension> {
            sourceCompatibility = JavaVersion.VERSION_1_8
            targetCompatibility = JavaVersion.VERSION_1_8
        }
    }

    tasks.withType<KotlinCompile>().configureEach {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_1_8)
        }
    }
}

val target = providers.gradleProperty("pews.target").orElse("both").get().lowercase()

tasks.register("distLite") {
    group = "distribution"
    description = "Build only the Lite fat jar (PEWSServerLite-fat.jar)"
    dependsOn(":PEWSServer:fatLiteJar")
}

tasks.register("distExtended") {
    group = "distribution"
    description = "Build only the Extended fat jar (PEWSServer-fat.jar)"
    dependsOn(":PEWSServer:fatExtendedJar")
}

tasks.register("dist") {
    group = "distribution"
    description = "Build Lite/Extended distribution jars (use -Ppews.target=lite|extended|both)"
    when (target) {
        "lite" -> dependsOn("distLite")
        "extended", "ext" -> dependsOn("distExtended")
        "both" -> dependsOn("distLite", "distExtended")
        else -> throw GradleException("Unknown -Ppews.target=$target (expected lite|extended|both)")
    }
}
