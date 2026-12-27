<div align="center">

<img src="../app/src/main/ic_launcher-playstore.png" width="112" alt="AR Tracing">

# AR Tracing

**Décalquez sur papier. Utilisez votre téléphone comme guide.**

Une application Android qui superpose une image de référence semi-transparente et ajustable à la vue de la caméra.

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](../README.md#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](../README.md#development)
[![Release](https://img.shields.io/github/v/release/gunmin20/AR-Tracing?style=flat-square)](https://github.com/gunmin20/AR-Tracing/releases/latest)

[English](../README.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [日本語](README.ja.md) · [Español](README.es.md) · **Français** · [Deutsch](README.de.md)

**[Télécharger l’APK](https://github.com/gunmin20/AR-Tracing/releases/latest)** · [Signaler un problème](https://github.com/gunmin20/AR-Tracing/issues)

</div>

## v1.1.0 sur `main` (non publiée)

Dans **≡ → Langue**, choisissez parmi huit langues. **Langue du système** utilise l’anglais si la langue de l’appareil est indisponible.

L’application mémorise la langue, l’opacité, le verrouillage et les repères en croix. Une coche indique les options actives. Les commandes laissent la place aux barres système.

## Qu’est-ce qu’AR Tracing ?

Placez le téléphone au-dessus du papier, choisissez une image et dessinez en regardant la caméra. Il s’agit d’une superposition vidéo, non d’un projecteur ni d’un système de réalité augmentée avec suivi spatial.

## Fonctionnalités

- Aperçu en direct de la caméra arrière
- Superposition d’images de l’appareil
- Déplacement à un doigt, zoom et rotation à deux doigts
- Réglage de l’opacité
- Importation ajustée et centrée
- Verrouillage des gestes sur l’image
- Repères centraux en croix facultatifs

## Prise en main

> Ces étapes correspondent à l’interface française de la version 1.1.0. La version 1.0.0 est disponible uniquement en coréen.

1. Fixez le téléphone, caméra arrière orientée vers le papier.
2. Appuyez sur **Choisir une image** et sélectionnez une référence.
3. Déplacez à un doigt et ajustez taille et angle à deux doigts.
4. Réglez le curseur d’opacité.
5. Dans le menu supérieur droit, activez **Verrouillage** et, si nécessaire, **Repères en croix**.

Le verrouillage concerne uniquement les gestes sur l’image. Si le téléphone ou le papier bouge, réalignez l’image.

## Installation et configuration requise

Android 7.0 (API 24) ou ultérieur, caméra arrière et autorisation d’accès à la caméra. Un support stable est recommandé.

Téléchargez l’APK dans Assets de la dernière version, installez-le et autorisez la caméra. Autorisez si nécessaire l’installation depuis cette source. SHA256SUMS.txt permet de vérifier le fichier. Une version de développement signée différemment peut nécessiter une désinstallation, susceptible d’effacer ses données.

[Télécharger l’APK](https://github.com/gunmin20/AR-Tracing/releases/latest)

## Fonctionnement et limites

CameraX fournit l’aperçu ; ImageView et Matrix affichent l’image. Celle-ci n’est pas ancrée automatiquement au papier. La capture photo, l’export du dessin et l’extraction automatique des contours ne sont pas pris en charge. Un redémarrage de l’application ou une rotation de l’écran peut effacer l’image de référence et sa position.

## Développement

Développée avec Kotlin, Android Views (XML) et CameraX. Ouvrez le projet dans Android Studio et synchronisez Gradle.

```bash
git clone https://github.com/gunmin20/AR-Tracing.git
cd AR-Tracing
```

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

`app/build/outputs/apk/debug/app-debug.apk`

[DEVELOPMENT.md](DEVELOPMENT.md) · [RELEASING.md](RELEASING.md) · [CHANGELOG.md](../CHANGELOG.md)

## Confidentialité et vérification

L’autorisation de la caméra sert à l’aperçu. L’application ne demande pas d’autorisation Internet et ne téléverse pas les photos choisies. Les images locales fonctionnent hors ligne. L’APK v1.0.0 publié a passé les vérifications de compilation et de signature, mais aucun test de cet APK sur appareil réel n’est encore documenté. Indiquez le modèle, les versions Android et de l’application, ainsi que les étapes de reproduction lors d’un signalement.

[Signaler un problème](https://github.com/gunmin20/AR-Tracing/issues)

## Licence

Aucune licence open source n’a encore été définie. La publication du code ne constitue pas une autorisation de réutilisation ou de redistribution.
