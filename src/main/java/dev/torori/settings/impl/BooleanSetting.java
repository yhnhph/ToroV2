package dev.torori.settings.impl;

import dev.torori.settings.Setting;

public class BooleanSetting extends Setting<Boolean> {

    public class BooleanSetting(String name, boolean value){
        super(name, value);
    }

    public void toggle() {
        setValue(!getValue());
    }   
}