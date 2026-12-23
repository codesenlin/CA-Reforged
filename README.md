# 命令助手（CA-Reforged）

[![](https://img.shields.io/badge/powered_by-dsh-4D6BFE?style=flat-square&logo=deepseek&logoColor=white)](https://github.com/deepseek-ai/deepseek-harness)
[![License](https://img.shields.io/github/license/codesenlin/CA-Reforged?style=flat-square&label=license&color=blue)](LICENSE)

命令助手是一款用于辅助玩家输入 Minecraft（基岩版）命令的工具。本仓库把命令助手核心、Android 应用、PEWS 协议库和 Web 工具集中放在一个仓库中维护。

## 项目来源与署名

- **原始命令助手**：由 [ProjectXero（XeroAlpha）](https://github.com/XeroAlpha) 开发
  - 命令助手核心：[XeroAlpha/ca](https://github.com/XeroAlpha/ca)，对应 `ca/`
  - 命令助手 Android：[XeroAlpha/cadroid](https://github.com/XeroAlpha/cadroid)，对应仓库根 Android 工程
  - 构建工具：[XeroAlpha/cabuildtools](https://github.com/XeroAlpha/cabuildtools)，早期对应 `ca/cabuildtools/`，当前构建工具位于 `ca/tools/`
- **CA_Reforged 原始整理**：由 [南鸢晨星 / 胡桃（huangyxHUTAO）](https://github.com/huangyxHUTAO) 将上述项目合并到 [huangyxHUTAO/CA_reforged](https://github.com/huangyxHUTAO/CA_reforged) 维护
- **当前 fork**：[codesenlin/CA_Reforged](https://github.com/codesenlin/CA_Reforged)，以 cadroid 为仓库根，同步更新了 `ca/`、Android 应用并迁入 `pewsserver/`

本项目基于 GPL-3.0 许可证；再次感谢原作者 ProjectXero 提供的开源工具链与数据支持。

## 项目结构

本仓库以 **cadroid Android 工程为项目根**，其他项目作为同级子目录：

| 目录 | 内容 |
| --- | --- |
| `app/`、根 Gradle 文件 | 命令助手 Android 应用：Gradle/Kotlin 工程、Kotlin/JS 运行壳与 CHelper AAR 集成 |
| `tools/` | cabuildtools：CA/Android 构建工具（Node.js），同时保留 bundletool / quickjs 设备测试辅助 |
| `ca/` | 命令助手核心：Kotlin/JS 业务逻辑、Gradle AAR、CHelper 内核与扩展 |
| `pewsserver/` | PEWSServer：Minecraft WebSocket 协议库与事件/命令模型（Kotlin/JVM，单模块 + demo） |
| `web/` | 命令助手 Web 页面与调试工具；`web/public/pages/` 是原 `ca/pages` 官方页面 |
| `docs/` | Android 应用与项目文档 |

各子目录保留原有独立仓库的 README 与构建说明，详细参数以子目录文档为准。

## 构建环境

- JDK 17 及以上（PEWSServer demo / CA AAR 构建使用 JDK 17+）
- Android SDK（`ANDROID_HOME`，含 NDK 30 用于 CHelper）
- Node.js 18+（CA 构建工具与 Kotlin/JS 构建）
- 使用各子仓库自带的 Gradle wrapper。

## 构建入口

### CA 核心

```bash
cd tools
npm install

cd ../ca
npm test
npm run build        # 生成 ca/build/outputs/aar/ca.aar
npm run buildJs      # 生成同步给 cadroid 的 JS 资源（可选）
# 或直接在仓库根：node tools/main.mjs help
```

CA 的 Node 构建工具（原 cabuildtools）位于仓库根的 `tools/`，旧的 `ca/cabuildtools` 与全局 `cabuild` 命令不再使用。

### Android 应用（仓库根）

```bash
./gradlew :app:assembleDebug
./gradlew :app:assembleRelease
./gradlew buildApks  # 从 AAB 生成 build/dist/命令助手.apks
```

根 Gradle 工程内部直接构建全部组件，不再需要手工拷贝 AAR/jar：

```text
:buildCa      构建 CA Kotlin/JS 产物、lazy chunks、脚本资产与 CA AAR
:caaccel      编译 CA 加速库
:chelper      编译 CHelper Android Library
pewsserver    复合构建直接编译 PEWSServer（app 依赖 com.xero.mcpews:PEWSServer:1.0.0）
```

首次使用先安装根 `tools/` 的 Node 依赖：

```bash
cd tools && npm install
```

之后在仓库根执行 `./gradlew :app:assembleDebug` 即可，`preBuild` 会自动触发 `:buildCa`。

### PEWSServer

```bash
cd pewsserver
./gradlew build
./gradlew dist -Ppews.target=both
./gradlew :demo:run
```

产物位于 `pewsserver/PEWSServer/build/libs/`（`-fat` / `-thin` 后缀）。

### CA-Web 与官方页面

`ca/pages` 已迁入 `web/public/pages/`，构建后一起发布到 GitHub Pages：

```text
/            CA-Web（默认页面）
/pages/      命令助手官方页面（web 页面中的「官方入口」）
```

本地构建与预览：

```bash
cd web
npm ci
npm run build
npm run preview
```

推送到 `main` 后，`.github/workflows/pages.yml` 会构建 `web/dist` 并部署到 GitHub Pages；仓库需要在 Settings → Pages 中把 Source 设为 **GitHub Actions**。页面使用相对路径构建，可部署在 `/<仓库名>/` 子路径下。

## 致谢与第三方资源

- **ProjectXero（XeroAlpha）**：原始命令助手（ca / cadroid / cabuildtools）及 [XeroAlpha/caidlist](https://github.com/XeroAlpha/caidlist)（MIT 许可证）的作者，再次感谢其开源工具链与数据支持。
- **命令补全与 ID 翻译数据**
  - ProjectXero：主要来源 [XeroAlpha/caidlist](https://github.com/XeroAlpha/caidlist)，遵循 MIT 许可证。
  - CHelper：0.3.0 起集成 [CHelper-Core](https://github.com/Yancey2023/CHelper-Core) 的命令解析内核与 cpack 资源；早期版本参考过其补全机制与方块状态数据。
- **动画、粒子、声音 ID 及中文译名**：由南鸢晨星独立翻译，原始英文条目取自[中文 Minecraft Wiki](https://zh.minecraft.wiki)，遵循 CC BY-NC-SA 3.0。
- **悬浮窗与系统设置权限兼容**：集成 [czy1121/settingscompat](https://github.com/czy1121/settingscompat)（Apache-2.0）。

## 许可证

本项目遵循 GPL-3.0，详见 [LICENSE](LICENSE)。
