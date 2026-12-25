# AI构图（AI Composition）

Android 原生 AI 摄影构图助手。

## 当前工程状态

第一阶段工程骨架包含：
- Jetpack Compose 深色界面与首页
- CameraX 实时预览与摄像头权限请求
- Android Photo Picker 相册选择
- 相册选择结果展示与图片尺寸读取
- 拍摄、相册、记录、设置导航入口

尚未实现：
- 实际 AI 主体检测与构图评分
- 本地 LiteRT 模型与云端视觉模型 API
- CameraX 实时帧分析与构图叠加
- 裁剪编辑、历史记录持久化和照片导出

## 环境

- Android Studio
- JDK 17
- Android SDK 35
- Gradle 8.11.1
- Android 8.0（API 26）及以上

使用 Android Studio 打开项目，等待 Gradle Sync，再运行 app。相册导入使用系统 Photo Picker，不需要申请读取整个相册的权限。

包名：com.aicomposition

## 后续开发

1. 完善照片解码、预览与 EXIF 方向处理
2. 接入统一视觉分析接口
3. 实现本地构图算法与视觉模型
4. 接入可配置云端多模态 AI
5. 增加实时帧分析、叠加层与照片编辑
