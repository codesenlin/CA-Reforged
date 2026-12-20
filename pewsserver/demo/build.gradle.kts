plugins {
    application
    id("org.jetbrains.kotlin.jvm")
}

dependencies {
    implementation(project(mapOf("path" to ":PEWSServer", "configuration" to "extendedElements")))
    implementation(libs.gson)
    implementation(libs.java.websocket)
}

application {
    mainClass.set("Main")
}
