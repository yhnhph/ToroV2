package dev.torori.command;

import dev.torori.Toro;
import dev.torori.command.impl.FriendCommand;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;

import java.util.ArrayList;
import java.util.Arrays;

public class CommandManager {
    public final ArrayList<Command> commands = new ArrayList<>();

    public void init() {
        commands.add(new FriendCommand());
    }

    public String getPrefix() {
        return ";";
    }

    public ArrayList<Command> getCommands() {
        return commands;
    }

    public boolean execute(String message) {
        if (message == null || !message.startsWith(getPrefix())) return false;
        String[] parts = message.substring(1).trim().split("\\s+");
        for (Command command : commands) {
            if (command.name().equalsIgnoreCase(parts[0])) {
                command.execute(Arrays.copyOfRange(parts, 1, parts.length));
                return true;
            }
        }
        Minecraft.getMinecraft().player.addChatMessage(new TextComponentString(TextFormatting.DARK_GRAY + "<" + Toro.Name + ">" + TextFormatting.RED + " Could not find the specified command."));
        return true;
    }
}