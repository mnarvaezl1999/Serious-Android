# Universal Input System — initial audit

Scope: initial source audit of Serious-Android-master.zip (before the unified package migration). The monitor now lives under `com.seriousandroid.input`. This is a source inventory, not a runtime test. The monitor reads Android events independently of the game. It does not persist mappings or change native controls.

## Existing input bridge

- `MainActivity.dispatchGenericMotionEvent`: fixed X/Y and Z/RZ sticks; R2 from RTRIGGER positive, L2 from RTRIGGER negative (not portable); HAT axes translated to DPAD key codes.
- `MainActivity.dispatchKeyEvent`: keyboard/gamepad and state-dependent menu/console/computer handling.
- `MainActivity.MyBtnListener`: touch buttons use `nTouchKeyEvent`; touch motion uses `shiftAxisValue`; virtual stick uses `setAxisValue`.
- `Serious-Engine/Sources/AndroidBindings/bindings.cpp`: native key and touch switches write `g_cb.g_IncomingControls`.
- `Serious-Engine/Sources/AndroidAdapters/playerCommons.h`: native control data structure.
- `Entities/Player.es` and `EntitiesMP/Player.es`: consume native player controls. Audit semantics and differences before exposing new mappings.
- `NativeEvents.GameState`: LOADING, INTRO, MENU, DEMO, CONSOLE, COMPUTER, NORMAL, QUIT_SCREEN.

## Verified bridge inventory (not yet the complete ActionRegistry)

| Proposed stable action | Existing JNI touch name or bridge |
| --- | --- |
| combat.fire | Fire |
| interaction.use | Use |
| combat.previous_weapon | PrevWeapon |
| combat.next_weapon | NextWeapon |
| combat.last_weapon | Flip (verify gameplay semantics) |
| combat.serious_bomb | SeriousBomb (availability per game/mode pending) |
| combat.reload | Reload (availability per game/weapon pending) |
| movement.jump | Jump |
| movement.crouch | Crouch |
| interaction.netricsa | Computer |
| ui.tab_info | Tab |
| interaction.drop_money | DropMoney (availability pending) |
| system.start | Start (toggles console in SeriousSam.cpp:setControls, not pause) |
| movement.forward/back/left/right | nDispatchKeyEvent: W/S/A/D |
| movement.strafe, movement.forward_axis | setAxisValue: 1, 2 |
| camera.vertical, camera.horizontal | setAxisValue: 6, 7; shiftAxisValue for relative input |
| system.quick_save | gam_bQuickSave=1; existing MainActivity method |
| system.quick_load | gam_bQuickLoad=1; existing MainActivity method |
| system.pause | sam_bMenu=1; existing MainActivity method |
| system.console | ToggleConsole(); existing MainActivity method |

The native `PlayerControls` structure already declares `bSelectWeapon[MAX_WEAPONS+1]`, `bWalk`, `bCenterView`, `b3rdPersonView`, `bSniperZoomIn`, `bSniperZoomOut`, `bUseOrComputer`, turn/look and banking flags. These are candidates, not yet exposed by the JNI touch switch. Trace consumption and game-specific weapon IDs before mapping them. Multiplayer actions and menu navigation also require further verification. Do not invent bridge commands. Release Java UTF strings in nTouchKeyEvent in a later bridge change; current function acquires them without release.

## Monitor acceptance checklist

1. Build the unified signed Release APK and install it (back up data first if certificate differs).
2. Open Controller monitor from the launcher, or Options > Android port settings > Controller monitor in either game.
3. Verify integrated controller and USB/Bluetooth controller enumeration; note device names and VID/PID.
4. Test buttons DOWN/UP, both sticks, L2/R2 independently, D-pad and stick clicks. Check whether a trigger emits both key and axis events.
5. Connect and disconnect an external controller while the monitor is visible. The device list should refresh.
6. Close via the button, Android Back or Escape. Verify gameplay still uses original mappings.

The monitor displays the latest button event and latest joystick sample separately, not a complete event history. The ranges reported by Android are not a calibrated profile. System-reserved keys may not reach the app. No claims of universal hardware support until physical testing.
