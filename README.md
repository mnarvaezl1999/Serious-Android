# SeriousAndroid

<img src="app/src/main/res/drawable-nodpi/seriousandroid_logo.png" alt="SeriousAndroid" width="128">

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android)
![Architecture](https://img.shields.io/badge/Target-ARM64-blue)
![Language](https://img.shields.io/badge/Language-C%2B%2B-00599C?logo=cplusplus)
![Language](https://img.shields.io/badge/Language-Java-orange)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)
![Version](https://img.shields.io/badge/Version-0.5-yellow)
![ABI](https://img.shields.io/badge/ABI-ARM64%20%2F%20ARM32-blue)

**Classic gameplay. Modern handheld experience.**

[English](README.md) | [Español](README.es.md)

## About

SeriousAndroid is an open-source native Android port of Serious Sam Classic, based on Croteam's Serious Engine and previous open-source Android development. It focuses on modern handhelds, controller usability and long-term maintainability.

One APK (`com.seriousandroid`) runs both classic encounters using independent native runtimes and game directories. No emulation is required.

## Supported games

- Serious Sam Classic: The First Encounter (TFE).
- Serious Sam Classic: The Second Encounter (TSE).

The HD and XBLA editions are not supported targets.

## Development goals

- Native Android execution without emulation; ARM64 and ARM32 support.
- Shared JSON controller profiles, remapping, independent triggers, stick sensitivity and dead zones.
- Integrated, USB and Bluetooth gamepads; input monitor and profile import/export.
- Categorized **Port** settings in English and Spanish.
- Touch controls with Classic, Serious and Minimal skins, layout editor and automatic visibility.
- Controller navigation in NETRICSA, with discrete presses and digital/analog input deduplication.
- Graphics presets, internal resolution, FPS limits and a gameplay performance evaluator.
- Game archive import, integrity verification and repair.
- Continued frame pacing, device compatibility and automated GitHub Actions builds.

## Project status

**Version 0.5** is a personal-use release candidate. Earlier unified builds were compiled and tested on the Retroid Pocket 6. The latest input fixes and complete validation of both games and other controllers remain subject to device testing.

The current mapper supports one active physical controller and shares profiles between games. In **Port → Touch controls**, select **Auto** to hide the overlay when a controller is detected or used; Always/Never override this behavior. Existing preferences are retained. The editor temporarily shows controls; use it in a safe area because gameplay continues.

NETRICSA: D-pad up/down scrolls lines, left/right changes messages, L1/R1 changes categories and L2/R2 scrolls pages. A marks read and advances, X selects the next unread message, Y opens statistics and B/START closes it. The mapping is console-inspired, not an exact XBLA recreation.

In **Port → Graphics**, choose a preset and run the 30-second gameplay evaluator. Applying its recommendation requires confirmation. Performance depends on device and scene.

## Target devices

Development initially focuses on Android handhelds, particularly the Retroid Pocket 6 (RP6). Android 7.0 (API 24) is the configured minimum SDK; the supported ABI targets are `arm64-v8a` and `armeabi-v7a`.

Other handhelds, phones, tablets and external controllers require compatibility testing.

## Installation

SeriousAndroid requires legitimate original game files; commercial assets are not bundled. Install the **single** APK from [GitHub Releases](https://github.com/mnarvaezl1999/Serious-Android/releases) when published, or build it locally. Install updates using the same signing certificate, without uninstalling, to preserve data. Back up important files.

| Data | Location |
|---|---|
| Game archives | `Android/obb/com.seriousandroid/sstfe/` or `sstse/` |
| Writable game data | `Android/data/com.seriousandroid/files/sstfe/` or `sstse/` |
| Touch layouts | `MobileControls/TouchControls.json` within each writable game directory |
| Shared controller profiles | App-private `files/controller-profiles/`; use Export JSON |

Use the built-in importer rather than manually accessing restricted Android directories. It copies files and leaves the originals intact. Previous installations are not migrated automatically.

### Serious Sam Classic: The First Encounter

1. Obtain a legitimate copy of [the original game](https://store.steampowered.com/app/41050/Serious_Sam_Classic_The_First_Encounter/).
2. Locate its installation folder and copy all original `.gro` files and the `Levels` directory if present to a separate accessible folder on Android.
3. In the launcher, open **TFE → Game data → Import game folder** and select that folder.
4. Verify the game files. The launcher recognizes `1_00_a.gro` or `1_00c.gro` as the main archive; keep the original filename. The complete compatible file set is still required.
5. If necessary, close the game and repair the archives or replace the main archive with a valid original copy.
6. Select **Play**. Open **Port** from the launcher or **PORT** in the in-game options to configure the experience.

Example source folder (A edition, including optional localization files):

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

For the C edition, the main archive is `1_00c.gro` and the companion files may have different names. Include `Levels/` if present. These are illustrative layouts, not exhaustive manifests; do not mix archives from different editions.

### Serious Sam Classic: The Second Encounter

1. Obtain a legitimate copy of [the original game](https://store.steampowered.com/app/41060/Serious_Sam_Classic_The_Second_Encounter/).
2. Locate its installation folder and copy all original `.gro` files to a separate accessible folder on Android.
3. In the launcher, open **TSE → Game data → Import game folder** and select that folder.
4. Verify the game files. The launcher recognizes `SE1_00.gro` as the main archive; keep the original filename. The complete compatible file set is still required.
5. If necessary, close the game and repair the archives or replace the main archive with a valid original copy.
6. Select **Play**. Open **Port** from the launcher or **PORT** in the in-game options to configure the experience.

Example source folder:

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

File names and optional archives can vary by edition. Keep the complete original installation together; the importer does not download missing assets.

## Building from source

The current build environment uses JDK 17 and the updated Android Gradle toolchain. The project uses Gradle modules `app`, `runtime-tfe` and `runtime-tse` to build a unified APK. See [Unified architecture](docs/UNIFIED-ARCHITECTURE.md).

### Requirements

| Component | Version |
|---|---|
| JDK for Gradle | 17 |
| Gradle Wrapper | 8.9 |
| Android Gradle Plugin | 8.7.2 |
| Android SDK | API 30 (compile/target), API 24 (min) |
| Android NDK | 27.0.12077973 |
| CMake | 3.22.1 |
| Target architecture | arm64-v8a, armeabi-v7a |
| Build type | Release |

The NDK and CMake versions are pinned in `gradle/native-runtime.gradle`. The target SDK is retained for the current personal-use release.

### Clone the repository

```bash
git clone --recurse-submodules https://github.com/mnarvaezl1999/Serious-Android.git
cd Serious-Android
git submodule update --init --recursive
```

### Using Android Studio

1. Install [Android Studio](https://developer.android.com/studio) and open the repository.
2. Set Gradle JDK to 17 and install the SDK, NDK and CMake listed above.
3. Sync Gradle and select the unified `app` module; no separate TFE/TSE flavor is needed.
4. Run the build command below in the terminal and install the APK on your device.

### Using the command line

Install the SDK packages with JDK 17, set `sdk.dir` in `local.properties` to your actual SDK location, then build and test on Windows:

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

On Linux or macOS (not yet validated for this release):

```bash
./gradlew :app:assembleRelease -PdevSigning --no-configuration-cache --no-parallel --stacktrace
```

Generated APK location:

```text
app/build/outputs/apk/release/
```

### APK signing

`-PdevSigning` signs the local test APK with the Android debug certificate. Keep the same certificate for updates. For future public distribution, configure your own release key through `signing.properties` or supported environment variables, and omit `-PdevSigning`. A separate distribution key can be created with:

```bash
keytool -genkeypair -v -keystore release.keystore -alias seriousandroid -keyalg RSA -keysize 2048 -validity 10000
```

Keep keys and credentials outside Git. A new signing certificate cannot update an existing debug-signed installation directly; back up game data before any migration. Review target SDK requirements before public distribution; the current configuration is intended for sideloading.

### GitHub Actions

Automated unified APK builds and reproducible CI are planned. Follow [GitHub Actions](https://github.com/mnarvaezl1999/Serious-Android/actions) for workflow status and artifacts when configured.

## Roadmap

- [x] Create the SeriousAndroid fork and unify both native runtimes.
- [x] Implement independent project versioning and identity.
- [x] Integrate JSON profiles and physical controller mapping.
- [x] Implement the graphics presets and performance evaluator.
- [x] Add touch skins, layout editor and NETRICSA navigation.
- [x] Add game archive verification and repair.
- [ ] Validate version 0.5 on physical devices and publish the first stable release.
- [ ] Establish reproducible builds, CI and permanent release signing.
- [ ] Refine controller calibration, touch profiles, button combinations, haptics and frame pacing.
- [ ] Extend device compatibility and evaluate rendering improvements.
- [ ] Validate LAN and direct-IP multiplayer.
- [ ] Evaluate self-hosted dedicated servers and Android/PC crossplay (not verified).

## Contributing

Contributions, bug reports, suggestions and pull requests are welcome.

Include device model, Android version, game edition, app version, controller type, reproduction steps and relevant logs. For archive issues, attach the verification report rather than commercial game files.

[Report an issue](https://github.com/mnarvaezl1999/Serious-Android/issues)

## Credits

SeriousAndroid builds upon the work of:

- [Croteam](https://github.com/Croteam-official/Serious-Engine) — original Serious Engine.
- [Contributors](CONTRIBUTORS.txt) — previous Android port authors and contributors.
- [Mauricio Narváez](https://github.com/mnarvaezl1999) — SeriousAndroid project maintainer.
- All contributors to the original engine and subsequent ports.

## License

SeriousAndroid preserves the original source code licenses and third-party attributions. Serious Engine is licensed under the GNU General Public License version 2.

Refer to the license files included in the repository for the applicable terms.

Original game assets, textures, sounds, music and other commercial content are not distributed with this project.

Serious Sam and its associated trademarks belong to their respective owners.

SeriousAndroid is an unofficial community project and is not affiliated with or endorsed by Croteam.

---

**SeriousAndroid — Classic gameplay. Modern handheld experience.**
