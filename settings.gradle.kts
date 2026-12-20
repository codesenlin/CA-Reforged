plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

include(":app")

// CA 的扩展直接作为 Gradle 子工程编译，不再依赖预编译 AAR/jar。
include(":caaccel")
project(":caaccel").projectDir = file("ca/extensions/CAAccel")

include(":chelper")
project(":chelper").projectDir = file("ca/extensions/CHelper/Compose")

// PEWS-Server 用复合构建直接编译，:PEWSServer 的坐标由 root build.gradle.kts 设置。
includeBuild("pewsserver") {
    dependencySubstitution {
        substitute(module("com.xero.mcpews:PEWSServer")).using(project(":PEWSServer"))
    }
}
