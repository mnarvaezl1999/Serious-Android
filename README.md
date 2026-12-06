# SeriousAndroid

<img src="app/src/main/res/drawable-nodpi/seriousandroid_logo.png" alt="SeriousAndroid" width="128">

**0.5 — Personal release candidate**

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android)
![Architecture](https://img.shields.io/badge/Target-ARM32%20%2F%20ARM64-blue)
![Language](https://img.shields.io/badge/Language-C%2B%2B-00599C?logo=cplusplus)
![Language](https://img.shields.io/badge/Language-Java-orange)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)

**Classic gameplay. Modern handheld experience.**

[English](README.md) | [Español](README.es.md)

## About

SeriousAndroid is an open-source native Android port of Serious Sam Classic, based on Croteam's Serious Engine and the previous open-source Android ports (see [contributors](CONTRIBUTORS.txt)).

The project aims to improve the original Android experience with advanced controller support, handheld gaming optimizations, improved usability, and long-term maintainability.

SeriousAndroid targets both classic encounters through a single APK with two independent native runtimes and separate game data.

## Supported games

- Serious Sam Classic: The First Encounter (TFE)
- Serious Sam Classic: The Second Encounter (TSE)

## Development goals

- Native Android execution without emulation.
- ARM64 support.
- Advanced physical controller mapping.
- Customizable analog stick sensitivity and dead zones.
- Independent controller profiles.
- Configurable triggers and response curves.
- Improved gamepad navigation.
- Gyroscope and vibration support where available.
- Support for integrated, USB and Bluetooth controllers.
- Graphics and performance improvements.
- Compatibility with original game assets.
- English and Spanish interface support.
- Automated builds through GitHub Actions.

## Project status

SeriousAndroid is currently under development.

Version 0.5 integrates shared JSON controller profiles, calibration, graphics presets, a performance evaluator, touch skins and layout editing, NETRICSA navigation and GRO verification. Full RP6 device validation is still pending.

## Target devices

Development initially focuses on Android handheld gaming devices, particularly the Retroid Pocket 6.

Additional Android handhelds, smartphones, tablets and external controllers may be supported as compatibility testing progresses.

## Installation

Install the single SeriousAndroid APK (`com.seriousandroid`). The original commercial game files are not bundled.

1. Copy each original PC game installation's `.gro` files to a separate accessible Android folder. For TFE also copy the `Levels` directory.
2. Open SeriousAndroid and select **Import game folder** for the appropriate game. Choose the folder containing its original data, not the Android storage root.
3. When import completes, select **Play**. The launcher checks for `1_00_a.gro` or `1_00c.gro` (TFE) or `SE1_00.gro` (TSE); the complete original file set is still required.
4. Use **Controller monitor** from the launcher to test input without game data.

Game data is stored under `Android/obb/com.seriousandroid/sstfe` and `sstse`. Saves and writable engine files use `Android/data/com.seriousandroid/files/sstfe` and `sstse`. Existing legacy game installations are not deleted or migrated automatically.

## Building from source

| Component | Version |
|---|---|
| JDK | 17 |
| Gradle Wrapper | 8.9 |
| Android Gradle Plugin | 8.7.2 |
| Android SDK (compile/target) | 30 |
| Android NDK | 27.0.12077973 |
| CMake | 3.22.1 |
| Architectures | arm64-v8a, armeabi-v7a |
| Build type | Release |

Open the repository in Android Studio and sync Gradle, then build the unified APK on Windows:

```powershell
.\gradlew.bat :app:assembleRelease -PdevSigning --no-configuration-cache --no-parallel --stacktrace
```

`-PdevSigning` uses the local Android debug certificate for installation tests. It is not a distribution key. For a permanent release, configure your own `signing.properties` (see the example) and omit `-PdevSigning`. Keep credentials and private keys outside Git. Use the same certificate for future updates.

The APK is generated in `app/build/outputs/apk/release/`. Both native libraries are built from the same engine source in separate Gradle modules. See [Unified architecture](docs/UNIFIED-ARCHITECTURE.md) for current limitations and acceptance tests. Legacy CI settings have been removed; new automated builds remain pending.

## Roadmap

- [x] Create the SeriousAndroid fork.
- [x] Integrate JSON profiles and physical controller mapper.
- [ ] Establish reproducible ARM64 builds.
- [x] Implement independent project versioning.
- [ ] Configure permanent APK signing.
- [ ] Improve controller mapping and calibration.
- [ ] Improve controller-based menu navigation.
- [ ] Implement enhanced haptic feedback.
- [ ] Improve graphics configuration.
- [ ] Optimize performance and frame pacing.
- [ ] Extend Android device compatibility.
- [ ] Evaluate modern rendering technologies.
- [ ] Publish the first stable release.

## Contributing

Contributions, bug reports, suggestions and pull requests are welcome.

When reporting an issue, please include your device model, Android version, game edition, application version and steps to reproduce the problem.

[Report an issue](https://github.com/mnarvaezl1999/Serious-Android/issues)

## Credits

SeriousAndroid builds upon the work of:

- [Croteam](https://github.com/Croteam-official/Serious-Engine) — Original Serious Engine.
- [Contributors](CONTRIBUTORS.txt) — Previous Android development and contributions.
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
