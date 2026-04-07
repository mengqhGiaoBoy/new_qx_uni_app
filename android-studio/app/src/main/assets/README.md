# uni-app 离线打包资源目录

## 重要说明

这个目录需要放置 uni-app 的离线打包资源。

### 获取资源方式

1. 在 **HBuilderX** 中打开项目
2. 在项目上 **右键**
3. 选择 **发行** → **原生App-本地打包** → **生成本地打包App资源**
4. 等待生成完成，会在 `unpackage/dist/build/app-android` 目录生成资源
5. 将生成的文件复制到 `app/src/main/assets/` 目录

### 需要的文件结构

```
assets/
├── apps/                          # uni-app 应用资源
│   └── __UNI__XXXXXXXX/           # 你的 AppID
│       ├── app.js                 # 应用主 JS
│       ├── app-config.json        # 应用配置
│       ├── pages.json             # 页面配置
│       └── www/                   # H5 资源
│           ├── index.html
│           ├── css/
│           ├── js/
│           └── static/
├── data/                          # uni-app 数据目录
│   └── dcloud_app_compatibility_types/
│       └── app.keystore           # 打包密钥
├── debug/                         # 调试相关
├── nativePlugins/                  # 原生插件
│   └── your-plugin-name/
│       ├── AndroidManifest.xml
│       └── libs/
└── uni-jsb/                       # uni-jsb 相关
```

### 下载 uni-app SDK

从 DCloud 官网下载 uni-app 离线打包 SDK：
https://nativesupport.dcloud.net.cn/AppDocs/SDKDownload

SDK 包含:
- uniapp-v8-release.aar
- common.aar
- 各种原生组件
