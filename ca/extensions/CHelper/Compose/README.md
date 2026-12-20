# CHelper Android AAR

独立 Android Library 工程，包含 CHelper 的 Kotlin 绑定和五个 ABI 的
`libCHelperAndroid.so`。

```bash
./gradlew assembleRelease
```

产物：

```text
build/outputs/aar/chelper-aar-release.aar
```

手动放到 cadroid：

```bash
cp build/outputs/aar/chelper-aar-release.aar \
   /path/to/cadroid/app/libs/chelper-core.aar
```

cadroid 检测 `app/libs/chelper-core.aar`：存在则集成，缺失则使用
CA-Reforged 根构建直接依赖 `:chelper` 子工程（`BuildConfig.CHELPER_ENABLED=true`），不再使用 stub。

原生库由 `extensions/CHelper/Core` 使用 NDK 30 构建，四个 ABI 统一
16 KB 段对齐。
