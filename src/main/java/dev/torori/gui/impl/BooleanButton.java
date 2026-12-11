package dev.torori.gui.impl;

import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.settings.impl.BooleanSetting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

public class BooleanButton extends Component {

    private final BooleanSetting set;

    private final Button parent;
    private int offset;

    public BooleanButton(BooleanSetting set, Button parent, int offset) {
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

        if (set.getSettingValue()) {
            Gui.drawRect(boxX, y + 1, boxX + parent.parent.getWidth() - 3 + 1, y + Height, ClickGuiFeature.enabledColor.getSettingValue());
        }
        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(set.getSettingName(), x + 4, y + 4, ClickGuiFeature.textColor.getSettingValue());
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (parent.isOpen() && button == 0 && isHover(mouseX, mouseY, parent.parent.getX(), parent.parent.getY() + offset, parent.parent.getWidth())) {
            set.toggle();
        }
    }
}