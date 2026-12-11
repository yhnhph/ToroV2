package dev.torori.gui;

import dev.torori.feature.Feature;
import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Component;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;

import java.util.Collections;
import java.util.List;

public class DescriptionFrame {

    public static Feature hovered;

    private int x, y, dragX, dragY;
    private final int width;
    private boolean dragging;

    private List<String> yegfsgr = Collections.emptyList();
    private float horizontal;
    private long last;

    public DescriptionFrame(int x, int y, int width) {
        this.x = x;
        this.y = y;
        this.width = width;
    }

    public void render(int mouseX, int mouseY) {
        if (dragging) {
            x = mouseX - dragX;
            y = mouseY - dragY;
        }

        FontRenderer font = Minecraft.getMinecraft().fontRendererObj;
        int textColor = ClickGuiFeature.textColor.getSettingValue();
        int target = 0;

        if (hovered != null && hovered.description != null && !hovered.description.isEmpty()) {
            yegfsgr = font.listFormattedStringToWidth(hovered.description, width - 6);
            target = yegfsgr.size() * font.FONT_HEIGHT + 4;
        }

        long now = System.currentTimeMillis();
        horizontal += (target - horizontal) * Math.min(1f, (now - last) / 50f);
        last = now;
        int top = y + Component.Height;
        Gui.drawRect(x, y, x + width, top, ClickGuiFeature.enabledColor.getSettingValue());
        font.drawStringWithShadow("Description", x + 3, y + 3, textColor);
        int h = Math.round(horizontal);
        if (h <= 0) return;
        Gui.drawRect(x, top, x + width, top + h, ClickGuiFeature.backgroundColor.getSettingValue());
        Component.pushClip(x, top - ClickGuiScreen.scrollOffset, width, h);
        for (int i = 0; i < yegfsgr.size(); i++) {
            font.drawStringWithShadow(yegfsgr.get(i), x + 3, top + 2 + i * font.FONT_HEIGHT, textColor);
        }
        Component.popClip();
    }

    public boolean mouseClicked(int mouseX, int mouseY, int button) {
        dragging = button == 0 && mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + Component.Height;
        if (dragging) {
            dragX = mouseX - x;
            dragY = mouseY - y;
        }
        return dragging;
    }

    public void mouseReleased(int button) {
        if (button == 0) dragging = false;
    }
}