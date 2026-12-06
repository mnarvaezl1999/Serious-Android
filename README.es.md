<p align="center"><img src="app/src/main/res/drawable-nodpi/seriousandroid_logo.png" alt="Logo de SeriousAndroid" width="144"></p>

# SeriousAndroid

**Jugabilidad clásica. Experiencia portátil moderna.**

![Versión](https://img.shields.io/badge/versión-0.5-yellow) ![Plataforma](https://img.shields.io/badge/plataforma-Android-3DDC84?logo=android) ![ABI](https://img.shields.io/badge/ABI-ARM64%20%2F%20ARM32-blue) ![Estado](https://img.shields.io/badge/estado-versión%20candidata-orange)

[English](README.md) · **Español** · [Versiones](https://github.com/mnarvaezl1999/Serious-Android/releases) · [Problemas](https://github.com/mnarvaezl1999/Serious-Android/issues)

SeriousAndroid es un port nativo no oficial de código abierto de Serious Sam Classic para Android, basado en Serious Engine de Croteam y en el trabajo previo de código abierto para Android. Una sola aplicación ejecuta ambos encuentros, con motores nativos y datos independientes. El desarrollo se centra en consolas portátiles Android, especialmente la Retroid Pocket 6 (RP6), sin emulación.

## Juegos compatibles

| Juego | Archivo principal reconocido por el lanzador |
| --- | --- |
| Serious Sam Classic: The First Encounter (TFE) | `1_00_a.gro` o `1_00c.gro` |
| Serious Sam Classic: The Second Encounter (TSE) | `SE1_00.gro` |

Un archivo principal reconocido no constituye una instalación completa. Se necesitan los archivos originales compatibles de PC; los recursos comerciales no están incluidos. Las ediciones HD y XBLA no son objetivos de compatibilidad.

## Funciones de la versión 0.5

| Área | Implementación actual |
| --- | --- |
| Lanzador unificado | Dos juegos en un APK; motores, datos y partidas independientes |
| Datos del juego | Selector de carpetas de Android, importación, comprobación CRC, reparación y reemplazo individual del archivo principal |
| Mandos físicos | Captura de botones y ejes, perfiles JSON compartidos, importación/exportación, zona muerta, sensibilidad e inversión de ejes |
| Controles táctiles | Skins Clásico, Serious y Minimalista; mover, redimensionar, añadir o eliminar botones; visibilidad automática, Siempre o Nunca |
| NETRICSA | Navegación de mensajes, categorías y páginas con mando; deduplicación de botones y ejes, una acción por pulsación |
| Gráficos | Presets, resolución interna, ajustes de texturas y efectos, límite FPS y evaluación de 30 segundos de juego |
| Configuración del Port | Categorías independientes para mando físico, controles táctiles, gráficos, pantalla, asistencia de apuntado, entradas adicionales y diagnóstico |
| Idiomas | Interfaz del port en español e inglés; el texto original del juego depende de los recursos instalados |

**Estado:** 0.5 es una versión candidata para uso personal. Un APK anterior se ha compilado y probado en la RP6. Los últimos cambios de entrada, otros mandos, la compatibilidad completa de los juegos y el rendimiento requieren pruebas físicas. Consulta la sección Versiones para ver las compilaciones publicadas; este README no implica que se haya subido ya un nuevo APK.

## Instalación y primer inicio

1. Instala el APK de SeriousAndroid (`com.seriousandroid`). El mínimo configurado es Android 7.0 / API 24; la compatibilidad efectiva depende del dispositivo.
2. Copia los `.gro` originales de PC de cada juego a su propia carpeta accesible desde Android. Incluye la carpeta `Levels` original de TFE si tu instalación la contiene.
3. En el lanzador, selecciona **Importar carpeta del juego** para el juego correspondiente, elige su carpeta y autoriza el acceso. La importación copia los archivos; no elimina el origen.
4. Abre **Datos del juego → Verificar archivos del juego**. Repara o reemplaza el archivo principal si es necesario. Cierra el juego antes de reparar sus datos.
5. Selecciona **Jugar**. Para configurar controles o gráficos, abre **Port** en el lanzador o **PORT** en las opciones internas del juego.

Instala las actualizaciones sobre el APK existente con el mismo certificado de firma para conservar los datos. Las partidas y ajustes de otros ports no se migran automáticamente. Haz copia de seguridad de tus datos importantes antes de cambiar la instalación.

### Estructura de almacenamiento

| Datos | Ubicación |
| --- | --- |
| Archivos originales | `Android/obb/com.seriousandroid/{sstfe,sstse}/` |
| Datos modificables y partidas | `Android/data/com.seriousandroid/files/{sstfe,sstse}/` |
| Distribución táctil | `MobileControls/TouchControls.json` dentro de la carpeta modificable de cada juego |
| Perfiles físicos compartidos | `files/controller-profiles/` privado de la app; usa Exportar JSON para respaldarlos |

Android puede restringir el acceso directo a las carpetas de la aplicación; utiliza las herramientas integradas de importación y exportación.

## Controles

- **Port → Mando físico:** selecciona un dispositivo, asigna una acción pulsando un botón o moviendo un eje, calibra y guarda. Los perfiles se comparten entre ambos juegos; el mapper actual de juego utiliza un mando activo.
- **Port → Controles táctiles:** selecciona **Automático** para ocultar los controles cuando se detecte o utilice un mando. Reaparecen al desconectarlo; **Siempre** y **Nunca** prevalecen sobre Automático. Se conservan las preferencias anteriores, por lo que debes seleccionar Automático manualmente si tu instalación estaba en Siempre. La visibilidad se configura por separado para cada juego.
- **Editar distribución táctil:** abre el editor desde Port y regresa a la partida. Los controles permanecen visibles mientras editas. Mueve, redimensiona o añade botones y guarda; cada juego tiene su propia distribución.
- **NETRICSA:** cruceta izquierda/derecha cambia mensajes, arriba/abajo desplaza líneas; L1/R1 cambia categoría; L2/R2 y el stick derecho desplazan páginas. A marca como leído y avanza, X selecciona el siguiente mensaje no leído, Y abre estadísticas y B/START cierra. La navegación usa pulsaciones discretas sin repetición automática. Es una adaptación inspirada en consolas, no una réplica exacta de XBLA.

## Gráficos

Elige un preset en **Port → Gráficos**. Empieza con Calidad a 60 FPS en la RP6 y prueba una zona exigente. El evaluador mide los intervalos reales de fotogramas durante 30 segundos de juego y sugiere un preset; aplicar la sugerencia requiere confirmación. Los resultados dependen del juego, el dispositivo y la escena.

## Compilación desde el código fuente

| Componente | Configuración |
| --- | --- |
| JDK | 17 |
| Gradle Wrapper / AGP | 8.9 / 8.7.2 |
| Android SDK | compile/target 30; min 24 |
| NDK / CMake | 27.0.12077973 / 3.22.1 |
| ABI | `arm64-v8a`, `armeabi-v7a` |

Clona este repositorio, ábrelo en Android Studio, instala las versiones configuradas de SDK/NDK/CMake y sincroniza Gradle. En Windows:

```powershell
.\gradlew.bat :app:assembleRelease -PdevSigning --no-configuration-cache --no-parallel --stacktrace
```

En Linux/macOS, utiliza `./gradlew` con los mismos argumentos si tienes configurado el entorno; estos sistemas no se han verificado aquí. El APK se genera en `app/build/outputs/apk/release/`. Para pruebas locales, `-PdevSigning` usa el certificado local de depuración de Android. El SDK objetivo actual está destinado a instalación manual; no implica que cumpla las condiciones de Google Play. Conserva el mismo certificado para actualizaciones. Para distribuir, utiliza tu propia clave de release y revisa por separado los requisitos de SDK y firma. No subas claves, credenciales, archivos GRO comerciales ni partidas personales.

Ejecuta las pruebas unitarias Java en Windows:

```powershell
.\gradlew.bat :app:testReleaseUnitTest -PdevSigning --no-configuration-cache --no-parallel
```

Consulta la [arquitectura unificada](docs/UNIFIED-ARCHITECTURE.md) para conocer el diseño de los motores. El CI automatizado y la firma de distribución permanente todavía no están establecidos.

## Hoja de ruta

- **0.5 — estabilidad:** validar ambos juegos, entradas, distribuciones táctiles, gráficos y recuperación de datos en dispositivos físicos.
- **Siguiente etapa:** perfeccionar mapper y calibración, estabilidad de fotogramas, perfiles táctiles y compatibilidad; establecer compilaciones reproducibles y CI.
- **Red a futuro:** validar LAN y conexión directa por IP; después evaluar servidores dedicados autohospedados y crossplay entre Android y PC. La compatibilidad multiplataforma todavía no está verificada ni garantizada.

## Contribuciones

Reporta problemas incluyendo versión de la app, edición del juego, modelo del dispositivo, versión de Android, tipo de mando, pasos de reproducción y registros pertinentes. Para problemas de archivos adjunta el informe de verificación, no recursos comerciales. Las contribuciones son bienvenidas en el [repositorio del proyecto](https://github.com/mnarvaezl1999/Serious-Android).

## Créditos y licencia

- [Mauricio Narváez](https://github.com/mnarvaezl1999) — responsable de SeriousAndroid.
- [Croteam](https://github.com/Croteam-official/Serious-Engine) — motor Serious Engine original.
- [Colaboradores](CONTRIBUTORS.txt) — autores y colaboradores de los ports anteriores para Android.

El proyecto conserva los avisos originales de autoría y las atribuciones de terceros. Serious Engine se distribuye bajo la [GNU GPL v2](Serious-Engine/LICENSE); consulta las licencias incluidas para otros componentes. No se distribuyen los recursos comerciales originales. Serious Sam y sus marcas pertenecen a sus respectivos propietarios. SeriousAndroid no está afiliado ni respaldado por Croteam.
