package com.moneykarty.client;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;

public final class CardState {
    private static boolean open;
    private static String playerName = "";
    private static java.util.UUID playerId;
    private static net.minecraft.client.multiplayer.PlayerInfo playerInfo;
    private static float rotation;
    private static float rotationSpeed;
    private static int liveEntityId = -1;

    private CardState() {}

    public static void toggle(Minecraft minecraft) {
        if (open) { close(); return; }
        if (minecraft.player == null || minecraft.level == null) return;
        if (minecraft.crosshairPickEntity instanceof Player player) openFor(minecraft, player);
    }

    private static void openFor(Minecraft minecraft, Player player) {
        open = true;
        playerName = player.getGameProfile().name();
        playerId = player.getUUID();
        playerInfo = minecraft.getConnection() == null ? null : minecraft.getConnection().getPlayerInfo(playerId);
        if (playerInfo == null) playerInfo = new net.minecraft.client.multiplayer.PlayerInfo(player.getGameProfile(), false);
        rotation = 0.0f;
        rotationSpeed = 0.0f;
        liveEntityId = player.getId();
        StatsService.request(playerName, playerId);
    }

    public static void tick(Minecraft minecraft) {
        if (!open) { rotationSpeed = 0.0f; return; }
        if (minecraft.level == null || !(minecraft.level.getEntity(liveEntityId) instanceof Player player) || player.isRemoved()) { close(); return; }
        long window = minecraft.getWindow().handle();
        boolean left = org.lwjgl.glfw.GLFW.glfwGetKey(window, org.lwjgl.glfw.GLFW.GLFW_KEY_LEFT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
        boolean right = org.lwjgl.glfw.GLFW.glfwGetKey(window, org.lwjgl.glfw.GLFW.GLFW_KEY_RIGHT) == org.lwjgl.glfw.GLFW.GLFW_PRESS;
        if (left) rotationSpeed -= 0.06f;
        if (right) rotationSpeed += 0.06f;
        rotationSpeed *= 0.9f;
        rotation += rotationSpeed;
    }

    public static void close() { open = false; }
    public static boolean isOpen() { return open; }
    public static String playerName() { return playerName; }
    public static java.util.UUID playerId() { return playerId; }
    public static net.minecraft.client.multiplayer.PlayerInfo playerInfo() { return playerInfo; }
    public static float rotation() { return rotation; }
}
