<div align="center">

<img src="../app/src/main/ic_launcher-playstore.png" width="112" alt="AR Tracing">

# AR Tracing

**Calca sobre papel. Usa tu teléfono como guía.**

Una aplicación Android que superpone una imagen de referencia semitransparente y ajustable sobre la vista de la cámara.

[![Android](https://img.shields.io/badge/Android-7.0%2B-3DDC84?style=flat-square&logo=android&logoColor=white)](../README.md#requirements)
[![Kotlin](https://img.shields.io/badge/Kotlin-Android-7F52FF?style=flat-square&logo=kotlin&logoColor=white)](../README.md#development)
[![Release](https://img.shields.io/github/v/release/gunmin20/AR-Tracing?style=flat-square)](https://github.com/gunmin20/AR-Tracing/releases/latest)

[English](../README.md) · [한국어](README.ko.md) · [简体中文](README.zh-CN.md) · [繁體中文](README.zh-TW.md) · [日本語](README.ja.md) · **Español** · [Français](README.fr.md) · [Deutsch](README.de.md)

**[Descargar APK](https://github.com/gunmin20/AR-Tracing/releases/latest)** · [Informar de un problema](https://github.com/gunmin20/AR-Tracing/issues)

</div>

## v1.1.0 en `main` (sin publicar)

En **≡ → Idioma**, elige entre ocho idiomas. **Idioma del sistema** usa el inglés si el idioma del dispositivo no está disponible.

La aplicación guarda el idioma, la opacidad, el bloqueo y las guías en cruz. Una marca indica las opciones activas. Los controles dejan espacio para las barras del sistema.

## ¿Qué es AR Tracing?

Coloca el teléfono sobre el papel, selecciona una imagen y dibuja mirando la cámara. Es una superposición de cámara, no un proyector ni un sistema de realidad aumentada con seguimiento espacial.

## Funciones

- Vista previa de la cámara trasera
- Superposición de imágenes del dispositivo
- Desplazamiento con un dedo, escala y rotación con dos
- Ajuste de opacidad
- Importación centrada y ajustada
- Bloqueo de gestos de imagen
- Guías centrales en cruz opcionales

## Inicio rápido

> Estos pasos corresponden a la interfaz en español de la versión 1.1.0. La versión 1.0.0 solo está disponible en coreano.

1. Fija el teléfono con la cámara trasera orientada hacia el papel.
2. Pulsa **Seleccionar imagen** y elige una referencia.
3. Mueve con un dedo y ajusta tamaño y ángulo con dos.
4. Ajusta el control de opacidad.
5. Activa **Bloquear** en el menú superior derecho y, si lo necesitas, **Guías en cruz**.

El bloqueo solo impide los gestos de la imagen. Si mueves el teléfono o el papel, tendrás que volver a alinearlos.

## Instalación y requisitos

Android 7.0 (API 24) o posterior, cámara trasera y permiso de cámara. Se recomienda un soporte estable.

Descarga el APK de Assets en la última versión, instálalo y concede permiso de cámara. Si es necesario, permite la instalación desde ese origen. SHA256SUMS.txt permite verificar el archivo. Si una versión de desarrollo tiene otra firma, quizá debas desinstalarla, lo que puede borrar sus datos.

[Descargar APK](https://github.com/gunmin20/AR-Tracing/releases/latest)

## Funcionamiento y límites

CameraX proporciona la vista previa; ImageView y Matrix muestran la imagen. No se ancla automáticamente al papel. No admite captura de fotos, exportación de dibujos ni extracción automática de contornos. Al reiniciar la aplicación o girar la pantalla se pueden perder la imagen y su posición.

## Desarrollo

Creada con Kotlin, Android Views (XML) y CameraX. Abre el proyecto en Android Studio y sincroniza Gradle.

```bash
git clone https://github.com/gunmin20/AR-Tracing.git
cd AR-Tracing
```

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
```

`app/build/outputs/apk/debug/app-debug.apk`

[DEVELOPMENT.md](DEVELOPMENT.md) · [RELEASING.md](RELEASING.md) · [CHANGELOG.md](../CHANGELOG.md)

## Privacidad y verificación

El permiso de cámara se usa para la vista previa. La aplicación no solicita permiso de Internet ni sube las fotos seleccionadas. Las imágenes locales funcionan sin conexión. El APK publicado v1.0.0 superó las comprobaciones de compilación y firma, pero aún no consta una prueba de ese APK en un dispositivo real. Incluye modelo, versión de Android, versión de la aplicación y pasos de reproducción al informar de problemas.

[Informar de un problema](https://github.com/gunmin20/AR-Tracing/issues)

## Licencia

Todavía no se ha especificado una licencia de código abierto. La publicación del código no concede permiso de reutilización ni redistribución.
