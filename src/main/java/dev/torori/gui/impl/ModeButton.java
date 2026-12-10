package dev.torori.gui.impl;

import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.settings.impl.ModeSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.text.TextFormatting;

public class ModeButton extends Component {

    private final ModeSetting<?> set;
    private final Button parent;
    private int offset;

    public ModeButton(ModeSetting<?> set, Button parent, int offset) {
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
        int barX = x + 1;
        int barRight = barX + parent.parent.getWidth() - 3;

        Gui.drawRect(barX, y, barRight + 1, y + Height, ClickGuiFeature.enabledColor.getSettingValue());
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(set.getSettingName() + " " + TextFormatting.GRAY + set.getSettingValue(), x(x) + 4, y + 4, ClickGuiFeature.textColor.getSettingValue());
    }

    private static int x(int x) {
        return x;
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (parent.isOpen() && button == 0 && isHover(mouseX, mouseY, parent.parent.getX(), parent.parent.getY() + offset, parent.parent.getWidth())) {
            set.next();
        }
    }
}