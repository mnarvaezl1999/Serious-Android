<p align="center"><img src="app/src/main/res/drawable-nodpi/seriousandroid_logo.png" alt="SeriousAndroid logo" width="144"></p>

# SeriousAndroid

**Classic gameplay. Modern handheld experience.**

![Version](https://img.shields.io/badge/version-0.5-yellow) ![Platform](https://img.shields.io/badge/platform-Android-3DDC84?logo=android) ![ABI](https://img.shields.io/badge/ABI-ARM64%20%2F%20ARM32-blue) ![Status](https://img.shields.io/badge/status-release%20candidate-orange)

**English** · [Español](README.es.md) · [Releases](https://github.com/mnarvaezl1999/Serious-Android/releases) · [Issues](https://github.com/mnarvaezl1999/Serious-Android/issues)

SeriousAndroid is an unofficial open-source native Android port of Serious Sam Classic, based on Croteam's Serious Engine and previous open-source Android work. One application runs both encounters, with independent native runtimes and game data. Development focuses on handheld Android devices, particularly the Retroid Pocket 6 (RP6), without emulation.

## Supported games

| Game | Main archive recognized by the launcher |
| --- | --- |
| Serious Sam Classic: The First Encounter (TFE) | `1_00_a.gro` or `1_00c.gro` |
| Serious Sam Classic: The Second Encounter (TSE) | `SE1_00.gro` |

A recognized main archive is not a complete installation. Supply the original compatible PC game files; commercial game assets are not included. HD and XBLA editions are not supported targets.

## Features in 0.5

| Area | Current implementation |
| --- | --- |
| Unified launcher | Two games in one APK; separate runtimes, game data and saves |
| Game data | Android folder picker, archive import, CRC checks, repair and individual main-archive replacement |
| Physical controls | Button and axis capture, shared JSON profiles, import/export, dead zone, sensitivity and axis inversion |
| Touch controls | Classic, Serious and Minimal skins; move, resize, add or remove buttons; automatic visibility, Always or Never |
| NETRICSA | Controller navigation for messages, categories and text pages; key/axis deduplication and one action per press |
| Graphics | Presets, internal resolution, texture/effect settings, FPS cap and 30-second gameplay performance evaluation |
| Port settings | Separate categories for physical controls, touch, graphics, display, aim assist, additional input and diagnostics |
| Localization | English and Spanish port interface; original game text depends on installed assets |

**Status:** 0.5 is a personal-use release candidate. An earlier APK has been built and tested on the RP6. The latest input changes, other controllers, full game compatibility and performance still require device testing. Check the Releases page for published builds; this README does not imply that a new APK has already been uploaded.

## Installation and first run

1. Install the SeriousAndroid APK (`com.seriousandroid`). Android 7.0 / API 24 or later is the configured minimum; actual compatibility varies by device.
2. Copy each original PC game's `.gro` files to its own folder accessible to Android. Include the original `Levels` folder for TFE if supplied by your installation.
3. In the launcher, select **Import game folder** for the corresponding game, choose its folder and grant access. Import copies the files; it does not delete the source.
4. Open **Game data → Verify game files**. Use repair or replace the main archive if needed. Close the running game before repairing it.
5. Select **Play**. To configure controls or graphics, open **Port** in the launcher or **PORT** in the in-game options menu.

Install an update over the existing APK with the same signing certificate to preserve data. Previous ports' saves and settings are not automatically migrated. Back up important data before changing installations.

### Storage layout

| Data | Location |
| --- | --- |
| Original game archives | `Android/obb/com.seriousandroid/{sstfe,sstse}/` |
| Writable game data and saves | `Android/data/com.seriousandroid/files/{sstfe,sstse}/` |
| Touch layout | `MobileControls/TouchControls.json` inside each writable game directory |
| Shared physical profiles | App-private `files/controller-profiles/`; use Export JSON for backups |

Android may restrict direct access to the app's directories; use the built-in importer/exporter instead.

## Controls

- **Port → Physical controller:** select a device, assign an action by pressing a button or moving an axis, calibrate and save. Profiles are shared by both games; the current gameplay mapper uses one active controller.
- **Port → Touch controls:** select **Auto** to hide the overlay when a controller is detected or used. It returns after disconnection; **Always** and **Never** override Auto. Existing preferences are preserved, so select Auto manually if an older install is set to Always. Visibility is configured separately for each game.
- **Edit touch layout:** open it from Port and return to gameplay. The overlay remains visible while editing. Move, resize or add buttons and save; each game has its own layout.
- **NETRICSA:** D-pad left/right changes messages, up/down scrolls lines; L1/R1 changes category; L2/R2 and the right stick scroll pages. A marks read and advances, X selects the next unread message, Y opens statistics, B/START closes it. Navigation uses discrete presses rather than automatic repeats. The mapping is console-inspired, not an exact XBLA recreation.

## Graphics

Choose a preset in **Port → Graphics**. Start with Quality at 60 FPS on the RP6, then test in a demanding gameplay area. The evaluator measures actual frame timing during 30 seconds of gameplay and suggests a preset; applying the suggestion requires confirmation. Results depend on the game, device and scene.

## Build from source

| Component | Configuration |
| --- | --- |
| JDK | 17 |
| Gradle wrapper / AGP | 8.9 / 8.7.2 |
| Android SDK | compile/target 30; min 24 |
| NDK / CMake | 27.0.12077973 / 3.22.1 |
| ABI | `arm64-v8a`, `armeabi-v7a` |

Clone this repository, open it in Android Studio, install the configured SDK/NDK/CMake versions and sync Gradle. On Windows:

```powershell
.\gradlew.bat :app:assembleRelease -PdevSigning --no-configuration-cache --no-parallel --stacktrace
```

On Linux/macOS, use `./gradlew` with the same arguments if the build environment is configured; those hosts have not been verified here. The output is in `app/build/outputs/apk/release/`. For local tests, `-PdevSigning` uses the local Android debug certificate. The current SDK target is intended for sideloading; it is not a claim of Play Store eligibility. Keep the signing key consistent for updates. For distribution, use your own release key and review the SDK and signing requirements separately. Do not commit keys, credentials, commercial GROs or personal save files.

Run Java unit tests on Windows:

```powershell
.\gradlew.bat :app:testReleaseUnitTest -PdevSigning --no-configuration-cache --no-parallel
```

See [Unified architecture](docs/UNIFIED-ARCHITECTURE.md) for the runtime design. Automated CI and permanent release signing are not yet established.

## Roadmap

- **0.5 — stability:** validate both games, input, touch layouts, graphics and data recovery on physical hardware.
- **Next:** refine controller mapping and calibration, frame pacing, touch profiles and compatibility; establish reproducible builds and CI.
- **Future networking:** validate LAN and direct-IP play, then evaluate dedicated self-hosted servers and Android/PC crossplay. Cross-platform compatibility is not yet verified or promised.

## Contributing

Report issues with the app version, game edition, device model, Android version, controller type, reproduction steps and relevant logs. For archive problems, attach the verification report, not commercial files. Contributions are welcome through the [project repository](https://github.com/mnarvaezl1999/Serious-Android).

## Credits and license

- [Mauricio Narváez](https://github.com/mnarvaezl1999) — SeriousAndroid maintainer.
- [Croteam](https://github.com/Croteam-official/Serious-Engine) — original Serious Engine.
- [Contributors](CONTRIBUTORS.txt) — previous Android port authors and contributors.

The project preserves original copyright notices and third-party attributions. Serious Engine is licensed under the [GNU GPL v2](Serious-Engine/LICENSE); see the repository's license notices for other components. Original commercial assets are not distributed. Serious Sam and associated trademarks belong to their respective owners. SeriousAndroid is not affiliated with or endorsed by Croteam.
