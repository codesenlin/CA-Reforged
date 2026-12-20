# PEWSServer

[![](https://img.shields.io/badge/powered_by-dsh-4D6BFE?style=flat-square&logo=deepseek&logoColor=white)](https://github.com/deepseek-ai/deepseek-harness)
[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)

Minecraft（基岩版）WebSocket 服务器  
WebSocket Server for Minecraft (Bedrock Edition)

[简体中文](#简体中文) | [English](#english)

## 简体中文

### 构建

Gradle 多模块 Kotlin/JVM 项目（Kotlin 2.4.21，JVM 目标 8）。

项目结构：

```text
PEWSServer/
├── PEWSServer/                      单模块
│   ├── build.gradle.kts
│   └── src/
│       ├── main/kotlin/com/xero/mcpews/       协议核心（Lite）
│       └── extended/kotlin/com/xero/mcpews/   事件与命令（Extended）
├── demo/                            可运行的 Main 示例
│   ├── build.gradle.kts
│   └── src/main/kotlin/Main.kt
├── gradle/                          wrapper + libs.versions.toml
├── build.gradle.kts                 共享的 JVM 8 / Kotlin / 产物配置
├── settings.gradle.kts
├── gradle.properties
├── .editorconfig
└── README.md
```

Kotlin 源码位于 `src/main/kotlin`，保留 `com.xero.mcpews.*` 包结构。JVM API（包括 `TYPE` 静态字段）仍可从 Java 使用；Kotlin 属性在命名不同时通过 `@SerializedName` 保持相同的 JSON 字段名。

```bash
./gradlew build
./gradlew dist                       # fat jar：Lite 与 Extended
./gradlew distLite                   # 只打 PEWSServerLite-fat.jar
./gradlew distExtended               # 只打 PEWSServer-fat.jar
./gradlew dist -Ppews.target=lite    # 只打 Lite
./gradlew dist -Ppews.target=extended # 只打 Extended
./gradlew dist -Ppews.target=both    # 默认：两者都打
```

产物（都在 `PEWSServer/build/libs/` 下）：

```text
PEWSServerLite-fat.jar      # Lite + 依赖（fat）
PEWSServer-fat.jar          # Extended + Lite + 依赖（fat）
pewsserver-lite-thin.jar    # Lite thin jar
pewsserver-extended-thin.jar # Extended + Lite thin jar（类自包含）
pewsserver-thin.jar         # Extended + Lite thin jar（模块默认 jar）
```

运行示例：

```bash
./gradlew :demo:run
```

依赖完全由 Gradle 管理（`gradle/libs.versions.toml`），不再保留旧的 `libs/*.jar`。

### 用法

1. 引入 `PEWSServerLite-fat.jar`（或 thin 的 `pewsserver-lite-thin.jar` 加 Maven 依赖）。

2. 定义一个监听器工厂，每个 WebSocket 连接都会由它创建一个监听器：
```java
class MyFactory extends MCListenerFactory {
    @Override
    public MCListener create(WebSocket conn) {
        return new MyListener();
    }
}

class MyListener implements MCListener {
    @Override
    public void onCreate(MCClient client) {
        //when finishing connecting
    }

    @Override
    public void onDestroy(MCClient client) {
        //when disconnecting
    }

    @Override
    public void onError(MCClient client, MCError error) {
        //when some error occurs in Minecraft Client
    }
}
```

3. 创建 WebSocket 服务器：
```java
WSServer server = new WSServer(new InetSocketAddress(19131), new MyFactory());
```

4. 启动服务器：
```java
server.start();
```

5. 在 Minecraft 客户端中输入 `/connect your_ip:port` 即可连接。

### 如何监听自定义事件

1. 继承 `com.xero.mcpews.event.Event`。

2. 添加一个 public static 字段保存自定义事件的 `EventType`，并重写 `getType()` 返回它：
```java
public static final EventType TYPE = EventType.registerEventType("CustomEvent", CustomEvent.class);

@Override
public EventType getType() {
    return TYPE;
}
```

3. 如果不想用 Gson 反序列化该事件，可以提供如下签名的 public static 方法：
```java
public static CustomEvent fromJson(JsonElement json, Gson gson) {...}
```
否则 WSServer 在收到对应事件时会使用 `gson.fromJson`。
在 Kotlin 中，把该方法写在 companion object 里并加 `@JvmStatic`（例如 `@JvmStatic fun fromJson(json: JsonElement, gson: Gson): CustomEvent`），并重写 `val type: EventType get() = TYPE`。

4. 最后使用 `registerReceiver(CustomEvent.TYPE, myReceiver)` 订阅自定义事件。

### Android / R8

PEWSServer 的 `Frame`/`EventBody` 通过反射查找 `fromJson`，Gson 也依赖字段名。使用 R8 时请保留该包：

```proguard
-keep class com.xero.mcpews.** { *; }
-keepclassmembers class com.xero.mcpews.** { *; }
```

### 从 PEWS-API 迁移的功能

- `wsencrypt` 握手（`com.microsoft.minecraft.wsencrypt`），同时支持普通 WebSocket
- `CloseWebSocketCommand`、`ListCommand`、`ListDetailCommand`、`TimeSetCommand`、`TimeAddCommand`、`TimeQueryCommand`、`SetBlockCommand`、`SummonCommand`、`TestForBlockCommand`、`ExecuteCommand`
- `ChatFormatCode` 工具类
- 非反射的 `CommandParser`，支持 `/setblock`、`/summon`、`/testforblock`、`/execute`、`/time ...`、`/list`、`/listd`、`/closewebsocket`、`/say`、`/fill`、`/enchant`、`/agent`
- `DebugListener`（适配为 PEWSServer 的每连接 `MCListener`）
- `com.xero.mcpews.mcenum` 中的旧版数据枚举：`BlockType`、`EntityType`、`ItemType`、`DimensionType`、`EnchantType`、`FeatureType`、`GameModeType`、`GameRuleType`（Bedrock ~1.0.4 数据；新版本建议直接传字符串方块名/实体名）

MyAgent 的 Agent 命令支持已由 `AgentCommand` / `AgentCommandEvent` 覆盖；聊天循环、快速附魔和控制台命令属于应用层玩法，不包含在本库中。

### 请求超时

`MCClient` 跟踪未完成的命令，超过 `requestTimeout` 毫秒（默认 60000）没有响应就会移除会话。可用 `requestTimeout`、`setRequestTimeoutTime(millis)` / `getRequestTimeoutTime()` 配置，并用 `pendingCommandCount` 查看待响应数量。

可以通过 `Command.onTimeout(MCCommandTimeoutListener)` 为单条命令挂超时回调（也暴露为 `timeoutListener`）。收到响应或连接关闭时会取消超时。

`MCClient` 还提供 PEWS-API 风格的连接辅助方法：`getSocket()`、`unsubscribeFromAll()`、`closeServerSide()`、`closeClientSide()` 和 `close()`。

### 致谢

- [jocopa3/PEWS-API](https://github.com/jocopa3/PEWS-API)
- [LNSSPsd/MyAgent](https://github.com/LNSSPsd/MyAgent)

## English

### Build

Gradle multi-module Kotlin/JVM project (Kotlin 2.4.21, JVM target 8).

Project layout:

```text
PEWSServer/
├── PEWSServer/                      single module
│   ├── build.gradle.kts
│   └── src/
│       ├── main/kotlin/com/xero/mcpews/       protocol core (Lite)
│       └── extended/kotlin/com/xero/mcpews/   events and commands (Extended)
├── demo/                            runnable Main demo
│   ├── build.gradle.kts
│   └── src/main/kotlin/Main.kt
├── gradle/                          wrapper + libs.versions.toml
├── build.gradle.kts                 shared JVM 8 / Kotlin / distribution config
├── settings.gradle.kts
├── gradle.properties
├── .editorconfig
└── README.md
```

Kotlin sources live under `src/main/kotlin` and keep the `com.xero.mcpews.*` package layout. The JVM API (including the `TYPE` fields) remains usable from Java; Kotlin properties expose the same JSON field names via `@SerializedName` where the property names differ.

```bash
./gradlew build
./gradlew dist                       # fat jars: Lite and Extended
./gradlew distLite                   # fat jar: only PEWSServerLite-fat.jar
./gradlew distExtended               # fat jar: only PEWSServer-fat.jar
./gradlew dist -Ppews.target=lite    # only Lite
./gradlew dist -Ppews.target=extended # only Extended
./gradlew dist -Ppews.target=both    # default: both
```

Outputs (all under `PEWSServer/build/libs/`):

```text
PEWSServerLite-fat.jar      # Lite + dependencies (fat)
PEWSServer-fat.jar          # Extended + Lite + dependencies (fat)
pewsserver-lite-thin.jar    # Lite thin jar
pewsserver-extended-thin.jar # Extended + Lite thin jar (self-contained classes)
pewsserver-thin.jar         # Extended + Lite thin jar (default module jar)
```

Run the demo:

```bash
./gradlew :demo:run
```

Dependencies are fully managed by Gradle (`gradle/libs.versions.toml`); the old `libs/*.jar` files have been removed.

### How to use

1. Import `PEWSServerLite-fat.jar` (or the thin `pewsserver-lite-thin.jar` plus Maven dependencies).

2. Define you listener factory, this factory creates a listener for every WebSocket connection.
```java
class MyFactory extends MCListenerFactory {
    @Override
    public MCListener create(WebSocket conn) {
        return new MyListener();
    }
}

class MyListener implements MCListener {
    @Override
    public void onCreate(MCClient client) {
        //when finishing connecting
    }

    @Override
    public void onDestroy(MCClient client) {
        //when disconnecting
    }

    @Override
    public void onError(MCClient client, MCError error) {
        //when some error occurs in Minecraft Client
    }
}
```

3. Create a WebSocket server:
```java
WSServer server = new WSServer(new InetSocketAddress(19131), new MyFactory());
```

4. Run your server:
```java
server.start();
```

5. Now you can connect to this server by using command '/connect your_ip:port' on your client.

### How to listen to custom Event

1. Extend `com.xero.mcpews.event.Event`.

2. Add a public static field to store the `EventType` of this custom `Event` like this
and override method `getType()`, making it return the `EventType` field before.
```java
public static final EventType TYPE = EventType.registerEventType("CustomEvent", CustomEvent.class);

@Override
public EventType getType() {
    return TYPE;
}
```

3. If you do not want to use Gson to serialize this type of event, you should add a public static
method with the following name and signature:
```java
public static CustomEvent fromJson(JsonElement json, Gson gson) {...}
```
otherwise, WSServer will use `gson.fromJson` to serialize it when receiving event with the specific name.
In Kotlin, declare that method in a companion object with `@JvmStatic` (for example `@JvmStatic fun fromJson(json: JsonElement, gson: Gson): CustomEvent`), and override `val type: EventType get() = TYPE`.

4. Finally, you can use `registerReceiver(CustomEvent.TYPE, myReceiver)` to subscribe the custom event.

### Android / R8

PEWSServer's `Frame`/`EventBody` resolve `fromJson` reflectively and Gson relies on field names. When consuming the jar with R8 enabled, keep the package:

```proguard
-keep class com.xero.mcpews.** { *; }
-keepclassmembers class com.xero.mcpews.** { *; }
```

### Migrated from PEWS-API

- `wsencrypt` handshake (`com.microsoft.minecraft.wsencrypt`), alongside plain WebSocket
- `CloseWebSocketCommand`, `ListCommand`, `ListDetailCommand`, `TimeSetCommand`, `TimeAddCommand`, `TimeQueryCommand`, `SetBlockCommand`, `SummonCommand`, `TestForBlockCommand`, `ExecuteCommand`
- `ChatFormatCode` utility
- Non-reflective `CommandParser` for `/setblock`, `/summon`, `/testforblock`, `/execute`, `/time ...`, `/list`, `/listd`, `/closewebsocket`, `/say`, `/fill`, `/enchant`, `/agent`
- `DebugListener` (adapted to PEWSServer per-connection `MCListener`)
- Legacy data enums in `com.xero.mcpews.mcenum`: `BlockType`, `EntityType`, `ItemType`, `DimensionType`, `EnchantType`, `FeatureType`, `GameModeType`, `GameRuleType` (Bedrock ~1.0.4 data; string block/entity names are recommended for newer versions)

MyAgent's agent command support is already covered by `AgentCommand` / `AgentCommandEvent`; its chat loops, fast enchant and controller commands are application behavior and remain outside the library.

### Request timeout

`MCClient` tracks pending commands and drops sessions that receive no response after
`requestTimeout` milliseconds (default 60000). Configure with `requestTimeout`,
`setRequestTimeoutTime(millis)` / `getRequestTimeoutTime()`, and inspect
`pendingCommandCount`. Attach a per-command callback with `Command.onTimeout(MCCommandTimeoutListener)`
(also exposed as `timeoutListener`). Timeouts are cancelled on response and on connection close.

`MCClient` also exposes PEWS-API-style connection helpers: `getSocket()`,
`unsubscribeFromAll()`, `closeServerSide()`, `closeClientSide()` and `close()`.

### Thanks

- [jocopa3/PEWS-API](https://github.com/jocopa3/PEWS-API)
- [LNSSPsd/MyAgent](https://github.com/LNSSPsd/MyAgent)
