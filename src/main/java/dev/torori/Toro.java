package dev.torori;

import dev.torori.feature.FeatureManager;
import dev.torori.command.CommandManager;

public class Toro {
    public static Toro INSTANCE;
    public static FeatureManager featureManager;
    public static CommandManager commandManager;

    public static String Name = "Toro";
    public static String Version = "v2.0.0";

    public void init() {
        INSTANCE = this;

        featureManager = new FeatureManager();
        featureManager.init();

        commandManager = new CommandManager();
        commandManager.init();
    }
}