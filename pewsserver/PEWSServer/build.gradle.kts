import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    `java-library`
    id("org.jetbrains.kotlin.jvm")
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_1_8)
    }
}

val extended = sourceSets.create("extended") {
    kotlin.srcDir("src/extended/kotlin")
    compileClasspath += sourceSets.main.get().output
    runtimeClasspath += sourceSets.main.get().output
}

configurations["extendedImplementation"].extendsFrom(configurations["implementation"])
configurations["extendedRuntimeOnly"].extendsFrom(configurations["runtimeOnly"])

dependencies {
    api(libs.gson)
    api(libs.java.websocket)
}

tasks.jar {
    archiveFileName.set("pewsserver-thin.jar")
    dependsOn(extended.classesTaskName)
    from(sourceSets.main.get().output)
    from(extended.output)
}

tasks.register<Jar>("liteJar") {
    group = "build"
    description = "Thin Lite jar (protocol core only)"
    archiveFileName.set("pewsserver-lite-thin.jar")
    from(sourceSets.main.get().output)
}

tasks.register<Jar>("extendedJar") {
    group = "build"
    description = "Thin Extended jar (Lite + events/commands)"
    archiveFileName.set("pewsserver-extended-thin.jar")
    dependsOn(extended.classesTaskName)
    from(sourceSets.main.get().output)
    from(extended.output)
}

tasks.register<Jar>("fatLiteJar") {
    group = "build"
    description = "Bundle Lite with its runtime dependencies"
    archiveFileName.set("PEWSServerLite-fat.jar")
    from(sourceSets.main.get().output)
    dependsOn(configurations.runtimeClasspath)
    from({
        configurations.runtimeClasspath.get()
            .filter { it.name.endsWith(".jar") }
            .map { zipTree(it) }
    })
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

  val extendedElements = configurations.create("extendedElements") {
    isCanBeConsumed = true
    isCanBeResolved = false
    attributes {
        attribute(Usage.USAGE_ATTRIBUTE, objects.named(Usage.JAVA_RUNTIME))
        attribute(Category.CATEGORY_ATTRIBUTE, objects.named(Category.LIBRARY))
        attribute(LibraryElements.LIBRARY_ELEMENTS_ATTRIBUTE, objects.named(LibraryElements.JAR))
    }
}

artifacts {
    add("extendedElements", tasks.named("extendedJar"))
}

tasks.register<Jar>("fatExtendedJar") {
    group = "build"
    description = "Bundle Lite + Extended with runtime dependencies"
    archiveFileName.set("PEWSServer-fat.jar")
    dependsOn(extended.classesTaskName)
    from(sourceSets.main.get().output)
    from(extended.output)
    dependsOn(configurations.runtimeClasspath)
    from({
        configurations.runtimeClasspath.get()
            .filter { it.name.endsWith(".jar") }
            .map { zipTree(it) }
    })
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

tasks.named("assemble") {
    dependsOn("liteJar", "extendedJar")
}
