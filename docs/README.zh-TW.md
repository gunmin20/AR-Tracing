<div align="center">

<img src="../app/src/main/ic_launcher-playstore.png" width="112" alt="AR Tracing">

# AR Tracing

**在紙上描繪，讓手機成為你的繪畫助手。**

一款 Android 繪畫輔助應用程式，可在即時相機畫面上疊加可移動的半透明參考影像。

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](../README.md#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](../README.md#development)
[![Release](https://img.shields.io/github/v/release/gunmin20/AR-Tracing?style=flat-square)](https://github.com/gunmin20/AR-Tracing/releases/latest)

[English](../README.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · **繁體中文** · [日本語](README.ja.md) · [Español](README.es.md) · [Français](README.fr.md) · [Deutsch](README.de.md)

**[下載 APK](https://github.com/gunmin20/AR-Tracing/releases/latest)** · [回報問題](https://github.com/gunmin20/AR-Tracing/issues)

</div>

## `main` 中的 v1.1.0（尚未發布）

開啟 **≡ → 語言**，從 8 種語言中選擇一種。選擇 **跟隨系統** 時，若不支援系統語言，應用程式會使用英文。

應用程式會儲存語言、透明度、鎖定與十字線設定。啟用的選項會顯示勾選標記。控制項會避開狀態列與導覽列。

## 什麼是 AR Tracing？

將手機固定於紙張上方，選擇參考影像，透過相機畫面輔助描繪。這是相機疊圖工具，而非投影機或空間追蹤 AR 系統。

## 功能

- 後置相機即時預覽
- 疊加裝置中的影像
- 單指移動、雙指縮放與旋轉
- 透明度調整
- 匯入影像自動適配並置中
- 鎖定影像操作
- 切換置中十字輔助線

## 快速開始

> **v1.0.0** · 이미지 선택 · 잠금 · 십자선
>
> **選擇圖片** · **鎖定** · **十字線**

1. 固定手機，使後置相機朝向紙張。
2. 點選 이미지 선택（選擇影像），匯入參考圖。
3. 單指移動，雙指縮放與旋轉。
4. 調整透明度滑桿。
5. 在右上角選單啟用 잠금（鎖定），視需要切換 십자선（十字線）。

鎖定僅限制影像手勢。移動手機或紙張後需重新對齊。

## 安裝與需求

需要 Android 7.0（API 24）以上、後置相機及相機權限。建議使用穩固支架。

從最新版本的 Assets 下載 APK，安裝並授予相機權限。必要時允許從該來源安裝應用程式。可用 SHA256SUMS.txt 驗證檔案。若舊開發版簽章不同，可能需要解除安裝舊版，這會刪除本機資料。

[下載 APK](https://github.com/gunmin20/AR-Tracing/releases/latest)

## 運作原理與限制

使用 CameraX 預覽、ImageView 與 Matrix 顯示影像。影像不會自動錨定於紙張。不支援拍照、匯出繪畫或自動擷取輪廓。重新啟動應用程式或旋轉螢幕可能會重設參考圖及其位置。

## 開發

採用 Kotlin、Android Views（XML）與 CameraX。使用 Android Studio 開啟專案並同步 Gradle。

```bash
git clone https://github.com/gunmin20/AR-Tracing.git
cd AR-Tracing
```

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

`app/build/outputs/apk/debug/app-debug.apk`

[DEVELOPMENT.md](DEVELOPMENT.md) · [RELEASING.md](RELEASING.md) · [CHANGELOG.md](../CHANGELOG.md)

## 隱私與驗證

相機權限用於預覽。應用程式不要求網路權限，也不會上傳選取的照片；本機影像可離線使用。v1.0.0 發行 APK 已通過建置及簽章驗證，但尚無該發行檔的實機測試紀錄。回報問題時請提供裝置型號、Android 版本、應用程式版本及重現步驟。

[回報問題](https://github.com/gunmin20/AR-Tracing/issues)

## 授權

尚未指定開放原始碼授權。公開原始碼不代表已授權重複使用或重新散布。
