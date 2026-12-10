package dev.torori.gui.impl;

import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.settings.impl.StringSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.text.TextFormatting;

public class StringButton extends Component {

    private final StringSetting set;
    private final Button parent;
    private int offset;

    public StringButton(StringSetting set, Button parent, int offset) {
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

        Gui.drawRect(barX, y, barX + parent.parent.getWidth() - 3 + 1, y + Height, ClickGuiFeature.enabledColor.getSettingValue());
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(TextFormatting.GRAY + set.getSettingValue(), x + 4, y + 4, ClickGuiFeature.textColor.getSettingValue());
    }
}