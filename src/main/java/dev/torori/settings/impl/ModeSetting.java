package dev.torori.settings.impl;

import dev.torori.settings.Setting;

public class ModeSetting<E extends Enum<E>> extends Setting<E> {
    private final E[] modes;

    public ModeSetting(String name, E defaultMode) {
        super(name, defaultMode);
        this.modes = defaultMode.getDeclaringClass().getEnumConstants();
    }

    public void next() {
        int index = (getSettingValue().ordinal() + 1) % modes.length;
        setSettingValue(modes[index]);
    }

    public void previous() {
        int index = (getSettingValue().ordinal() - 1 + modes.length) % modes.length;
        setSettingValue(modes[index]);
    }
}