package com.github.aarcangeli.serioussamandroid.input;

import android.view.InputDevice;

import java.util.ArrayList;
import java.util.List;

/** Enumerates devices exposed by Android; no brand or layout assumptions. */
public final class ControllerDevices {
    private ControllerDevices() {}

    public static boolean isController(InputDevice device) {
        return device != null && (device.supportsSource(InputDevice.SOURCE_GAMEPAD)
                || device.supportsSource(InputDevice.SOURCE_JOYSTICK)
                || device.supportsSource(InputDevice.SOURCE_DPAD));
    }

    public static List<InputDevice> connected() {
        List<InputDevice> devices = new ArrayList<>();
        for (int id : InputDevice.getDeviceIds()) {
            InputDevice device = InputDevice.getDevice(id);
            if (isController(device)) devices.add(device);
        }
        return devices;
    }
}
