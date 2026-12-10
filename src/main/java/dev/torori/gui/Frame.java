package dev.torori.gui;

import dev.torori.Category;
import dev.torori.Toro;
import dev.torori.feature.Feature;
import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.settings.impl.ColorSetting;
import dev.torori.util.RenderUtil;
import net.lax1dude.eaglercraft.Mouse;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

import java.util.ArrayList;

public class Frame {

    public final Category category;
    private final ArrayList<Component> components = new ArrayList<>();
    public ColorSetting openColor;
    public int colorClipboard;
    public boolean hasColorClipboard;
    private int x = 2, y = 2;
    private final int width = 100;
    private final int height = Component.Height;
    private boolean open = true;
    private boolean dragging;
    public int dragX, dragY;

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

    public void renderFrame() {
        int total = getTotalHeight();

        if (open) {
            Gui.drawRect(x, y + height, x + width, y + total + 1, ClickGuiFeature.backgroundColor.getSettingValue());
        }

        Gui.drawRect(x, y, x + width, y + height, ClickGuiFeature.enabledColor.getSettingValue());

        String categoryName = category.name();
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(categoryName, x + (float) (width - Minecraft.getMinecraft().fontRendererObj.getStringWidth(categoryName)) / 2, y + (float) (height - Minecraft.getMinecraft().fontRendererObj.FONT_HEIGHT) / 2 + 2, ClickGuiFeature.textColor.getSettingValue());

        if (open) {
            for (Component comp : components) comp.renderComponent();
            RenderUtil.drawOutline2(x, y, x + width, y + total + 1, ClickGuiFeature.outlineColor.getSettingValue());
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
        if (dragging && !Mouse.isButtonDown(0)) dragging = false;

        if (dragging) {
            x = mouseX - dragX;
            y = mouseY - dragY;
        }
    }

    private int getTotalHeight() {
        int total = height;
        for (Component comp : components) total += comp.getHeight();
        return total;
    }

    public boolean isWithinHeader(int mx, int my) {
        return mx >= x && mx <= x + width && my >= y && my <= y + height;
    }

    public ArrayList<Component> getComponents() { return components; }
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