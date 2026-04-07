# uni-app 离线打包 Android 配置

## 目录结构

```
android-studio/
├── app/
│   ├── build.gradle              # App 依赖配置
│   ├── proguard-rules.pro        # 混淆规则
│   ├── libs/                     # 本地 .jar/.aar 文件
│   └── src/main/
│       ├── AndroidManifest.xml   # 应用配置
│       ├── java/                  # Java/Kotlin 源码
│       └── res/                   # 资源文件
├── build.gradle                   # 项目级构建配置
├── settings.gradle                # 项目设置
├── gradle.properties              # Gradle 属性
└── gradle/wrapper/               # Gradle Wrapper
```

## 配置步骤

### 1. 下载 uni-app SDK

从 HBuilderX 官网下载 uni-app 离线打包 SDK，解压到项目根目录。

### 2. 修改配置

#### build.gradle - 修改 AppID
```groovy
APP_ID=__UNI__XXXXXXXX  // 替换为你的 AppID
```

#### AndroidManifest.xml
- 替换包名 `package="io.dcloud.uniapp"`
- 替换微信 AppID `wxdemo`
- 替换 WXEntryActivity 的 `taskAffinity`

#### WXEntryActivity.java / WXPayEntryActivity.java
```java
// 替换为你的微信 AppID
api = WXAPIFactory.createWXAPI(this, "替换为你的微信AppID");
```

### 3. 添加应用资源

1. 复制 uni-app SDK 中的以下目录到 `app/src/main/`:
   - `assets/` (应用资源)
   - `libs/` (原生库)
   - `res/` (资源文件)
   - `AndroidManifest.xml` (覆盖)

2. 在 Android Studio 中导入项目

### 4. 修改 manifest.json

确保 `app-plus` 配置正确，特别是 `distribute.android` 部分。

### 5. 生成 App 资源

在 HBuilderX 中：
1. 项目上右键 → **发行** → **原生App-本地打包** → **生成本地打包App资源**
2. 将生成的 `__UNI__XXXXXXXX.apk` 资源包放入 `android-studio/app/src/main/assets/apps/` 目录

### 6. 编译运行

```bash
cd android-studio
./gradlew assembleRelease  # 发布版
./gradlew assembleDebug    # 调试版
```

## 注意事项

- 确保 Android Studio 已安装且配置正确
- Gradle 版本需要与 AGP 版本兼容
- 微信支付需要申请微信开放平台账号并配置应用签名
- 支付宝需要申请支付宝开放平台账号
