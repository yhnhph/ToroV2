
package dev.torori.gui;

import dev.torori.Category;
import dev.torori.Toro;
import dev.torori.feature.Feature;
import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.gui.impl.ColorButton;
import net.lax1dude.eaglercraft.Mouse;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

import java.util.ArrayList;

public class Frame {

    public final Category category;
    private final ArrayList<Component> components = new ArrayList<>();

    public ColorButton openColor;
    public int colorClipboard;
    public boolean hasColorClipboard;

    private int x = 2, y = 2;
    private final int width = 100;
    private final int height = Component.Height;

    private boolean open = true;
    private boolean dragging;

    public int dragX, dragY;

    private float anim = 1f;
    private long last = Minecraft.getSystemTime();

    public Frame(Category category) {
        this.category = category;

        ArrayList<Feature> features = new ArrayList<>(Toro.featureManager.getFeaturesByCategory(category));
        features.sort((a, b) -> a.getFeatureName().compareToIgnoreCase(b.getFeatureName()));

        int off = height;

        for (Feature f : features) {
            Button b = new Button(f, this, off);
            components.add(b);
            off += b.getHeight();
        }
    }

    private float eased() {
        return anim * anim * (3f - 2f * anim);
    }

    private int getContentHeight() {
        int total = 0;

        for (Component comp : components) {
            total += comp.getHeight();
        }

        return total;
    }

    private int getTotalHeight() {
        return height + Math.round(getContentHeight() * eased());
    }

    public void renderFrame() {
        int total = getTotalHeight();

        if (anim > 0f) {
            Gui.drawRect(x - 1, y + height, x + width + 1, y + total + 1, ClickGuiFeature.backgroundColor.getSettingValue());
        }

        Gui.drawRect(x - 1, y, x + width + 1, y + height, ClickGuiFeature.enabledColor.getSettingValue());
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(category.name(), x + 2, y + (float) (height - Minecraft.getMinecraft().fontRendererObj.FONT_HEIGHT) / 2 + 2, ClickGuiFeature.textColor.getSettingValue());

        int visibleHeight = total - height;

        if (visibleHeight > 0) {
            Component.pushClip(x, y + height, width, visibleHeight);
            for (Component comp : components) {
                comp.renderComponent();
            }
            Component.popClip();
        }
    }

    public void refresh() {
        int off = height;

        for (Component comp : components) {
            comp.setOff(off);
            off += comp.getHeight();
        }
    }

    public void updatePosition(int mouseX, int mouseY) {
        long now = Minecraft.getSystemTime();
        float dt = Math.min(now - last, 100L);
        last = now;

        float oldAnim = anim;
        float target = open ? 1f : 0f;
        float step = dt / 200f;

        if (anim < target) {
            anim = Math.min(target, anim + step);
        } else if (anim > target) {
            anim = Math.max(target, anim - step);
        }

        if (oldAnim != anim) {
            refresh();
        }

        if (dragging && !Mouse.isButtonDown(0)) {
            dragging = false;
        }

        if (dragging) {
            x = mouseX - dragX;
            y = mouseY - dragY;
        }
    }

    public boolean isWithinHeader(int mx, int my) {
        return mx >= x && mx <= x + width
                && my >= y && my <= y + height;
    }

    public ArrayList<Component> getComponents() {
        return components;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public void setDrag(boolean drag) {
        this.dragging = drag;
    }
}
