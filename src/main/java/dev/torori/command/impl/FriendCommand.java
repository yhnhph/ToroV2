package dev.torori.command.impl;

import dev.torori.command.Command;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

public final class FriendCommand implements Command {
    private static final Set<String> FRIENDS = new LinkedHashSet<>();

    @Override
    public String name() {
        return "friend";
    }

    @Override
    public void execute(String[] args) {
        if (args.length == 0) {
            sendMessage("Usage: friend add/remove <player>");
            return;
        }
        String action = args[0];
        if ("list".equalsIgnoreCase(action)) {
            if (FRIENDS.isEmpty()) {
                sendMessage("Friend list is empty.");
            } else {
                sendMessage("Friends: " + String.join(", ", FRIENDS));
            }
            return;
        }
        if (args.length < 2) {
            sendMessage("Usage: friend add/remove <player>");
            return;
        }
        String playerName = args[1].trim();
        if (playerName.isEmpty()) {
            sendMessage("Player name cannot be empty.");
            return;
        }
        if ("add".equalsIgnoreCase(action)) {
            if (FRIENDS.add(playerName)) {
                sendMessage("Added " + playerName + " as a friend.");
            } else {
                sendMessage(playerName + " is in friend list.");
            }
        } else if ("remove".equalsIgnoreCase(action)) {
            if (FRIENDS.remove(playerName)) {
                sendMessage("Removed " + playerName + " from friend list.");
            } else {
                sendMessage(playerName + " is not in friend list.");
            }
        } else {
            sendMessage("Usage: friend add/remove  <player>");
        }
    }

    public static boolean isFriend(String playerName) {
        return playerName != null && FRIENDS.stream().anyMatch(name -> name.equalsIgnoreCase(playerName));
    }

    public static Set<String> getFriends() {
        return Collections.unmodifiableSet(FRIENDS);
    }

    private void sendMessage(String message) {
        if (Minecraft.getMinecraft().player != null) {
            Minecraft.getMinecraft().player.addChatMessage(new TextComponentString(TextFormatting.GRAY + message));
        }
    }
}
