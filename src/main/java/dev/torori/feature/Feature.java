package dev.torori.feature;

import dev.torori.Category;
import dev.torori.event.Event;
import dev.torori.settings.Setting;

import java.util.ArrayList;

public abstract class Feature {
    private final String name;
    private final Category category;
    public final String description;

    private boolean enabled;
    public boolean opened = false;

    public ArrayList<Setting<? extends Object>> settings = new ArrayList<>();

    public Feature(String name, Category category, String description) {
        this.name = name;
        this.category = category;
        this.description = description;
    }

    public boolean visible() {
        return true;
    }

    public String getFeatureName() {
        return name;
    }

    public Category getFeatureCategory() {
        return category;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        enabled = !enabled;

        if (enabled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public void onEnable() {}
    public void onDisable() {}
    public void onUpdate() {}
    public void onRender2D() {}
    public void onRender3D() {}
    public void onEvent(Event e) {}
}