<div align="center">

<img src="../app/src/main/ic_launcher-playstore.png" width="112" alt="AR Tracing">

# AR Tracing

**Zeichne auf Papier. Nutze dein Smartphone als Vorlage.**

Eine Android-App, die ein verschiebbares, halbtransparentes Referenzbild über die Live-Kameraansicht legt.

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](../README.md#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](../README.md#development)
[![Release](https://img.shields.io/github/v/release/gunmin20/AR-Tracing?style=flat-square)](https://github.com/gunmin20/AR-Tracing/releases/latest)

[English](../README.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [日本語](README.ja.md) · [Español](README.es.md) · [Français](README.fr.md) · **Deutsch**

**[APK herunterladen](https://github.com/gunmin20/AR-Tracing/releases/latest)** · [Problem melden](https://github.com/gunmin20/AR-Tracing/issues)

</div>

## v1.1.0 auf `main` (noch nicht veröffentlicht)

Unter **≡ → Sprache** stehen acht Sprachen zur Auswahl. Bei **Systemsprache** verwendet die App Englisch, wenn sie die Gerätesprache nicht unterstützt.

Die App speichert Sprache, Deckkraft, Sperre und Fadenkreuz. Häkchen zeigen aktive Optionen an. Die Bedienelemente lassen Platz für die Systemleisten.

## Was ist AR Tracing?

Befestige das Smartphone über dem Papier, wähle ein Referenzbild und zeichne mithilfe der Kameraansicht. Es handelt sich um eine Kameraüberlagerung, nicht um einen Projektor oder ein AR-System mit räumlicher Verfolgung.

## Funktionen

- Live-Vorschau der Rückkamera
- Überlagerung lokaler Bilder
- Verschieben mit einem Finger, Skalieren und Drehen mit zwei Fingern
- Deckkraft einstellen
- Automatisch angepasster und zentrierter Import
- Bildgesten sperren
- Zentrierte Fadenkreuzlinien ein- und ausblenden

## Schnellstart

> Diese Anleitung verwendet die deutschen Bezeichnungen aus v1.1.0. Version 1.0.0 ist nur auf Koreanisch verfügbar.

1. Befestige das Smartphone mit der Rückkamera zum Papier.
2. Tippe auf **Bild auswählen** und wähle eine Vorlage.
3. Verschiebe das Bild mit einem Finger und passe Größe und Winkel mit zwei Fingern an.
4. Stelle die Deckkraft ein.
5. Aktiviere im Menü oben rechts **Sperren** und bei Bedarf **Fadenkreuz**.

Die Sperre betrifft nur Bildgesten. Wenn Smartphone oder Papier bewegt werden, ist eine neue Ausrichtung erforderlich.

## Installation und Voraussetzungen

Android 7.0 (API 24) oder neuer, Rückkamera und Kameraberechtigung. Eine stabile Halterung wird empfohlen.

Lade die APK unter Assets der neuesten Version herunter, installiere sie und erteile die Kameraberechtigung. Erlaube gegebenenfalls die Installation aus dieser Quelle. SHA256SUMS.txt dient zur Dateiprüfung. Bei abweichender Signatur einer Entwicklerversion kann eine Deinstallation erforderlich sein, wodurch lokale Daten gelöscht werden können.

[APK herunterladen](https://github.com/gunmin20/AR-Tracing/releases/latest)

## Funktionsweise und Grenzen

CameraX liefert die Vorschau; ImageView und Matrix zeigen das Bild an. Es wird nicht automatisch am Papier verankert. Fotoaufnahme, Zeichnungsexport und automatische Konturerkennung werden nicht unterstützt. Beim Neustart der App oder Drehen des Bildschirms können Vorlage und Position verloren gehen.

## Entwicklung

Erstellt mit Kotlin, Android Views (XML) und CameraX. Öffne das Projekt in Android Studio und synchronisiere Gradle.

```bash
git clone https://github.com/gunmin20/AR-Tracing.git
cd AR-Tracing
```

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

`app/build/outputs/apk/debug/app-debug.apk`

[DEVELOPMENT.md](DEVELOPMENT.md) · [RELEASING.md](RELEASING.md) · [CHANGELOG.md](../CHANGELOG.md)

## Datenschutz und Prüfung

Die Kameraberechtigung dient der Vorschau. Die App fordert keine Internetberechtigung an und lädt ausgewählte Fotos nicht hoch. Lokale Bilder funktionieren offline. Die veröffentlichte APK v1.0.0 hat Build- und Signaturprüfungen bestanden; ein Test dieser APK auf einem realen Gerät ist noch nicht dokumentiert. Gib bei Problemen Gerätemodell, Android-Version, App-Version und Schritte zur Reproduktion an.

[Problem melden](https://github.com/gunmin20/AR-Tracing/issues)

## Lizenz

Es wurde noch keine Open-Source-Lizenz festgelegt. Die Veröffentlichung des Quellcodes erteilt keine Erlaubnis zur Wiederverwendung oder Weiterverbreitung.
