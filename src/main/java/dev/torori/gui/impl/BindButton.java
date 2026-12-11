package dev.torori.gui.impl;

import dev.torori.feature.impl.core.ClickGuiFeature;
import dev.torori.gui.api.Button;
import dev.torori.gui.api.Component;
import dev.torori.settings.impl.BindSetting;
import net.lax1dude.eaglercraft.Keyboard;
import net.lax1dude.eaglercraft.KeyboardConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.text.TextFormatting;

public class BindButton extends Component {

    private static BindButton waitingForKey;

    private final BindSetting set;
    private final Button parent;
    private int offset;

    public BindButton(BindSetting set, Button parent, int offset) {
        this.set = set;
        this.parent = parent;
        this.offset = offset;
    }

    public static boolean handleKey(int keyCode) {
        if (waitingForKey == null) return false;
        waitingForKey.set.setKeyCode(keyCode == KeyboardConstants.KEY_ESCAPE ? 0 : keyCode);
        waitingForKey = null;
        return true;
    }

    public static void cancelWaiting() {
        waitingForKey = null;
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
        String keyName;

        if (waitingForKey == this) {
            keyName = "Waiting";
        } else if (set.isUnbound()) {
            keyName = "NONE";
        } else {
            keyName = Keyboard.getKeyName(set.getKeyCode());
            if (keyName == null) keyName = "???";
        }

        int x = parent.parent.getX();
        int y = parent.parent.getY() + offset;
        int boxX = x + 1;

        Gui.drawRect(boxX, y + 1, boxX + parent.parent.getWidth() - 3 + 1, y + Height, ClickGuiFeature.enabledColor.getSettingValue());

        Minecraft.getMinecraft().fontRendererObj.drawStringWithShadow(set.getSettingName() + " " + TextFormatting.GRAY + keyName, parent.parent.getX() + 4, parent.parent.getY() + offset + 4, ClickGuiFeature.textColor.getSettingValue());
    }

    @Override
    public void mouseClicked(int mouseX, int mouseY, int button) {
        if (parent.isOpen() && button == 0 && isHover(mouseX, mouseY, parent.parent.getX(), parent.parent.getY() + offset, parent.parent.getWidth())) {
            waitingForKey = this;
        }
    }
}