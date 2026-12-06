# SeriousAndroid

<img src="app/src/main/res/drawable-nodpi/seriousandroid_logo.png" alt="SeriousAndroid" width="128">

**0.5 — Versión candidata para uso personal**

![Platform](https://img.shields.io/badge/Plataforma-Android-3DDC84?logo=android)
![Architecture](https://img.shields.io/badge/Objetivo-ARM32%20%2F%20ARM64-blue)
![Language](https://img.shields.io/badge/Lenguaje-C%2B%2B-00599C?logo=cplusplus)
![Language](https://img.shields.io/badge/Lenguaje-Java-orange)
![Status](https://img.shields.io/badge/Estado-En%20desarrollo-yellow)

**Jugabilidad clásica. Experiencia portátil moderna.**

[English](README.md) | [Español](README.es.md)

## Acerca del proyecto

SeriousAndroid es un port nativo de código abierto de Serious Sam Classic para Android, basado en el Serious Engine de Croteam y en las adaptaciones anteriores de código abierto para Android (véase [colaboradores](CONTRIBUTORS.txt)).

El proyecto busca mejorar la experiencia original en Android mediante controles avanzados, optimizaciones para consolas portátiles, mejoras de usabilidad y mantenimiento a largo plazo.

SeriousAndroid está orientado a ambos encuentros clásicos mediante un único APK, con dos motores nativos y datos independientes.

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

La versión 0.5 integra perfiles JSON compartidos, calibración de mandos, presets gráficos, evaluador de rendimiento, skins y editor táctil, navegación NETRICSA y verificación de archivos GRO. La validación completa en la RP6 sigue pendiente.

## Dispositivos objetivo

El desarrollo se centra inicialmente en consolas portátiles Android, especialmente en la Retroid Pocket 6.

La compatibilidad con otras consolas portátiles, teléfonos inteligentes, tabletas y mandos externos se ampliará conforme avancen las pruebas.

## Instalación

Instala el único APK de SeriousAndroid (`com.seriousandroid`). No incluye los archivos comerciales originales de los juegos.

1. Copia los archivos `.gro` de cada instalación original de PC a una carpeta accesible y separada en Android. Para TFE copia también `Levels`.
2. Abre SeriousAndroid, selecciona **Importar carpeta del juego** para el juego correspondiente y elige la carpeta con sus datos originales, no la raíz del almacenamiento.
3. Cuando finalice la importación, selecciona **Jugar**. El lanzador comprueba `1_00_a.gro` o `1_00c.gro` (TFE) o `SE1_00.gro` (TSE); se requiere el conjunto completo de archivos originales.
4. Utiliza **Monitor de mandos** desde el lanzador, incluso sin datos de los juegos.

Los datos originales se guardan en `Android/obb/com.seriousandroid/sstfe` y `sstse`. Las partidas y los datos modificables se guardan en `Android/data/com.seriousandroid/files/sstfe` y `sstse`. Las instalaciones anteriores no se eliminan ni migran automáticamente.

## Compilación desde el código fuente

| Componente | Versión |
|---|---|
| JDK | 17 |
| Gradle Wrapper | 8.9 |
| Android Gradle Plugin | 8.7.2 |
| Android SDK (compile/target) | 30 |
| Android NDK | 27.0.12077973 |
| CMake | 3.22.1 |
| Arquitecturas | arm64-v8a, armeabi-v7a |
| Tipo de compilación | Release |

Abre el repositorio en Android Studio y sincroniza Gradle. En Windows compila el APK unificado:

```powershell
.\gradlew.bat :app:assembleRelease -PdevSigning --no-configuration-cache --no-parallel --stacktrace
```

`-PdevSigning` usa el certificado local de depuración de Android para pruebas de instalación; no es una clave de distribución. Para una firma permanente configura tu propio `signing.properties` (consulta el ejemplo) y omite `-PdevSigning`. Conserva las claves privadas y credenciales fuera de Git. Utiliza el mismo certificado para futuras actualizaciones.

El APK se genera en `app/build/outputs/apk/release/`. Las dos bibliotecas nativas se compilan desde el mismo motor mediante módulos Gradle independientes. Consulta [la arquitectura unificada](docs/UNIFIED-ARCHITECTURE.md) para conocer las limitaciones y las pruebas pendientes. Se ha retirado la configuración de CI heredada; la compilación automatizada propia sigue pendiente.

## Hoja de ruta

- [x] Crear el fork SeriousAndroid.
- [x] Integrar perfiles JSON y mapper de mandos físicos.
- [ ] Establecer compilaciones ARM64 reproducibles.
- [x] Implementar un sistema de versiones independiente.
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
- [Colaboradores](CONTRIBUTORS.txt) — Desarrollo previo y contribuciones para Android.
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
