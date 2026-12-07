package dev.torori.settings;

public abstract class Setting<T> {
    protected T value; //type
    protected String value;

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

    public void setValue(T value) {
        this.value = value;
    }
}