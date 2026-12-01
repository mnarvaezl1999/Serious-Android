# SeriousAndroid

![Platform](https://img.shields.io/badge/Plataforma-Android-3DDC84?logo=android)
![Architecture](https://img.shields.io/badge/Objetivo-ARM64-blue)
![Language](https://img.shields.io/badge/Lenguaje-C%2B%2B-00599C?logo=cplusplus)
![Language](https://img.shields.io/badge/Lenguaje-Java-orange)
![Status](https://img.shields.io/badge/Estado-En%20desarrollo-yellow)

**Jugabilidad clásica. Experiencia portátil moderna.**

[English](README.md) | [Español](README.es.md)

## Acerca del proyecto

SeriousAndroid es un port nativo de código abierto de Serious Sam Classic para Android, basado en el Serious Engine de Croteam y en las adaptaciones anteriores desarrolladas por Aarcangeli y Skyrimus.

El proyecto busca mejorar la experiencia original en Android mediante controles avanzados, optimizaciones para consolas portátiles, mejoras de usabilidad y mantenimiento a largo plazo.

SeriousAndroid está orientado a ambos encuentros clásicos mediante una única base de código y aplicaciones Android independientes.

## Juegos compatibles

- Serious Sam Classic: The First Encounter (TFE)
- Serious Sam Classic: The Second Encounter (TSE)

## Objetivos de desarrollo

- Ejecución nativa en Android sin emulación.
- Compatibilidad con ARM64.
- Asignación avanzada de controles físicos.
- Sensibilidad y zonas muertas personalizables.
- Perfiles de mando independientes.
- Gatillos y curvas de respuesta configurables.
- Navegación mejorada mediante mando.
- Soporte de giroscopio y vibración cuando estén disponibles.
- Compatibilidad con mandos integrados, USB y Bluetooth.
- Mejoras gráficas y de rendimiento.
- Compatibilidad con los recursos originales de los juegos.
- Interfaz en español e inglés.
- Compilaciones automatizadas mediante GitHub Actions.

## Estado del proyecto

SeriousAndroid se encuentra actualmente en desarrollo.

Se desarrollaron y compilaron prototipos de controles para la Retroid Pocket 6. Su integración en este repositorio y la validación completa en ambos juegos están en curso.

La base inicial de desarrollo corresponde a la versión v1.05.3 de Skyrimus.

## Dispositivos objetivo

El desarrollo se centra inicialmente en consolas portátiles Android, especialmente en la Retroid Pocket 6.

La compatibilidad con otras consolas portátiles, teléfonos inteligentes, tabletas y mandos externos se ampliará conforme avancen las pruebas.

## Instalación

SeriousAndroid requiere los archivos originales de los juegos. Este repositorio no incluye recursos comerciales.

Los APK estarán disponibles en la sección de [GitHub Releases](https://github.com/mnarvaezl1999/Serious-Android/releases) cuando se publiquen las compilaciones.

### Serious Sam Classic: The First Encounter

1. Adquiere una copia legítima de [Serious Sam Classic: The First Encounter](https://store.steampowered.com/app/41050/Serious_Sam_Classic_The_First_Encounter/).
2. Localiza el directorio de instalación original del juego.
3. Descarga e instala el APK correspondiente a TFE desde GitHub Releases, cuando esté disponible.
4. Crea un directorio llamado `SeriousSamTFE` en el almacenamiento compartido de tu dispositivo Android.
5. Copia todos los archivos `.gro` y el directorio `Levels` desde la instalación original.

Archivos esperados:

```
SeriousSamTFE/
├── Levels/
├── 1_00_ExtraTools.gro
├── 1_00_music.gro
├── 1_00c.gro
├── 1_00c_Logo.gro
├── 1_00c_scripts.gro
└── 1_04_patch.gro
```

6. Inicia el juego.
7. Concede los permisos de almacenamiento si se solicitan.

### Serious Sam Classic: The Second Encounter

1. Adquiere una copia legítima de [Serious Sam Classic: The Second Encounter](https://store.steampowered.com/app/41060/Serious_Sam_Classic_The_Second_Encounter/).
2. Localiza el directorio de instalación original del juego.
3. Descarga e instala el APK correspondiente a TSE desde GitHub Releases, cuando esté disponible.
4. Crea un directorio llamado `SeriousSamTSE` en el almacenamiento compartido de tu dispositivo Android.
5. Copia todos los archivos `.gro` desde la instalación original.

Archivos esperados:

```
SeriousSamTSE/
├── SE1_00.gro
├── SE1_00_Extra.gro
├── SE1_00_ExtraTools.gro
├── SE1_00_Levels.gro
├── SE1_00_Logo.gro
├── SE1_00_Music.gro
├── 1_04_patch.gro
└── 1_07_tools.gro
```

6. Inicia el juego.
7. Concede los permisos de almacenamiento si se solicitan.

## Compilación desde el código fuente

### Requisitos

El entorno inicial conserva las herramientas de compilación utilizadas en los prototipos anteriores.

| Componente | Versión |
|---|---|
| JDK para Gradle | 8 |
| JDK para SDK Manager | 17 |
| Gradle Wrapper | 5.6.4 |
| Android SDK | API 28 |
| Android Build Tools | 28.0.3 |
| Android NDK | 19.2.5345600 |
| CMake | 3.10.2.4988404 |
| Arquitectura objetivo | arm64-v8a |
| Tipo de compilación | Release |

La configuración podrá cambiar conforme avance el desarrollo.

### Clonar el repositorio

```bash
git clone --recurse-submodules https://github.com/mnarvaezl1999/Serious-Android.git
cd Serious-Android
git submodule update --init --recursive
```

### Utilizando Android Studio

1. Instala [Android Studio](https://developer.android.com/studio).
2. Abre el repositorio clonado.
3. Configura el proyecto para utilizar JDK 8 con Gradle.
4. Instala los paquetes necesarios de Android SDK, NDK y CMake.
5. Selecciona la variante de compilación TFE o TSE.
6. Conecta un dispositivo Android con la depuración USB habilitada.
7. Compila y ejecuta la aplicación.

Puede ser necesario utilizar una versión compatible de Android Studio debido a la configuración antigua de Gradle.

### Utilizando la línea de comandos

Descarga las herramientas de línea de comandos de Android SDK e instala los paquetes necesarios utilizando JDK 17.

```bash
sdkmanager "platforms;android-28" "build-tools;28.0.3" "ndk;19.2.5345600" "cmake;3.10.2.4988404" "platform-tools"
```

Acepta las licencias de Android SDK:

```bash
sdkmanager --licenses
```

Crea un archivo `local.properties` en la raíz del repositorio.

Ejemplo para Windows:

```properties
sdk.dir=C:/AndroidSDK
ndk.dir=C:/AndroidSDK/ndk/19.2.5345600
cmake.dir=C:/AndroidSDK/cmake/3.10.2.4988404
```

Ajusta las rutas según tu instalación local.

Utiliza un directorio SDK independiente si los paquetes modernos generan incompatibilidades con el plugin antiguo de Android Gradle.

Cambia a JDK 8 antes de ejecutar Gradle.

Para compilar ambos juegos en Linux o macOS:

```bash
bash gradlew :app:assembleTFERelease :app:assembleTSERelease --no-daemon --stacktrace
```

En Windows:

```cmd
gradlew.bat :app:assembleTFERelease :app:assembleTSERelease --no-daemon --stacktrace
```

Los APK generados deberían encontrarse en:

```text
app/build/outputs/apk/
```

### Firma de los APK

Los APK Release destinados a distribución deben estar firmados.

Puedes generar una clave de firma mediante:

```bash
keytool -genkeypair -v -keystore release.keystore -alias seriousandroid -keyalg RSA -keysize 2048 -validity 10000
```

Configura las credenciales mediante la configuración de firma admitida por Gradle.

Mantén las claves y credenciales fuera del control de versiones. Las futuras actualizaciones de la aplicación deberán utilizar un certificado de firma compatible.

### GitHub Actions

Se implementarán compilaciones automatizadas para generar APK ARM64 independientes de TFE y TSE directamente desde este repositorio.

El estado de las compilaciones y sus artefactos estarán disponibles en [GitHub Actions](https://github.com/mnarvaezl1999/Serious-Android/actions) cuando se configure la integración continua.

## Hoja de ruta

- [x] Crear el fork SeriousAndroid.
- [ ] Integrar el mapper de controles existente en el código fuente.
- [ ] Establecer compilaciones ARM64 reproducibles.
- [ ] Implementar un sistema de versiones independiente.
- [ ] Configurar la firma permanente de los APK.
- [ ] Mejorar la asignación y calibración de controles.
- [ ] Mejorar la navegación mediante mando.
- [ ] Implementar retroalimentación háptica avanzada.
- [ ] Mejorar las opciones gráficas.
- [ ] Optimizar el rendimiento y la estabilidad de los fotogramas.
- [ ] Ampliar la compatibilidad con dispositivos Android.
- [ ] Evaluar tecnologías modernas de renderizado.
- [ ] Publicar la primera versión estable.

## Contribuciones

Las contribuciones, reportes de errores, sugerencias y pull requests son bienvenidos.

Al reportar un problema, incluye el modelo del dispositivo, la versión de Android, la edición del juego, la versión de la aplicación y los pasos necesarios para reproducirlo.

[Reportar un problema](https://github.com/mnarvaezl1999/Serious-Android/issues)

## Créditos

SeriousAndroid se desarrolla sobre el trabajo de:

- [Croteam](https://github.com/Croteam-official/Serious-Engine) — Motor Serious Engine original.
- [Aarcangeli](https://github.com/aarcangeli/Serious-Sam-Android) — Adaptación para Android.
- [Skyrimus](https://github.com/Skyrimus/Serious-Sam-Android) — Continuación del desarrollo para Android.
- [Mauricio Narváez](https://github.com/mnarvaezl1999) — Responsable del proyecto SeriousAndroid.
- Todos los colaboradores del motor original y sus adaptaciones posteriores.

## Licencia

SeriousAndroid conserva las licencias originales del código fuente y las atribuciones de terceros. Serious Engine se encuentra bajo la licencia GNU General Public License versión 2.

Consulta los archivos de licencia incluidos en el repositorio para conocer las condiciones aplicables.

Los recursos originales de los juegos, texturas, sonidos, música y demás contenido comercial no se distribuyen con este proyecto.

Serious Sam y sus marcas asociadas pertenecen a sus respectivos propietarios.

SeriousAndroid es un proyecto comunitario no oficial y no está afiliado ni respaldado por Croteam.

---

**SeriousAndroid — Jugabilidad clásica. Experiencia portátil moderna.**
