<div align="center">

<img src="../app/src/main/ic_launcher-playstore.png" width="112" alt="AR Tracing">

# AR Tracing

**在纸上描画，让手机成为你的绘画助手。**

一款 Android 绘画辅助应用，可在实时相机画面上叠加可移动的半透明参考图像。

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](../README.md#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](../README.md#development)
[![Release](https://img.shields.io/github/v/release/gunmin20/AR-Tracing?style=flat-square)](https://github.com/gunmin20/AR-Tracing/releases/latest)

[English](../README.md) · [한국어](README.ko.md) · **简体中文** · [繁體中文](README.zh-TW.md) · [日本語](README.ja.md) · [Español](README.es.md) · [Français](README.fr.md) · [Deutsch](README.de.md)

**[下载 APK](https://github.com/gunmin20/AR-Tracing/releases/latest)** · [报告问题](https://github.com/gunmin20/AR-Tracing/issues)

</div>

## `main` 中的 v1.1.0（尚未发布）

打开 **≡ → 语言**，从 8 种语言中选择一种。选择 **跟随系统** 时，如果不支持系统语言，应用会使用英语。

应用会保存语言、透明度、锁定和十字线设置。已启用的选项会显示勾选标记。控件会避开系统状态栏和导航栏。

## 什么是 AR Tracing？

将手机固定在纸张上方，选择参考图像，通过相机画面辅助描画。这是相机叠加工具，而非投影仪或空间追踪 AR 系统。

## 功能

- 后置相机实时预览
- 叠加设备中的图像
- 单指移动、双指缩放和旋转
- 透明度调节
- 导入图像自动适配并居中
- 锁定图像操作
- 切换居中十字辅助线

## 快速开始

> **v1.0.0** · 이미지 선택 · 잠금 · 십자선
>
> **选择图片** · **锁定** · **十字线**

1. 固定手机，使后置相机朝向纸张。
2. 点击 이미지 선택（选择图像），导入参考图。
3. 单指移动，双指缩放和旋转。
4. 调节透明度滑块。
5. 在右上角菜单启用 잠금（锁定），按需切换 십자선（十字线）。

锁定仅限制图像手势。移动手机或纸张后需要重新对齐。

## 安装与要求

需要 Android 7.0（API 24）或更高版本、后置相机和相机权限。建议使用稳定支架。

在最新版本的 Assets 中下载 APK，安装并授予相机权限。必要时允许来自该来源的应用安装。可使用 SHA256SUMS.txt 验证文件。若旧开发版签名不同，可能需要卸载旧版，这会删除本地数据。

[下载 APK](https://github.com/gunmin20/AR-Tracing/releases/latest)

## 工作原理与限制

使用 CameraX 预览、ImageView 和 Matrix 显示图像。图像不会自动锚定在纸上。不支持拍照、导出绘画或自动提取轮廓。重启应用或旋转屏幕可能会重置参考图及其位置。

## 开发

采用 Kotlin、Android Views（XML）和 CameraX。使用 Android Studio 打开项目并同步 Gradle。

```bash
git clone https://github.com/gunmin20/AR-Tracing.git
cd AR-Tracing
```

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

`app/build/outputs/apk/debug/app-debug.apk`

[DEVELOPMENT.md](DEVELOPMENT.md) · [RELEASING.md](RELEASING.md) · [CHANGELOG.md](../CHANGELOG.md)

## 隐私与验证

相机权限用于预览。应用不请求互联网权限，也不上传所选照片；本地图像可离线使用。v1.0.0 发布 APK 已通过构建及签名验证，但尚无该发布包的真机测试记录。报告问题时请提供设备型号、Android 版本、应用版本和复现步骤。

[报告问题](https://github.com/gunmin20/AR-Tracing/issues)

## 许可证

尚未指定开源许可证。公开源代码不代表已授权复用或再分发。
