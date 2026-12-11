package dev.torori.feature.impl.render.fullbright;

import dev.torori.Category;
import dev.torori.feature.Feature;
import dev.torori.settings.impl.BindSetting;
import dev.torori.settings.impl.ModeSetting;
import net.lax1dude.eaglercraft.Keyboard;
import net.minecraft.client.Minecraft;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;

public class FullBrightFeature extends Feature {

    public static BindSetting bind = new BindSetting("Bind", Keyboard.KEY_NONE);
    public static ModeSetting mode = new ModeSetting("Mode", FullBrightMode.Normal);

    public FullBrightFeature() {
        super("FullBright", Category.Render, "Brightens the darkness of the world");
        settings.add(bind);
        settings.add(mode);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        if (mode.getSettingValue() == FullBrightMode.Normal) {
            Minecraft.getMinecraft().gameSettings.gammaSetting = 100F;
        } else {
            Minecraft.getMinecraft().player.addPotionEffect(new PotionEffect(MobEffects.NIGHT_VISION, Integer.MAX_VALUE, 0, false, false));
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
            Minecraft.getMinecraft().gameSettings.gammaSetting = 1F;
            if (mode.getSettingValue() == FullBrightMode.Potion) {
                Minecraft.getMinecraft().player.removePotionEffect(MobEffects.NIGHT_VISION);
        }
    }
}