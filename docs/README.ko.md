<div align="center">

<img src="../app/src/main/ic_launcher-playstore.png" width="112" alt="AR Tracing">

# AR Tracing

**종이에 그림을 따라 그리세요. 휴대폰을 가이드로 활용하세요.**

실시간 카메라 화면 위에 이동 가능한 반투명 참고 이미지를 표시하는 Android 앱입니다.

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](../README.md#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](../README.md#development)
[![Release](https://img.shields.io/github/v/release/gunmin20/AR-Tracing?style=flat-square)](https://github.com/gunmin20/AR-Tracing/releases/latest)

[English](../README.md) · **한국어** · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [日本語](README.ja.md) · [Español](README.es.md) · [Français](README.fr.md) · [Deutsch](README.de.md)

**[APK 다운로드](https://github.com/gunmin20/AR-Tracing/releases/latest)** · [문제 제보](https://github.com/gunmin20/AR-Tracing/issues)

</div>

## `main`의 v1.1.0 변경 사항 (배포 전)

오른쪽 위 **≡ → 언어 설정**에서 8개 언어 중 하나를 선택하세요. **시스템 기본값**은 기기 언어를 따르며 지원하지 않는 언어에서는 영어로 표시됩니다.

언어, 투명도, 잠금, 십자선 설정은 앱을 다시 열어도 유지됩니다. 잠금과 십자선을 켜면 메뉴에 체크 표시가 나타납니다. 메뉴와 하단 조작부는 상태바와 내비게이션 바를 피해 배치됩니다.

## AR Tracing 소개

휴대폰을 종이 위에 고정하고 참고 이미지를 선택하여 카메라 화면을 보며 그림을 그립니다. 프로젝터나 공간 추적 AR이 아닌 카메라 오버레이 방식입니다.

## 기능

- 실시간 후면 카메라 미리보기
- 기기에 저장된 이미지 오버레이
- 한 손가락 이동, 두 손가락 확대·축소 및 회전
- 투명도 조절
- 이미지 자동 맞춤 및 중앙 배치
- 이미지 조작 잠금
- 중앙 십자선 표시 전환

## 사용법

> **v1.0.0** · 이미지 선택 · 잠금 · 십자선
>
> **이미지 선택** · **잠금** · **십자선**

1. 후면 카메라가 종이를 향하도록 휴대폰을 고정합니다.
2. 이미지 선택 버튼으로 참고 이미지를 불러옵니다.
3. 한 손가락으로 이동하고 두 손가락으로 크기와 각도를 조절합니다.
4. 투명도 슬라이더를 조절합니다.
5. 우측 상단 메뉴에서 잠금을 켜고 필요하면 십자선을 표시합니다.

잠금은 이미지 조작만 막습니다. 휴대폰이나 종이가 움직이면 다시 정렬해야 합니다.

## 설치 및 요구 사항

Android 7.0(API 24) 이상, 후면 카메라 및 카메라 권한이 필요합니다. 안정적인 거치대를 권장합니다.

최신 릴리스의 Assets에서 APK를 다운로드하여 설치하고 카메라 권한을 허용하세요. 필요하면 해당 출처의 앱 설치를 허용하세요. SHA256SUMS.txt로 파일을 검증할 수 있습니다. 서명이 다른 개발용 APK가 설치되어 있다면 기존 앱 삭제가 필요할 수 있으며 데이터가 삭제될 수 있습니다.

[APK 다운로드](https://github.com/gunmin20/AR-Tracing/releases/latest)

## 작동 원리 및 제한

CameraX 미리보기 위에 ImageView와 Matrix를 이용해 이미지를 표시합니다. 종이에 자동 고정되지 않으며 사진 촬영, 그림 내보내기, 자동 윤곽선 추출은 지원하지 않습니다. 앱을 다시 시작하거나 화면을 회전하면 참고 이미지와 배치가 초기화될 수 있습니다.

## 개발

Kotlin, Android Views(XML), CameraX로 제작했습니다. Android Studio에서 프로젝트를 열고 Gradle을 동기화하세요.

```bash
git clone https://github.com/gunmin20/AR-Tracing.git
cd AR-Tracing
```

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

`app/build/outputs/apk/debug/app-debug.apk`

[DEVELOPMENT.md](DEVELOPMENT.md) · [RELEASING.md](RELEASING.md) · [CHANGELOG.md](../CHANGELOG.md)

## 개인정보 및 검증

카메라 권한은 미리보기에 사용합니다. 인터넷 권한이 없으며 선택한 사진을 업로드하지 않습니다. 로컬 이미지로 오프라인 사용이 가능합니다. v1.0.0 배포 APK는 빌드 및 서명 검증을 통과했지만 배포본의 실기기 검증은 아직 기록되지 않았습니다. 문제 제보 시 기기명, Android 버전, 앱 버전, 재현 절차를 포함하세요.

[문제 제보](https://github.com/gunmin20/AR-Tracing/issues)

## 라이선스

아직 오픈소스 라이선스가 지정되지 않았습니다. 소스 공개 자체가 재사용이나 재배포 허가를 의미하지는 않습니다.
