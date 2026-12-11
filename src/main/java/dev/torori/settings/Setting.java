package dev.torori.settings;

public abstract class Setting<T> {
    protected T value; //type
    protected String name;

    public Setting(String name, T value) {
        this.name = name;
        this.value = value;
    }

    public String getSettingName() {
        return name;
    }

    public T getSettingValue() {
        return value;
    }

    public void setSettingValue(T value) {
        this.value = value;
    }
}