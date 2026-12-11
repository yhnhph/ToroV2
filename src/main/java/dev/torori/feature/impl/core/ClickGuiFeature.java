package dev.torori.feature.impl.core;

import dev.torori.Category;
import dev.torori.feature.Feature;
import dev.torori.gui.ClickGuiScreen;
import dev.torori.settings.impl.BindSetting;
import dev.torori.settings.impl.BooleanSetting;
import dev.torori.settings.impl.ColorSetting;
import net.lax1dude.eaglercraft.Keyboard;
import net.minecraft.client.Minecraft;

public class ClickGuiFeature extends Feature {

    public static BindSetting bind = new BindSetting("Bind", Keyboard.KEY_RSHIFT);
    public static ColorSetting enabledColor = new ColorSetting("Main", 0xFF31394B);
    public static ColorSetting backgroundColor = new ColorSetting("Background", 0xBF000000);
    public static ColorSetting textColor = new ColorSetting("Text", -1);
    public static ColorSetting secondTextColor = new ColorSetting("SecondText", 0xFF999999);

    @Override
    public boolean visible() {
        return false;
    }

    public ClickGuiFeature() {
        super("ClickGui", Category.Core, "GUI to interact with the client's features");
        settings.add(bind);
        settings.add(enabledColor);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        Minecraft.getMinecraft().displayGuiScreen(new ClickGuiScreen());
    }

    @Override
    public void onDisable() {
        super.onDisable();
        Minecraft.getMinecraft().displayGuiScreen(null);
    }
}
