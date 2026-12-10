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

    public static BindSetting bind =
            new BindSetting("Bind", Keyboard.KEY_RSHIFT);
    public static BooleanSetting image =
            new BooleanSetting("Image", false); //I tihnk i fixed it but, image is coloured
    public static BooleanSetting background =
            new BooleanSetting("Background", false);
    public static ColorSetting enabledColor =
            new ColorSetting("Main", 0xFF00695C);
    public static ColorSetting backgroundColor =
            new ColorSetting("Background", 0xBF000000);
    public static ColorSetting textColor =
            new ColorSetting("Text", -1);
    public static ColorSetting secondTextColor =
            new ColorSetting("SecondText", 0xFF999999);
    public static ColorSetting outlineColor =
            new ColorSetting("Outline", 0xFF000000);

    @Override
    public boolean visible() {
        return false;
    }

    public ClickGuiFeature() {
        super("ClickGui", Category.Core, "GUI to interact with the client's features");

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
