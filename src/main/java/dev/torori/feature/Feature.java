package dev.torori.feature;

public abstract class Feature {
    private String name;
    private Category category;
    private String description;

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
        return this.name;
    }

    public Category getFeatureCategory() {
        return category;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean isDisabled() {
        return disabled;
    }

    public void toggle() {
        this.enabled = !this.enabled;
        if (this.enabled) onEnabled();
            else onDisabled();
    }

    public void onEnable() {}
    public void onDisabled() {}
    public void onUpdate() {}
    public void onTick() {}
    public void onRender2D() {}
    public void onRender3D() {}
    public void onEvent(Event e) {}
}