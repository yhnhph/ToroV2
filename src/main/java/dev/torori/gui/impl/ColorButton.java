package dev.torori.gui.impl;

import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.settings.impl.ColorSetting;
import dev.torori.util.RenderUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public class ColorButton extends Component { //растрачиваю свою жизнь
    private static final int DRAG_NONE = 0;
    private static final int DRAG_HSB = 1;
    private static final int DRAG_HUE = 2;
    private static final int DRAG_ALPHA = 3;

    private final ColorSetting set;
    private final Button parent;
    private int offset;

    private float[] colorHSB;
    private int colorDragMode = DRAG_NONE;

    public ColorButton(ColorSetting set, Button parent, int offset) {
        this.set = set;
        this.parent = parent;
        this.offset = offset;
    }

    private boolean isPickerOpen() {
        return parent.parent.openColor == this;
    }

    private int x()  {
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

    private int pickerH() {
        return pickerW() + 3 + 8 + 11 + Height + 3 - 25;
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

    private int alphaYClick() {
        return pickerY() + pickerW() + 3;
    }

    private int hueY() {
        return pickerY() + pickerW();
    }

    private int buttonY() {
        return hueY() + 11;
    }

    @Override
    public void setOff(int newOff) {
        offset = newOff;
    }

    @Override
    public int getHeight() {
        return isPickerOpen() ? Height + pickerH() : Height;
    }

    @Override
    public void renderComponent() {
        int x = x();
        int y = y();
        int barX = x + 1;
        int barRight = barX + width() - 3;
        int color = set.getSettingValue();
        Gui.drawRect(barX, y, barRight + 1, y + Height, color);
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(set.getSettingName(), x + 4, y + 4, ClickGuiFeature.textColor.getSettingValue());

        if (!isPickerOpen()) return;
        if (colorHSB == null) colorHSB = set.getHSB();
        int pickerX = pickerX();
        int pickerY = pickerY();
        int pickerW = pickerW();
        int hueRGB = 0xFF000000 | ColorSetting.hsbToRGB(colorHSB[0], 1.0f, 1.0f);
        RenderUtil.drawHorizontalGradientRect(pickerX, pickerY, pickerX + pickerW, pickerY + pickerW, 0xFFFFFFFF, hueRGB);
        RenderUtil.drawGradientRect(pickerX, pickerY, pickerX + pickerW, pickerY + pickerW, 0x00000000, 0xFF000000);
        int selectorX = pickerX + Math.round(colorHSB[1] * pickerW);
        int selectorY = pickerY + Math.round((1.0f - colorHSB[2]) * pickerW);
        Gui.drawRect(selectorX - 1, selectorY - 1, selectorX + 2, selectorY + 2, 0xFF000000);
        Gui.drawRect(selectorX, selectorY, selectorX + 1, selectorY + 1, -1);
        int alphaX = alphaX();
        int alpha = (color >>> 24) & 255;
        int rgb = color & 0xFFFFFF;
        drawTransparencyGrid(alphaX, pickerY, 14, pickerW, 2);
        RenderUtil.drawGradientRect(alphaX, pickerY, alphaX + 14, pickerY + pickerW, rgb | 0xFF000000, rgb);
        int alphaY = pickerY + Math.round((1.0f - alpha / 255.0f) * pickerW);
        int hueY = pickerY + pickerW;
        for (int i = 0; i < pickerW; i++) {
            int hueColor = 0xFF000000 | ColorSetting.hsbToRGB(i / (float) pickerW, 1.0f, 1.0f);
            Gui.drawRect(pickerX + i, hueY, pickerX + i + 1, hueY + 14, hueColor);
        }
        int hueX = pickerX + Math.round(colorHSB[0] * pickerW);
        Gui.drawRect(alphaX, alphaY - 1, alphaX + 14, alphaY + 2, -1);
        Gui.drawRect(hueX, hueY, hueX + 3, hueY + 14, -1);
    }

    private void drawTransparencyGrid(int x, int y, int width, int height, int size) {
        for (int cy = 0; cy < height; cy += size) {
            for (int cx = 0; cx < width; cx += size) {
                boolean alternate = ((cx / size) + (cy / size)) % 2 == 0;
                int color = alternate ? 0xFFFFFFFF : 0xFF999999;
                Gui.drawRect(x + cx, y + cy, Math.min(x + cx + size, x + width), Math.min(y + cy + size, y + height), color);
            }
        }
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (!parent.isOpen()) return;

        if (isPickerOpen() && button == 0) {
            int pickerX = pickerX();
            int pickerY = pickerY();
            int pickerW = pickerW();
            int buttonY = buttonY();
            int buttonW = pickerW / 2;

            if (isColorHover(mouseX, mouseY, pickerX, buttonY, pickerX + buttonW, buttonY + Height)) {
                parent.parent.colorClipboard = set.getSettingValue();
                parent.parent.hasColorClipboard = true;
                return;
            }

            if (isColorHover(mouseX, mouseY, pickerX + buttonW + 1, buttonY, pickerX + pickerW, buttonY + Height)) {
                if (parent.parent.hasColorClipboard) {
                    set.setValue(parent.parent.colorClipboard);
                    colorHSB = set.getHSB();
                }
                return;
            }

            if (isColorHover(mouseX, mouseY, pickerX, pickerY, pickerX + pickerW, pickerY + pickerW)) {
                startDrag(DRAG_HSB, mouseX, mouseY);
                return;
            }

            int alphaX = alphaX();

            if (isColorHover(mouseX, mouseY, alphaX, pickerY, alphaX + 8, pickerY + pickerW)) {
                startDrag(DRAG_ALPHA, mouseX, mouseY);
                return;
            }

            int hueY = hueY();

            if (isColorHover(mouseX, mouseY, pickerX, hueY, pickerX + pickerW, hueY + 8)) {
                startDrag(DRAG_HUE, mouseX, mouseY);
                return;
            }
        }

        if (isHover(mouseX, mouseY, x(), y(), width())) {
            if (button == 0 || button == 1) {
                if (isPickerOpen()) {
                    parent.parent.openColor = null;
                    colorDragMode = DRAG_NONE;
                    colorHSB = null;
                } else {
                    parent.parent.openColor = this;
                    colorHSB = set.getHSB();
                }
                parent.parent.refresh();
            }
        }
    }

    @Override
    public void mouseDragged(int mouseX, int mouseY, int button) {
        if (button == 0 && colorDragMode != DRAG_NONE) {
            updateColorFromMouse(mouseX, mouseY);
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0) colorDragMode = DRAG_NONE;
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

        int pickerX = pickerX();
        int pickerY = pickerY();
        int pickerW = pickerW();

        int dragX = Math.max(0, Math.min(pickerW, mouseX - pickerX));
        int dragY = Math.max(0, Math.min(pickerW, mouseY - pickerY));

        switch (colorDragMode) {
            case DRAG_HSB -> {
                colorHSB[1] = dragX / (float) pickerW;
                colorHSB[2] = 1.0f - dragY / (float) pickerW;
                set.setHSB(colorHSB[0], colorHSB[1], colorHSB[2]);
            }
            case DRAG_HUE -> {
                colorHSB[0] = dragX / (float) pickerW;
                set.setHSB(colorHSB[0], colorHSB[1], colorHSB[2]);
            }
            case DRAG_ALPHA -> {
                int alpha = Math.round((1.0f - dragY / (float) pickerW) * 255);
                set.setHSB(colorHSB[0], colorHSB[1], colorHSB[2], alpha);
            }
        }
    }
}