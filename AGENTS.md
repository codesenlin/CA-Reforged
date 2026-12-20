# CA-Reforged 开发说明

本仓库以 **cadroid Android 项目为根**：

- 根目录：Android/Gradle 工程（`app/`、`build.gradle.kts`、`settings.gradle.kts`、`gradle/`）
- `ca/`：命令助手核心（Kotlin/JS + Gradle AAR + `tools` Node 构建工具）
- `pewsserver/`：PEWSServer Kotlin/JVM 单模块 + demo
- `ca-web/`：命令助手网页版（Vite + Lit）
- `docs/`：仓库文档；`ca/AGENTS.md` 保留了 CA 构建工具说明

常用入口：

```bash
# 首次安装 Node 构建工具依赖
cd tools && npm install && cd ..

# Android 应用（仓库根）：自动编译 CA + CAAccel + CHelper + PEWS-Server
./gradlew :app:assembleDebug
./gradlew buildApks

# CA 核心
cd ca && npm install && npm test && npm run build

# PEWSServer
cd pewsserver && ./gradlew build dist
```

仓库根的 `config/workspace.json` 统一描述 `ca`、`cadroid`、`caclib` 与 `pewsserver` 路径；根 Gradle 通过 `:buildCa`、`:caaccel`、`:chelper` 和 `includeBuild("pewsserver")` 直接构建全部组件。
