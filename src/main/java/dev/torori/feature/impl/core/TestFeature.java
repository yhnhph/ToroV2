package dev.torori.feature.impl.core;

import dev.torori.Category;
import dev.torori.feature.Feature;
import dev.torori.gui.ClickGuiScreen;
import dev.torori.settings.impl.*;
import net.lax1dude.eaglercraft.Keyboard;
import net.minecraft.client.Minecraft;

public class TestFeature extends Feature {

    public static BindSetting bind = new BindSetting("Bind", Keyboard.KEY_NONE); //keyboard
    public static ColorSetting example = new ColorSetting("Example", -1); //it's an argb color
    public static DoubleSetting example1 = new DoubleSetting("Example", 1, 0, 1000, 1); //last value is increment, basically how much it changes as you slide
    public static BooleanSetting example2 = new BooleanSetting("Example", true); //it's just a boolean
    public static ModeSetting example3 = new ModeSetting("Example",Test.one); //this will be the default, the other things in the enum are the other modes

    @Override
    public boolean visible() {return false;} //whether or not the feature will be visible, this isnt being implemented anywhere in the client currently, but it can be used for a modulelist

    public TestFeature() {
        super("TestFeature", Category.Core, "Description");
        settings.add(bind);
        settings.add(example);
        settings.add(example1);
        settings.add(example2);
        settings.add(example3);
    }

    public enum Test {
        one,
        two,
        three
    }
}
