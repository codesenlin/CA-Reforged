# 命令助手构建工具 - 技术文档

## 架构概述

`tools/` 是基于 Node.js 的构建系统（ESM，入口 `tools/main.mjs`），用于编译、打包命令助手、Android AAR 与前端资源。

## 核心组件

### 1. 构建任务系统（`tools/tasks/`）

任务按阶段组织，包括：

- `build/`：Kotlin/JS 产物整理、AAR 打包、资源生成
- `config/`：读取 `ca/config/` 与 `data/` 中的构建配置
- `shell/`：Android shell 资源准备、APK 对齐与签名

### 2. 公共库（`tools/lib/`）

- `lazyAssets.mjs`：懒加载 chunk 清单、产物路径与同步
- `shellconfig.mjs`：探测 Android SDK / JDK / cadroid 路径（`config/workspace.json` 指向 `../cadroid`）
- `clibspawn.mjs`：库产物处理
- `workspace.mjs`：工作区路径解析

### 3. 配置文件

- `ca/config/`：构建配置（`build.json`、`shell.json` 等）
- `ca/data/version.json`：版本号唯一来源
- `config/workspace.json`：`ca` / `cadroid` / `caclib` 相对路径

## 开发注意事项

### 测试

```bash
cd ca
npm install
npm test
```

### 资源同步

Kotlin/JS 产物会写入 `cadroid/app/src/main/assets/`（multi-file：`script.cjs` + `script-stdlib.js` + `split/*.js`）；`buildAar` 只复制这些现成资产，改了 CA 源码后需先执行 JS 构建（如 `npm run buildJs` 或对应的 lazy chunk 构建）。

### Android 11+ 存储适配

- `FileLogger` 使用应用私有目录避权限问题
- 路径：`ctx.getExternalFilesDir(null)`
