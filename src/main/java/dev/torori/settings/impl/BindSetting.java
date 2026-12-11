package dev.torori.settings.impl;

import dev.torori.settings.Setting;

public class BindSetting extends Setting<Integer> {
    public BindSetting(String name, int keyCode) {
        super(name, keyCode);
    }

    public int getKeyCode() {
        return getSettingValue();
    }

    public void setKeyCode(int keyCode) {
        setSettingValue(keyCode);
    }

    public boolean isUnbound() {
        return getKeyCode() == 0;
    }

    public void unbind() {
        setKeyCode(0);
    }
}