# AldemMusic — Código fuente completo (Edición FOSS)

Esta es tu versión personalizada de **SimpMusic v2.9.0** (`maxrave-dev/SimpMusic`) con el submódulo `core` ya incluido, lista para abrir, editar y compilar en **Android** y **Escritorio (Windows, macOS y Linux)**.

> **Aviso sobre el nombre de paquete:** En tu respuesta escribiste `con.aldemmusic.app`; se configuró como `com.aldemmusic.app` (la convención estándar de Android). Si en algún momento quieres cambiarlo, solo edita los archivos indicados abajo.

---

## 1. Qué ya viene configurado en esta versión

- **Modo FOSS activado (`isFullBuild=false` en `gradle.properties`):**
  - Sin rastreadores, sin telemetría y sin SDK propietarios.
  - Usa los módulos vacíos (`:crashlytics-empty`, `:cast-empty`, `:lastfm-empty`), así que **no necesitas claves de API** de Sentry, Google Cast ni Last.fm para compilar.
- **Nombre visible cambiado a `AldemMusic`:**
  - Android: `androidApp/src/main/res/values/app_name.xml`
  - Multiplataforma (Android / Escritorio): `composeApp/src/commonMain/composeResources/values/app_name.xml`
  - Créditos actualizados en inglés y español (`values/strings.xml` y `values-es/strings.xml`) manteniendo la atribución original requerida por GPL-3.0.
- **Identificador de app cambiado a `com.aldemmusic.app`:**
  - `androidApp/build.gradle.kts` (`applicationId = "com.aldemmusic.app"`)
  - `androidApp/src/main/AndroidManifest.xml` (`<queries><package ... />`)
  - `androidApp/src/main/res/xml/shortcuts.xml` (`android:targetPackage="com.aldemmusic.app"`)
  - `composeApp/src/jvmMain/kotlin/com/maxrave/simpmusic/DesktopApp.kt` (`AppIdentity.applicationId`)
  - `desktopApp/build.gradle.kts` y `desktopApp/src/jvmMain/kotlin/com/maxrave/simpmusic/Main.kt` (`AldemMusic`, `aldemmusic`, `com.aldemmusic.app`)
  - *Nota importante:* `namespace = "com.maxrave.simpmusic"` y `rootProject.name = "SimpMusic"` se mantuvieron intactos a propósito para no romper las importaciones internas de Kotlin (`R`, `BuildConfig`, recursos generados de Compose y los alias de íconos). **No es necesario cambiarlos** para que la app se instale como `com.aldemmusic.app` junto al SimpMusic original.
- **Temas originales conservados:** Oscuro, AMOLED, colores dinámicos y estilo cristal líquido (Liquid Glass).
- **Submódulo `core` incluido:** Ya no necesitas ejecutar `git submodule update`; todo el código fuente está dentro de la carpeta `core/`.

---

## 2. Cómo abrir y compilar en Android Studio

1. **Descomprime** el archivo `.zip` en una carpeta sin espacios ni acentos (por ejemplo: `C:\Proyectos\AldemMusic` o `~/Proyectos/AldemMusic`).
2. **Requisitos:**
   - **Android Studio** reciente (con soporte para Kotlin / Compose Multiplatform).
   - **JDK 21** (Android Studio ya lo incluye o puedes seleccionarlo en *Settings → Build, Execution, Deployment → Build Tools → Gradle → Gradle JDK*).
   - **Android SDK** API 37 (o el nivel indicado en `androidApp/build.gradle.kts` en `compileSdk`) y conexión a internet la primera vez para descargar dependencias de Gradle.
3. Abre la carpeta `AldemMusic` en **Android Studio** y espera a que termine **Gradle Sync**.
4. **Para probar en Android:**
   - Selecciona la configuración de ejecución **`androidApp`**.
   - Elige un emulador o conecta tu teléfono por USB con depuración activada.
   - Pulsa **Run (▶)**.
   - *(En modo debug se instala como `com.aldemmusic.app.dev`.)*
5. **Para probar en Escritorio (PC):**
   - Selecciona la configuración de ejecución **`desktopApp`** o ejecuta en la terminal:
     ```bash
     ./gradlew :desktopApp:run
     ```
     *(En Windows PowerShell/CMD usa `gradlew.bat :desktopApp:run`.)*

---

## 3. Cómo generar tu APK instalable (Release)

Desde Android Studio:
1. Ve a **Build → Generate Signed App Bundle or APK → APK**.
2. Selecciona el módulo **`androidApp`**.
3. Crea tu propio archivo keystore (`.jks`) y guarda bien tus contraseñas (solo tú debes tenerlas).
4. Elige el build variant **`release`**.
5. Android Studio generará los APKs firmados dentro de `androidApp/build/outputs/apk/release/`.

También puedes usar el comando de terminal (sin firmar, solo para prueba debug):
```bash
./gradlew :androidApp:assembleDebug
```
El APK de prueba quedará en `androidApp/build/outputs/apk/debug/`.

---

## 4. Dónde editar si quieres seguir personalizando tu versión

| Qué quieres cambiar | Carpeta / Archivo |
| :--- | :--- |
| **Nombre de la app** | `androidApp/src/main/res/values/app_name.xml` y `composeApp/src/commonMain/composeResources/values/app_name.xml` |
| **Iconos de Android** | `androidApp/src/main/res/mipmap-*` |
| **Iconos de Escritorio** | `composeApp/icon/` |
| **Colores, temas, pantallas y reproductor** | `composeApp/src/commonMain/kotlin/com/maxrave/simpmusic/ui/` |
| **Textos en español / inglés** | `composeApp/src/commonMain/composeResources/values-es/strings.xml` y `values/strings.xml` |
| **Lógica de datos, descargas y fuentes** | `core/data/`, `core/domain/` y `core/service/` |
| **Motor de reproducción** | `core/media/media3/` (Android) y `core/media/media-jvm/` (Escritorio) |
| **Carpeta de copias de seguridad en Android** | `androidApp/src/main/java/com/maxrave/simpmusic/service/backup/AutoBackupWorker.kt` (actualmente `Download/SimpMusic`) |

---

## 5. Cómo tener toda tu música

- Inicia sesión con tu cuenta de **YouTube Music** dentro de la app.
- Importa playlists de **Spotify** o **Apple Music** desde la sección de importación con un enlace.
- Usa las descargas sin conexión y caché para escuchar sin internet.
- Para sincronizar sesiones entre tu celular y tu PC, usa el código QR de **Login Sync** en la misma red Wi-Fi.

---

## 6. Nota sobre `vivoAndroidApp`

El módulo `:vivoAndroidApp` sigue en el repositorio solo porque forma parte del proyecto original (para teléfonos vivo con Origin Island y paquete `com.spotify.music`). **No lo ejecutes ni lo compiles** para tu versión normal; usa siempre `:androidApp` y `:desktopApp`.

---

## 7. Licencia (GPL-3.0)

Este proyecto deriva de **SimpMusic** (`https://github.com/maxrave-dev/SimpMusic`), publicado bajo licencia **GNU General Public License v3.0 (GPL-3.0)** (ver archivo `LICENSE`).
- Puedes modificarlo y compilarlo libremente para tu uso personal.
- Si distribuyes o publicas tu versión (APK o código) a otras personas, debes mantener la licencia GPL-3.0, compartir el código fuente de tus cambios y conservar los créditos al proyecto original.
