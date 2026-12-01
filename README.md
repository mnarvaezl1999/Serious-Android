# SeriousAndroid

![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android)
![Architecture](https://img.shields.io/badge/Target-ARM64-blue)
![Language](https://img.shields.io/badge/Language-C%2B%2B-00599C?logo=cplusplus)
![Language](https://img.shields.io/badge/Language-Java-orange)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow)

**Classic gameplay. Modern handheld experience.**

[English](README.md) | [Español](README.es.md)

## About

SeriousAndroid is an open-source native Android port of Serious Sam Classic, based on Croteam's Serious Engine and the previous Android ports developed by Aarcangeli and Skyrimus.

The project aims to improve the original Android experience with advanced controller support, handheld gaming optimizations, improved usability, and long-term maintainability.

SeriousAndroid targets both classic encounters through a single codebase and separate Android applications.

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

Previous controller prototypes were developed and compiled for the Retroid Pocket 6. Their integration into this repository and full validation across both games are in progress.

The initial development baseline is Skyrimus's v1.05.3 release.

## Target devices

Development initially focuses on Android handheld gaming devices, particularly the Retroid Pocket 6.

Additional Android handhelds, smartphones, tablets and external controllers may be supported as compatibility testing progresses.

## Installation

SeriousAndroid requires the original game files. Commercial game assets are not included in this repository.

APK downloads will be available through the [GitHub Releases](https://github.com/mnarvaezl1999/Serious-Android/releases) page once builds are published.

### Serious Sam Classic: The First Encounter

1. Obtain a legitimate copy of [Serious Sam Classic: The First Encounter](https://store.steampowered.com/app/41050/Serious_Sam_Classic_The_First_Encounter/).
2. Locate the original game installation directory.
3. Download and install the corresponding TFE APK from GitHub Releases, when available.
4. Create a directory named `SeriousSamTFE` in your Android device's shared storage.
5. Copy all `.gro` files and the `Levels` directory from the original game installation.

Expected game files:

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

6. Launch the game.
7. Grant storage access if requested.

### Serious Sam Classic: The Second Encounter

1. Obtain a legitimate copy of [Serious Sam Classic: The Second Encounter](https://store.steampowered.com/app/41060/Serious_Sam_Classic_The_Second_Encounter/).
2. Locate the original game installation directory.
3. Download and install the corresponding TSE APK from GitHub Releases, when available.
4. Create a directory named `SeriousSamTSE` in your Android device's shared storage.
5. Copy all `.gro` files from the original game installation.

Expected game files:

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

6. Launch the game.
7. Grant storage access if requested.

## Building from source

### Requirements

The initial build environment retains the legacy toolchain used by previous controller prototypes.

| Component | Version |
|---|---|
| JDK for Gradle | 8 |
| JDK for SDK Manager | 17 |
| Gradle Wrapper | 5.6.4 |
| Android SDK | API 28 |
| Android Build Tools | 28.0.3 |
| Android NDK | 19.2.5345600 |
| CMake | 3.10.2.4988404 |
| Target architecture | arm64-v8a |
| Build type | Release |

The build configuration is subject to change as development progresses.

### Clone the repository

```bash
git clone --recurse-submodules https://github.com/mnarvaezl1999/Serious-Android.git
cd Serious-Android
git submodule update --init --recursive
```

### Using Android Studio

1. Install [Android Studio](https://developer.android.com/studio).
2. Open the cloned repository.
3. Configure the project to use JDK 8 for Gradle.
4. Install the required Android SDK, NDK and CMake packages.
5. Select the appropriate TFE or TSE build variant.
6. Connect an Android device with USB debugging enabled.
7. Build and run the application.

A compatible Android Studio version may be required due to the legacy Gradle configuration.

### Using the command line

Download the Android SDK Command-line Tools and install the required packages using JDK 17.

```bash
sdkmanager "platforms;android-28" "build-tools;28.0.3" "ndk;19.2.5345600" "cmake;3.10.2.4988404" "platform-tools"
```

Accept the Android SDK licenses:

```bash
sdkmanager --licenses
```

Create a `local.properties` file in the repository root.

Example for Windows:

```properties
sdk.dir=C:/AndroidSDK
ndk.dir=C:/AndroidSDK/ndk/19.2.5345600
cmake.dir=C:/AndroidSDK/cmake/3.10.2.4988404
```

Adjust these paths to match your local installation.

Use a dedicated SDK directory if newer SDK packages cause compatibility issues with the legacy Android Gradle plugin.

Switch to JDK 8 before executing Gradle.

Build both games on Linux or macOS:

```bash
bash gradlew :app:assembleTFERelease :app:assembleTSERelease --no-daemon --stacktrace
```

On Windows:

```cmd
gradlew.bat :app:assembleTFERelease :app:assembleTSERelease --no-daemon --stacktrace
```

Generated APKs should be located under:

```text
app/build/outputs/apk/
```

### APK signing

Release APKs intended for distribution must be signed.

A signing key can be generated using:

```bash
keytool -genkeypair -v -keystore release.keystore -alias seriousandroid -keyalg RSA -keysize 2048 -validity 10000
```

Configure the signing credentials through the supported Gradle signing configuration.

Keep signing keys and credentials outside version control. Future application updates must use a compatible signing certificate.

### GitHub Actions

Automated builds are planned to generate independent ARM64 APKs for TFE and TSE directly from this repository.

Build status and artifacts will be available through [GitHub Actions](https://github.com/mnarvaezl1999/Serious-Android/actions) once continuous integration is configured.

## Roadmap

- [x] Create the SeriousAndroid fork.
- [ ] Integrate the existing controller mapper into the source code.
- [ ] Establish reproducible ARM64 builds.
- [ ] Implement independent project versioning.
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
- [Aarcangeli](https://github.com/aarcangeli/Serious-Sam-Android) — Android port.
- [Skyrimus](https://github.com/Skyrimus/Serious-Sam-Android) — Continued Android development.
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
