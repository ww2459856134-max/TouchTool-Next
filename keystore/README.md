# 签名文件

## debug.keystore

Android 调试专用签名（**不是正式发布用的密钥**），用于让自行构建的 debug 包能覆盖安装到已装的调试版上。

| 项 | 值 |
|---|---|
| 别名 alias | `androiddebugkey` |
| 密钥库密码 | `android` |
| 密钥密码 | `android` |
| 类型 | PKCS12 |
| SHA-256 | `8B:D4:79:64:A0:BC:24:31:E1:28:28:3A:F5:2B:A4:17:E1:CB:F8:8A:7D:C4:7C:2C:A4:ED:7C:72:86:D7:7C:30` |

用法（`app/build.gradle.kts`）：

```kotlin
signingConfigs {
    create("debug") {
        storeFile = file("../keystore/debug.keystore")
        storePassword = "android"
        keyAlias = "androiddebugkey"
        keyPassword = "android"
    }
}
```

## 警告

- 这个文件是公开的调试密钥，**任何人都可以用它签名 APK**，因此不要用它发布正式版本。
- **正式发布用的 keystore 绝对不要提交到公开仓库**：拿到它的人可以签出系统认为是"官方更新"的安装包。
  正式密钥请离线保存，或放进私有仓库 / CI 的 Secrets（`KEYSTORE_BASE64`、`KEYSTORE_PASSWORD`、`KEY_ALIAS`、`KEY_PASSWORD`）。
