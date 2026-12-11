
package dev.torori.gui.impl;

import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.settings.impl.ColorSetting;
import dev.torori.util.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public class ColorButton extends Component {

    private final ColorSetting set;
    private final Button parent;
    private int offset;

    private float[] colorHSB;
    private int colorDragMode;

    private static final float ANIM_MS = 150f;

    private float anim;
    private long lastFrame = System.currentTimeMillis();
    private int visible;

    public ColorButton(ColorSetting set, Button parent, int offset) {
        this.set = set;
        this.parent = parent;
        this.offset = offset;
    }

    private boolean isPickerOpen() {
        return parent.parent.openColor == this;
    }

    private int x() {
        return parent.parent.getX();
    }

    private int y() {
        return parent.parent.getY() + offset;
    }

    private int width() {
        return parent.parent.getWidth();
    }

    private int pickerW() {
        return Math.max(1, Math.min(84, width() - 12));
    }


    private int pickerX() {
        return x() + 1;
    }

    private int pickerY() {
        return y() + Height;
    }

    private int alphaX() {
        return pickerX() + pickerW();
    }

    private int hueY() {
        return pickerY() + pickerW();
    }

    private int buttonY() {
        return hueY() + 14;
    }

    private int pickerH() {
        return pickerW() + 14 + Height;
    }

    @Override
    public void setOff(int newOff) {
        offset = newOff;
    }

    @Override
    public int getHeight() {
        return Height + horizontal();
    }

    private int horizontal() {
        float eased = anim * anim * (3f - 2f * anim);
        return Math.round(pickerH() * eased);
    }

    @Override
    public void renderComponent() {
        int x = x();
        int y = y();
        int boxX = x + 1;
        int right = boxX + width() - 3;
        int color = set.getSettingValue();

        Gui.drawRect(boxX, y + 1, right + 1, y + Height, color);
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(set.getSettingName(), x + 4, y + 4, ClickGuiFeature.textColor.getSettingValue());

        long now = System.currentTimeMillis();
        float step = (now - lastFrame) / ANIM_MS;
        lastFrame = now;

        anim = isPickerOpen() ? Math.min(1f, anim + step) : Math.max(0f, anim - step);

        int newVisible = Math.round(pickerH() * anim * anim * (3f - 2f * anim));

        if (newVisible != visible) {
            visible = newVisible;
            parent.parent.refresh();
        }

        if (visible <= 0) {
            if (!isPickerOpen()) colorHSB = null;
            return;
        }

        if (colorHSB == null) colorHSB = set.getHSB();

        int px = pickerX();
        int py = pickerY();
        int pw = pickerW();
        int hueRGB = 0xFF000000 | ColorSetting.hsbToRGB(colorHSB[0], 1f, 1f);

        pushClip(x, py, width() + 4, visible);

        RenderUtil.drawHorizontalGradientRect(px, py, px + pw, py + pw, 0xFFFFFFFF, hueRGB);
        RenderUtil.drawGradientRect(px, py, px + pw, py + pw, 0x00000000, 0xFF000000);
        int buttonW = pw / 2;
        int by = buttonY();

        Gui.drawRect(px, by, px + buttonW, by + Height, ClickGuiFeature.enabledColor.getSettingValue());
        Gui.drawRect(px + buttonW + 1, by, px + pw, by + Height, ClickGuiFeature.enabledColor.getSettingValue() );

        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow("Copy", px + (float) (buttonW - Minecraft.getMinecraft().fontRendererObj.getStringWidth("Copy")) / 2, by + 4, -1);
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow("Paste", px + buttonW + (float) (pw - buttonW - Minecraft.getMinecraft().fontRendererObj.getStringWidth("Paste")) / 2, by + 4, -1);

        int selectorX = px + Math.round(colorHSB[1] * pw);
        int selectorY = py + Math.round((1f - colorHSB[2]) * pw);

        Gui.drawRect(selectorX - 1, selectorY - 1, selectorX + 2, selectorY + 2, 0xFF000000);
        Gui.drawRect(selectorX, selectorY, selectorX + 1, selectorY + 1, -1);

        int alpha = color >>> 24;
        int rgb = color & 0xFFFFFF;
        int ax = px + pw;
        int alphaH = buttonY() + Height - py;

        RenderUtil.drawTransparencyGrid(ax, py, 14, alphaH, 4);
        RenderUtil.drawGradientRect(ax, py, ax + 14, py + alphaH, rgb | 0xFF000000, rgb);
        int alphaY = py + Math.round((1f - alpha / 255f) * alphaH);

        Gui.drawRect(ax, alphaY - 1, ax + 14, alphaY + 2, -1);

        int hy = py + pw;

        for (int i = 0; i < 6; i++) {
            RenderUtil.drawHorizontalGradientRect(
                    px + pw * i / 6, hy, px + pw * (i + 1) / 6, hy + 14,
                    0xFF000000 | ColorSetting.hsbToRGB(i / 6f, 1f, 1f),
                    0xFF000000 | ColorSetting.hsbToRGB((i + 1) / 6f, 1f, 1f));
        }

        int hueX = px + Math.round(colorHSB[0] * pw);
        Gui.drawRect(hueX, hy, hueX + 3, hy + 14, -1);

        popClip();
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (!parent.isOpen()) return;

        if (isPickerOpen() && button == 0) {
            int px = pickerX();
            int py = pickerY();
            int pw = pickerW();
            int by = buttonY();
            int half = pw / 2;

            if (isColorHover(mouseX, mouseY, px, by, px + half, by + Height)) {
                parent.parent.colorClipboard = set.getSettingValue();
                parent.parent.hasColorClipboard = true;
                return;
            }

            if (isColorHover(mouseX, mouseY, px + half + 1, by, px + pw, by + Height)) {
                if (parent.parent.hasColorClipboard) {
                    set.setSettingValue(parent.parent.colorClipboard);
                    colorHSB = set.getHSB();
                }
                return;
            }

            if (isColorHover(mouseX, mouseY, px, py, px + pw, py + pw)) {
                startDrag(1, mouseX, mouseY);
                return;
            }

            if (isColorHover(mouseX, mouseY, alphaX(), py, alphaX() + 14, py + pickerH())) {
                startDrag(3, mouseX, mouseY);
                return;
            }

            if (isColorHover(mouseX, mouseY, px, hueY(), px + pw, hueY() + 14)) {
                startDrag(2, mouseX, mouseY);
                return;
            }
        }

        if (isHover(mouseX, mouseY, x(), y(), width()) && (button == 0 || button == 1)) {
            if (isPickerOpen()) {
                parent.parent.openColor = null;
                colorDragMode = 0;
                colorHSB = null;
            } else {
                parent.parent.openColor = this;
                colorHSB = set.getHSB();
            }

            parent.parent.refresh();
        }
    }

    @Override
    public void mouseDragged(int mouseX, int mouseY, int button) {
        if (button == 0 && colorDragMode != 0) {
            updateColorFromMouse(mouseX, mouseY);
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0) colorDragMode = 0;
    }

    private void startDrag(int mode, int mouseX, int mouseY) {
        colorDragMode = mode;
        updateColorFromMouse(mouseX, mouseY);
    }

    private boolean isColorHover(int mx, int my, int left, int top, int right, int bottom) {
        return mx >= left && mx < right && my >= top && my < bottom;
    }

    private void updateColorFromMouse(int mouseX, int mouseY) {
        if (colorHSB == null) colorHSB = set.getHSB();

        int px = pickerX();
        int py = pickerY();
        int pw = pickerW();

        float dragX = Math.max(0, Math.min(pw, mouseX - px)) / (float) pw;
        float dragY = Math.max(0, Math.min(pw, mouseY - py)) / (float) pw;

        switch (colorDragMode) {
            case 1 -> {
                colorHSB[1] = dragX;
                colorHSB[2] = 1f - dragY;
                set.setHSB(colorHSB[0], colorHSB[1], colorHSB[2]);
            }
            case 2 -> {
                colorHSB[0] = dragX;
                set.setHSB(colorHSB[0], colorHSB[1], colorHSB[2]);
            }
            case 3 -> {
                set.setHSB(colorHSB[0], colorHSB[1], colorHSB[2], Math.round((1f - dragY) * 255));
            }
        }
    }
}
