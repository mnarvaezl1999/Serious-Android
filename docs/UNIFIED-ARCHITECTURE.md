# Unified application — initial migration

This increment replaces the two product flavors with one app ID and namespace, `com.seriousandroid`. It is based on the supplied v1.05.3 source plus the controller monitor and three native build fixes. Those patches are prerequisites. The version number is intentionally unchanged until the new runtime is validated.

## Build and process boundaries

- `:app`: launcher, Android resources, input monitor, shared Java game UI and JNI declarations.
- `:runtime-tfe`: independent Android library module building `libSeriousSamTFE.so`, `FIRST_ENCOUNTER=ON`.
- `:runtime-tse`: independent Android library module building `libSeriousSamTSE.so`, `FIRST_ENCOUNTER=OFF`.
- `gradle/native-runtime.gradle`: shared NDK/CMake configuration; each module has its own build staging directory and generated config.h. No duplicate engine source checkout.
- `Serious-Engine`: shared C++ source, built statically into each variant-specific JNI library.
- Launcher runs in the default app process; TFE and TSE activities and their settings run in `:tfe` and `:tse`. They use the same UID but distinct memory/global variables. This is runtime separation, not a security sandbox. No process may change its selected engine.
- Settings are currently per-game SharedPreferences, not the future common INI mapping format. The controller diagnostic monitor runs independently in the default process.

## Data

Use `getObbDir()/sstfe` or `/sstse` for original GRO archives. Use `getExternalFilesDir(null)/sstfe` or `/sstse` for writable engine data, saves and loose Levels. JNI passes both paths into the engine. `InitStreams` scans both roots. The launcher uses the system document tree picker to copy original files; it does not download copyrighted assets or overwrite existing files. It detects the primary GRO only, not a complete data set or valid archive checksums. A partial import can be resumed; failed .part files are not used by the engine. Original files in the legacy application are not modified. Back up saves before uninstalling or changing the signing certificate.

## Build/install (Windows, PowerShell)

```powershell
.\gradlew.bat :app:assembleRelease -PdevSigning --no-configuration-cache --no-parallel --stacktrace
Get-ChildItem .\app\build\outputs\apk\release -Filter *.apk
```

`-PdevSigning` is only for a signed local test build. Without this property, configure your own signing.properties or the APK may be unsigned. The existing local SDK/NDK/JDK versions are retained; CMake and NDK versions are pinned to those used in the successful TFE build. Target SDK is explicitly set to 30 as a scoped-storage migration baseline, not the final modern Android/Play Store target. Use Release for native tests; Debug previously had engine assertion issues.

## Deliberate limits

- The inherited updater and cache downloader are removed from the application. No remote game data or APK downloads.
- The old TSE icon and banner are temporary; the final unified artwork and UI styling are separate work.
- The prebuilt Advanced/H3D libraries are not packaged in this increment: they depend on shared libEngine/libvorbis/libamp11lib while the unified runtimes use static linking. Their ABI and mod support require separate validation. The files remain in the repository.
- The dedicated server C++ target and earlier fix remain in the source; this APK builds the two gameplay JNI targets only. Standalone server packaging is separate.
- Existing gameplay key/axis mappings remain unchanged. In particular, the earlier monitor does not fix the legacy L2 handling. The new mapper and profile format are future increments.
- Legacy AppVeyor config has been removed. No automated releases are configured here.

## Acceptance checklist

1. `assembleRelease` succeeds; verify APK signature using apksigner.
2. Inspect APK: both libSeriousSamTFE.so and libSeriousSamTSE.so exist for arm64-v8a and armeabi-v7a.
3. Install on RP6; open launcher without data or storage-wide permission. Open controller monitor; test buttons, sticks, both triggers and D-pad.
4. Import each original folder separately, then launch TFE and TSE, checking menus, gameplay, audio and a save/load cycle.
5. Exit TFE to launcher, run TSE, exit and relaunch TFE. Verify no process mix-up and no data or preference crossover.
6. Verify game settings and monitor navigation in both processes; verify Android Home/resume and native game restart.
7. Test import cancellation, missing archive, wrong game folder, insufficient disk space and repeated import. No existing file should be overwritten.

No Android compilation or device test is implied by this source migration alone.
