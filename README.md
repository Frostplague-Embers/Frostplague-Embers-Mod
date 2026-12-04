# Frostplague Embers

Minecraft Java 版 **NeoForge 26.3** 模组工程，基于 **AnvilLib（铁砧库）** 与 **Ageratum（藿香）** 构建。

## 环境与依赖版本

| 组件 | 版本 |
| --- | --- |
| Java | 25 |
| Minecraft | 26.3 |
| NeoForge | 26.3.0.119 |
| AnvilLib（铁砧库） | 2.0.1+snapshot.717 |
| Ageratum（藿香） | 1.0.0 |

## 目录结构

```text
Frostplague-Embers-Mod/
├─ .github/
│  ├─ ISSUE_TEMPLATE/     # Bug 反馈、功能请求与 TODO 模板
│  └─ workflows/          # CI、PR 检查与 Checkstyle 工作流
├─ gradle/
│  ├─ libs.versions.toml  # 依赖与插件版本目录
│  ├─ scripts/            # 模块化 Gradle 构建脚本
│  └─ wrapper/            # Gradle Wrapper
├─ src/main/
│  ├─ java/dev/dubhe/frostplague_embers/
│  └─ resources/
├─ build.gradle
├─ dependencies.gradle
├─ gradle.properties
├─ settings.gradle
└─ style.xml              # Checkstyle 规范配置
```

## 常用命令

构建模组 JAR 与源码 JAR：

```powershell
.\gradlew.bat build
```

运行客户端 / 服务端 / 数据生成：

```powershell
.\gradlew.bat runClient
.\gradlew.bat runServer
.\gradlew.bat runData
```

## 许可证

- 代码遵循 [LGPL-3.0](LICENSE)。
- 资产文件遵循 [ASSETS_LICENSE](ASSETS_LICENSE)（All rights reserved unless explicitly stated.）。
