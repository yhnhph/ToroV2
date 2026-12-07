package dev.torori;

import dev.torori.core.impl.FeatureManager;
import dev.torori.core.impl.CommandManager;

public class Toro {
    public static Toro INSTANCE;

    public static FeatureManager = featureManager;
    public static CommandManager = commandManager;

    public void init() {
        featureManager = new FeatureManager();
        featureManager.init();

        commandManager = new CommandManager();
        commandManager.init();
    }
}