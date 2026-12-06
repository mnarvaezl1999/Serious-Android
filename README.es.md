# SeriousAndroid

<img src="app/src/main/res/drawable-nodpi/seriousandroid_logo.png" alt="SeriousAndroid" width="128">

![Platform](https://img.shields.io/badge/Plataforma-Android-3DDC84?logo=android)
![Architecture](https://img.shields.io/badge/Objetivo-ARM64-blue)
![Language](https://img.shields.io/badge/Lenguaje-C%2B%2B-00599C?logo=cplusplus)
![Language](https://img.shields.io/badge/Lenguaje-Java-orange)
![Status](https://img.shields.io/badge/Estado-En%20desarrollo-yellow)
![Version](https://img.shields.io/badge/Versi%C3%B3n-0.5-yellow)
![ABI](https://img.shields.io/badge/ABI-ARM64%20%2F%20ARM32-blue)

**Jugabilidad clásica. Experiencia portátil moderna.**

[English](README.md) | [Español](README.es.md)

## Acerca del proyecto

SeriousAndroid es un port nativo de código abierto de Serious Sam Classic para Android, basado en el Serious Engine de Croteam y en el desarrollo previo de código abierto para Android. Se centra en consolas portátiles modernas, la usabilidad con mandos y el mantenimiento a largo plazo.

Un único APK (`com.seriousandroid`) ejecuta ambos encuentros clásicos mediante motores nativos y directorios de juego independientes. No requiere emulación.

## Juegos compatibles

- Serious Sam Classic: The First Encounter (TFE).
- Serious Sam Classic: The Second Encounter (TSE).

Las ediciones HD y XBLA no son objetivos de compatibilidad.

## Objetivos de desarrollo

- Ejecución nativa en Android sin emulación; compatibilidad ARM64 y ARM32.
- Perfiles JSON compartidos, reasignación de mandos, gatillos independientes, sensibilidad y zonas muertas.
- Mandos integrados, USB y Bluetooth; monitor de entradas e importación/exportación de perfiles.
- Configuración **Port** categorizada en español e inglés.
- Controles táctiles con estilos Clásico, Serious y Minimalista, editor de distribución y visibilidad automática.
- Navegación de NETRICSA con mando, pulsaciones discretas y eliminación de entradas digitales/analógicas duplicadas.
- Presets gráficos, resolución interna, límite de FPS y evaluador de rendimiento durante el juego.
- Importación, verificación de integridad y reparación de archivos del juego.
- Mejoras continuas de estabilidad de fotogramas, compatibilidad y compilaciones automatizadas mediante GitHub Actions.

## Estado del proyecto

**La versión 0.5** es una candidata a release de uso personal. Se compilaron y probaron versiones unificadas anteriores en la Retroid Pocket 6. Las últimas correcciones de entrada y la validación completa de ambos juegos y otros mandos siguen sujetas a pruebas físicas.

El mapper actual admite un mando físico activo y comparte los perfiles entre ambos juegos. En **Port → Controles táctiles**, selecciona **Automático** para ocultar los controles al detectar o usar un mando; Siempre/Nunca prevalecen sobre este comportamiento. Las preferencias anteriores se conservan. El editor muestra temporalmente los controles; úsalo en una zona segura porque la partida continúa.

NETRICSA: cruceta arriba/abajo para desplazar líneas, izquierda/derecha para cambiar mensajes, L1/R1 para categorías y L2/R2 para páginas. A marca como leído y avanza, X selecciona el siguiente mensaje no leído, Y abre estadísticas y B/START cierra. La asignación se inspira en consolas, sin reproducir exactamente XBLA.

En **Port → Gráficos**, selecciona un preset y ejecuta el evaluador durante 30 segundos de juego. Aplicar su recomendación requiere confirmación. El rendimiento depende del dispositivo y la escena.

## Dispositivos objetivo

El desarrollo se centra inicialmente en consolas portátiles Android, especialmente la Retroid Pocket 6 (RP6). Android 7.0 (API 24) es el SDK mínimo configurado; las ABI objetivo son `arm64-v8a` y `armeabi-v7a`.

Otras consolas, teléfonos, tabletas y mandos externos requieren pruebas de compatibilidad.

## Instalación

SeriousAndroid requiere los archivos originales legítimos de los juegos; no incluye recursos comerciales. Instala el **único** APK desde [GitHub Releases](https://github.com/mnarvaezl1999/Serious-Android/releases) cuando se publique, o compílalo localmente. Instala las actualizaciones con el mismo certificado de firma, sin desinstalar, para conservar los datos. Respalda los archivos importantes.

| Datos | Ubicación |
|---|---|
| Archivos del juego | `Android/obb/com.seriousandroid/sstfe/` o `sstse/` |
| Datos modificables | `Android/data/com.seriousandroid/files/sstfe/` o `sstse/` |
| Distribución táctil | `MobileControls/TouchControls.json` dentro de cada directorio modificable |
| Perfiles de mando compartidos | `files/controller-profiles/` privado de la app; utiliza Exportar JSON |

Utiliza el importador integrado en lugar de acceder manualmente a directorios restringidos de Android. Copia los archivos y conserva los originales. Las instalaciones anteriores no se migran automáticamente.

### Serious Sam Classic: The First Encounter

1. Adquiere una copia legítima del [juego original](https://store.steampowered.com/app/41050/Serious_Sam_Classic_The_First_Encounter/).
2. Localiza su carpeta de instalación y copia todos los `.gro` originales y el directorio `Levels` si existe a una carpeta independiente accesible desde Android.
3. En el lanzador, abre **TFE → Datos del juego → Importar carpeta del juego** y selecciona esa carpeta.
4. Verifica los archivos. El lanzador reconoce `1_00_a.gro` o `1_00c.gro` como archivo principal; conserva el nombre original. Sigue siendo necesario el conjunto completo de recursos compatibles.
5. Si es necesario, cierra el juego y repara los archivos o sustituye el principal por una copia original válida.
6. Selecciona **Jugar**. Abre **Port** desde el lanzador o **PORT** en las opciones del juego para configurar la experiencia.

Ejemplo de carpeta de origen (edición A, con archivos opcionales de localización):

```text
SeriousSamTFE/
├── 1_00_a.gro
├── 1_00_music.gro
├── 1_00_scripts.gro
├── 1_00_ExtraTools.gro
├── 1_00_Sounds_ESP.gro
├── 1_00_Texts_ESP.gro
└── 1_04_patch.gro
```

Para la edición C, el archivo principal es `1_00c.gro` y los archivos complementarios pueden tener otros nombres. Incluye `Levels/` si existe. Son ejemplos de estructura, no listas exhaustivas; no mezcles archivos de distintas ediciones.

### Serious Sam Classic: The Second Encounter

1. Adquiere una copia legítima del [juego original](https://store.steampowered.com/app/41060/Serious_Sam_Classic_The_Second_Encounter/).
2. Localiza su carpeta de instalación y copia todos los `.gro` originales a una carpeta independiente accesible desde Android.
3. En el lanzador, abre **TSE → Datos del juego → Importar carpeta del juego** y selecciona esa carpeta.
4. Verifica los archivos. El lanzador reconoce `SE1_00.gro` como archivo principal; conserva el nombre original. Sigue siendo necesario el conjunto completo de recursos compatibles.
5. Si es necesario, cierra el juego y repara los archivos o sustituye el principal por una copia original válida.
6. Selecciona **Jugar**. Abre **Port** desde el lanzador o **PORT** en las opciones del juego para configurar la experiencia.

Ejemplo de carpeta de origen:

```text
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

Los nombres y archivos opcionales pueden variar según la edición. Conserva el conjunto original completo; el importador no descarga recursos faltantes.

## Compilación desde el código fuente

El entorno de compilación actual utiliza JDK 17 y las herramientas actualizadas de Android. El proyecto utiliza los módulos Gradle `app`, `runtime-tfe` y `runtime-tse` para compilar un APK unificado. Consulta [la arquitectura unificada](docs/UNIFIED-ARCHITECTURE.md).

### Requisitos

| Componente | Versión |
|---|---|
| JDK para Gradle | 17 |
| Gradle Wrapper | 8.9 |
| Android Gradle Plugin | 8.7.2 |
| Android SDK | API 30 (compile/target), API 24 (mínimo) |
| Android NDK | 27.0.12077973 |
| CMake | 3.22.1 |
| Arquitectura objetivo | arm64-v8a, armeabi-v7a |
| Tipo de compilación | Release |

Las versiones de NDK y CMake están fijadas en `gradle/native-runtime.gradle`. El SDK objetivo se conserva para esta versión de uso personal.

### Clonar el repositorio

```bash
git clone --recurse-submodules https://github.com/mnarvaezl1999/Serious-Android.git
cd Serious-Android
git submodule update --init --recursive
```

### Utilizando Android Studio

1. Instala [Android Studio](https://developer.android.com/studio) y abre el repositorio.
2. Configura JDK 17 para Gradle e instala el SDK, NDK y CMake indicados.
3. Sincroniza Gradle y selecciona el módulo unificado `app`; no necesitas variantes TFE/TSE separadas.
4. Ejecuta el comando de compilación desde la terminal e instala el APK en tu dispositivo.

### Utilizando la línea de comandos

Instala los paquetes del SDK con JDK 17, configura `sdk.dir` en `local.properties` con la ruta real del SDK y compila y ejecuta las pruebas en Windows:

```bash
sdkmanager "platforms;android-30" "ndk;27.0.12077973" "cmake;3.22.1" "platform-tools"
sdkmanager --licenses
```

```properties
sdk.dir=C:/AndroidSDK
```

```powershell
.\gradlew.bat :app:assembleRelease -PdevSigning --no-configuration-cache --no-parallel --stacktrace
```

```powershell
.\gradlew.bat :app:testReleaseUnitTest -PdevSigning --no-configuration-cache --no-parallel
```

En Linux o macOS (todavía no validados para esta versión):

```bash
./gradlew :app:assembleRelease -PdevSigning --no-configuration-cache --no-parallel --stacktrace
```

Ubicación del APK generado:

```text
app/build/outputs/apk/release/
```

### Firma de los APK

`-PdevSigning` firma el APK de pruebas con el certificado de depuración de Android. Conserva el mismo certificado para actualizarlo. Para una futura distribución pública, configura tu propia clave de release mediante `signing.properties` o las variables de entorno admitidas y omite `-PdevSigning`. Puedes generar una clave independiente para distribución con:

```bash
keytool -genkeypair -v -keystore release.keystore -alias seriousandroid -keyalg RSA -keysize 2048 -validity 10000
```

Mantén las claves y credenciales fuera de Git. Un certificado nuevo no permite actualizar directamente una instalación firmada con la clave de depuración; respalda los datos antes de migrar. Revisa los requisitos del SDK objetivo antes de distribuir públicamente; la configuración actual está orientada a la instalación directa.

### GitHub Actions

Se prevén compilaciones automatizadas del APK unificado e integración continua reproducible. Consulta [GitHub Actions](https://github.com/mnarvaezl1999/Serious-Android/actions) para conocer el estado y los artefactos cuando se configure.

## Hoja de ruta

- [x] Crear el fork SeriousAndroid y unificar ambos motores nativos.
- [x] Implementar versiones e identidad propias.
- [x] Integrar perfiles JSON y asignación de mandos físicos.
- [x] Implementar presets gráficos y evaluador de rendimiento.
- [x] Añadir estilos táctiles, editor de distribución y navegación NETRICSA.
- [x] Añadir verificación y reparación de archivos de juego.
- [ ] Validar la versión 0.5 en dispositivos físicos y publicar la primera release estable.
- [ ] Establecer compilaciones reproducibles, CI y firma permanente.
- [ ] Refinar calibración, perfiles táctiles, combinaciones de botones, vibración y estabilidad de fotogramas.
- [ ] Ampliar compatibilidad y evaluar mejoras de renderizado.
- [ ] Validar multijugador LAN y conexión IP directa.
- [ ] Evaluar servidores dedicados autohospedados y crossplay Android/PC (no verificado).

## Contribuciones

Las contribuciones, reportes de errores, sugerencias y pull requests son bienvenidos.

Incluye modelo del dispositivo, versión de Android, edición del juego, versión de la app, tipo de mando, pasos para reproducir y registros relevantes. Para problemas con archivos, adjunta el informe de verificación, no los recursos comerciales.

[Reportar un problema](https://github.com/mnarvaezl1999/Serious-Android/issues)

## Créditos

SeriousAndroid se desarrolla sobre el trabajo de:

- [Croteam](https://github.com/Croteam-official/Serious-Engine) — motor Serious Engine original.
- [Colaboradores](CONTRIBUTORS.txt) — autores y colaboradores de las adaptaciones anteriores para Android.
- [Mauricio Narváez](https://github.com/mnarvaezl1999) — responsable del proyecto SeriousAndroid.
- Todos los colaboradores del motor original y sus adaptaciones posteriores.

## Licencia

SeriousAndroid conserva las licencias originales del código fuente y las atribuciones de terceros. Serious Engine se encuentra bajo la licencia GNU General Public License versión 2.

Consulta los archivos de licencia incluidos en el repositorio para conocer las condiciones aplicables.

Los recursos originales de los juegos, texturas, sonidos, música y demás contenido comercial no se distribuyen con este proyecto.

Serious Sam y sus marcas asociadas pertenecen a sus respectivos propietarios.

SeriousAndroid es un proyecto comunitario no oficial y no está afiliado ni respaldado por Croteam.

---

**SeriousAndroid — Jugabilidad clásica. Experiencia portátil moderna.**
