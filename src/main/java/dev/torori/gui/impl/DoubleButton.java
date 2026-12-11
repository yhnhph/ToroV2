package dev.torori.gui.impl;

import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.settings.impl.DoubleSetting;
import net.lax1dude.eaglercraft.Mouse;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.text.TextFormatting;

public class DoubleButton extends Component {

    private final DoubleSetting set;

    private final Button parent;
    private int offset;
    private boolean dragging;

    public DoubleButton(DoubleSetting set, Button parent, int offset) {
        this.set = set;
        this.parent = parent;
        this.offset = offset;
    }

    @Override
    public void setOff(int newOff) {
        offset = newOff;
    }

    @Override
    public int getHeight() {
        return Height;
    }

    @Override
    public void renderComponent() {
        int x = parent.parent.getX();
        int y = parent.parent.getY() + offset;
        int boxX = x + 1;
        int boxW = parent.parent.getWidth() - 3;

        double range = set.getMax() - set.getMin();
        double percent = range == 0.0 ? 0.0 : (set.getSettingValue() - set.getMin()) / range;
        percent = Math.max(0.0, Math.min(1.0, percent));

        int right = boxX + (int) (percent * boxW);

        if (right > boxX) {
            Gui.drawRect(boxX, y + 1, right + 1, y + Height, ClickGuiFeature.enabledColor.getSettingValue());
        }

        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(set.getSettingName() + " " + TextFormatting.GRAY + set.getSettingValue(), x + 4, y + 4, ClickGuiFeature.textColor.getSettingValue());
    }

    @Override
    public void updateComponent(int mouseX, int mouseY) {
        if (!Mouse.isButtonDown(0)) dragging = false;
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (parent.isOpen() && button == 0 && isHover(mouseX, mouseY, parent.parent.getX(), parent.parent.getY() + offset, parent.parent.getWidth())) {
            dragging = true;
            set.setSettingValue(snap(mouseX));
        }
    }

    @Override
    public void mouseDragged(int mouseX, int mouseY, int button) {
        if (button == 0 && dragging) {
            set.setSettingValue(snap(mouseX));
        }
    }

    @Override
    public void mouseReleased(int mouseX, int mouseY, int mouseButton) {
        if (mouseButton == 0) dragging = false;
    }

    private double snap(int mouseX) {
        double percent = (mouseX - parent.parent.getX()) / (double) parent.parent.getWidth();
        percent = Math.max(0.0, Math.min(1.0, percent));

        double min = set.getMin();
        double max = set.getMax();
        double increment = set.getIncrement();
        double rawValue = min + percent * (max - min);

        if (increment > 0) {
            double steps = (rawValue - min) / increment;
            double snapped = min + Math.round(steps) * increment;
            snapped = Math.round(snapped * 10000.0) / 10000.0;
            return Math.max(min, Math.min(max, snapped));
        }
        return Math.max(min, Math.min(max, rawValue));
    }
}