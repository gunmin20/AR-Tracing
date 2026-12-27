<div align="center">

<img src="app/src/main/ic_launcher-playstore.png" width="112" alt="AR Tracing app icon">

# AR Tracing

**Trace on paper. Use your phone as a guide.**

An Android drawing reference tool that places a movable, semi-transparent image over a live camera preview.

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](#development)
[![Release](https://img.shields.io/github/v/release/gunmin20/AR-Tracing?style=flat-square)](https://github.com/gunmin20/AR-Tracing/releases/latest)
[![License](https://img.shields.io/badge/license-not%20specified-lightgrey?style=flat-square)](#license)

**English** · [한국어](docs/README.ko.md) · [简体中文](docs/README.zh-CN.md) · [繁體中文](docs/README.zh-TW.md) · [日本語](docs/README.ja.md) · [Español](docs/README.es.md) · [Français](docs/README.fr.md) · [Deutsch](docs/README.de.md)

**[Download APK](https://github.com/gunmin20/AR-Tracing/releases/latest)** · **[Report an issue](https://github.com/gunmin20/AR-Tracing/issues)**

</div>

## v1.1.0 on `main` (unreleased)

Open **≡ → Language** to choose one of eight languages. **System default** follows your device, with English as the fallback.

The app remembers language, opacity, lock and crosshair settings. Check marks show active options. Controls stay clear of system bars.

## What is AR Tracing?

AR Tracing is a simple Android app built for drawing practice with **real paper**. Place your phone above the paper, choose a reference image, and use the live camera view to align the image with what you are drawing.

Unlike a screen-under-paper lightbox, the reference stays on your phone's display. It is a **camera overlay**, not a projector or an environment-tracking AR system.

## Features

| Feature | Description |
| --- | --- |
| Live camera preview | View your paper through the phone's rear camera. |
| Image overlay | Select an image stored on your device and display it over the preview. |
| Move, zoom and rotate | Drag with one finger; use two fingers to scale and rotate. |
| Opacity control | Adjust how clearly the reference appears over the camera feed. |
| Centered import | Newly selected images start fitted and centered on the display. |
| Lock | Prevent accidental image movement and transformation while drawing. |
| Crosshair | Toggle centered horizontal and vertical guide lines. |

## Quick start

> **v1.0.0** · 이미지 선택 · 잠금 · 십자선
>
> **Select image** · **Lock** · **Crosshair**

1. Mount or support your phone so its **rear camera faces your paper**.
2. Tap **이미지 선택** (Select image) and choose a reference photo.
3. Use **one finger** to reposition the image; use **two fingers** to resize and rotate it.
4. Adjust the **opacity slider** until the paper and reference are both visible.
5. Open the small **top-right menu** and enable **잠금** (Lock). Toggle **십자선** (Crosshair) if you need alignment guides.

The lock applies to the overlay gestures, not the camera or the physical paper. Moving the phone or paper will require realignment.

## Requirements

- Android **7.0 (API 24)** or newer
- A device with a **rear camera**
- Camera permission at first launch
- A phone stand or other stable support is recommended

The app can work offline with locally stored reference images. The Android manifest does not request internet permission.

## Installation

1. Open **[Latest release](https://github.com/gunmin20/AR-Tracing/releases/latest)**.
2. Under **Assets**, download the `.apk` file.
3. Open the APK on your phone and allow installation from that source if Android prompts you.
4. Launch AR Tracing and grant camera access.

`SHA256SUMS.txt` in the release assets can be used to verify the downloaded file.

> **Updating from a developer build:** An APK signed with a different key may fail to install over your existing copy. You may need to uninstall the old app first, which can remove its local data.

## How it works

```text
Rear camera ──> CameraX PreviewView
                           │
Selected image ──> ImageView + Matrix (move / scale / rotate)
                           │
                 Opacity + lock + crosshair controls
                           │
                    On-screen tracing guide
```

The overlay is drawn on the phone display; it is not automatically anchored to the paper. This app does **not** currently offer camera capture, drawing export or automatic edge extraction.

The reference image and its placement may reset after a restart or screen rotation.

## Development

Built with **Kotlin**, **Android Views (XML)** and **CameraX**.

```bash
git clone https://github.com/gunmin20/AR-Tracing.git
cd AR-Tracing
```

Open the project in Android Studio and sync Gradle. For local verification on Windows:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

Debug APK output: `app/build/outputs/apk/debug/app-debug.apk`

The existing tests do not fully exercise real-device camera or gesture behavior. See the development guide for toolchain versions and verification notes.

**Documentation:** [Development](docs/DEVELOPMENT.md) · [Release/signing](docs/RELEASING.md) · [Changelog](CHANGELOG.md)

## Privacy & limitations

Camera access is used for the live preview. The app does not request internet access and does not upload selected photos. Images are selected from local device storage.

The `v1.0.0` release APK passed build and signing checks; the repository's release notes state that on-device testing of that distributed APK has **not** yet been completed. Your experience can vary by device.

If something does not work, [open an issue](https://github.com/gunmin20/AR-Tracing/issues) with your device model, Android version, app version and steps to reproduce.

## License

**No open-source license has been specified for this repository yet.** The source is visible on GitHub, but reuse and redistribution permissions have not been granted through a license file.
