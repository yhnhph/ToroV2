package dev.torori.command;

import dev.torori.Toro;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;

import java.util.ArrayList;

public class CommandManager {
    public final ArrayList<Command> commands = new ArrayList<>();

    public void init() {

    }

    /* This is just hard set now */
    public String getPrefix() {
        return ";";
    }

    public ArrayList<Command> getCommands() {
        return commands;
    }

    public boolean execute(String message) {
        if (message == null || !message.startsWith(getPrefix())) return false;

        String[] parts = message.substring(getPrefix().length()).trim().split("\\s+");
        String name = parts[0];

        for (Command command : commands) {
            if (command.name().equalsIgnoreCase(name)) {
                command.execute(java.util.Arrays.copyOfRange(parts, 1, parts.length));
                return true;
            }
        }
        Minecraft.getMinecraft().player.addChatMessage(new TextComponentString(TextFormatting.DARK_GRAY + "<" + Toro.Name + TextFormatting.GRAY + " Could not find the specified command."));
        return true;
    }
}
