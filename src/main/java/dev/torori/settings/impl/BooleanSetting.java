package dev.torori.settings.impl;

import dev.torori.settings.Setting;

public class BooleanSetting extends Setting<Boolean> {
    public BooleanSetting(String name, Boolean value) {
        super(name, value);
    }

    public void toggle() {
        setSettingValue(!getSettingValue());
    }   
}