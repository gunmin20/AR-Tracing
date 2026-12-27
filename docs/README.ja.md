<div align="center">

<img src="../app/src/main/ic_launcher-playstore.png" width="112" alt="AR Tracing">

# AR Tracing

**紙に描こう。スマートフォンをガイドに。**

ライブカメラ映像に移動可能な半透明の参考画像を重ねる Android 向け描画補助アプリです。

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](../README.md#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](../README.md#development)
[![Release](https://img.shields.io/github/v/release/gunmin20/AR-Tracing?style=flat-square)](https://github.com/gunmin20/AR-Tracing/releases/latest)

[English](../README.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · **日本語** · [Español](README.es.md) · [Français](README.fr.md) · [Deutsch](README.de.md)

**[APK をダウンロード](https://github.com/gunmin20/AR-Tracing/releases/latest)** · [問題を報告](https://github.com/gunmin20/AR-Tracing/issues)

</div>

## `main` の v1.1.0（リリース前）

**≡ → 言語** から 8 言語のいずれかを選べます。**システムのデフォルト** では端末の言語に従い、未対応の場合は英語で表示します。

言語、透明度、ロック、十字線の設定を保存します。有効な項目にはチェックが付きます。操作部はステータスバーやナビゲーションバーと重ならない位置に表示されます。

## AR Tracing とは？

スマートフォンを紙の上に固定し、参考画像を選んでカメラ映像を見ながら描画します。プロジェクターや空間追跡型 AR ではなく、カメラオーバーレイです。

## 機能

- 背面カメラのライブプレビュー
- 端末内の画像を重ねて表示
- 1 本指で移動、2 本指で拡大・縮小と回転
- 透明度の調整
- 読み込み時に画像を自動調整して中央に配置
- 画像操作のロック
- 中央の十字ガイドの切り替え

## 使い方

> **v1.0.0** · 이미지 선택 · 잠금 · 십자선
>
> **画像を選択** · **ロック** · **十字線**

1. 背面カメラが紙を向くように端末を固定します。
2. 이미지 선택（画像選択）を押して参考画像を選びます。
3. 1 本指で移動し、2 本指でサイズと角度を調整します。
4. 透明度スライダーを調整します。
5. 右上のメニューで 잠금（ロック）を有効にし、必要に応じて 십자선（十字線）を表示します。

ロックは画像操作のみを制限します。端末や紙を動かした場合は再調整が必要です。

## インストールと動作環境

Android 7.0（API 24）以上、背面カメラ、カメラ権限が必要です。安定したスタンドを推奨します。

最新リリースの Assets から APK をダウンロードしてインストールし、カメラ権限を許可してください。必要に応じて提供元からのインストールを許可します。SHA256SUMS.txt でファイルを検証できます。署名が異なる開発版がある場合はアンインストールが必要になることがあり、データが削除される場合があります。

[APK をダウンロード](https://github.com/gunmin20/AR-Tracing/releases/latest)

## 仕組みと制限

CameraX のプレビューに ImageView と Matrix で画像を重ねます。紙への自動固定、写真撮影、描画の書き出し、自動輪郭抽出には対応していません。再起動や画面の回転で参考画像と配置がリセットされる場合があります。

## 開発

Kotlin、Android Views（XML）、CameraX を使用しています。Android Studio でプロジェクトを開き、Gradle を同期してください。

```bash
git clone https://github.com/gunmin20/AR-Tracing.git
cd AR-Tracing
```

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

`app/build/outputs/apk/debug/app-debug.apk`

[DEVELOPMENT.md](DEVELOPMENT.md) · [RELEASING.md](RELEASING.md) · [CHANGELOG.md](../CHANGELOG.md)

## プライバシーと検証

カメラ権限はプレビューに使用します。インターネット権限は要求せず、選択した写真をアップロードしません。端末内の画像ならオフラインで利用できます。v1.0.0 の配布 APK はビルドと署名の検証済みですが、配布版の実機テストは未記録です。問題報告には機種、Android バージョン、アプリバージョン、再現手順を記載してください。

[問題を報告](https://github.com/gunmin20/AR-Tracing/issues)

## ライセンス

オープンソースライセンスは未指定です。ソースの公開は再利用や再配布の許可を意味しません。
