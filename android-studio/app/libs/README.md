# 本地库文件

将 .jar 和 .aar 文件放置在此目录。

## 已配置依赖 (会自动下载)

如果使用云端仓库依赖，不需要手动添加。

## 本地 AAR 文件

如果需要使用本地 AAR：
1. 将 .aar 文件复制到此目录
2. 在 build.gradle 中添加:
```groovy
implementation fileTree(dir: 'libs', include: ['*.aar'])
```
