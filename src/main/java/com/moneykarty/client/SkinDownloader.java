package com.moneykarty.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * Saves the skin texture of the player on the card to
 * .minecraft/moneykarty/skins/&lt;name&gt;.png when the K key is pressed.
 */
public final class SkinDownloader {
    private static String lastStatus = "";

    private SkinDownloader() {
    }

    public static void download(Minecraft minecraft, PlayerInfo info, String name) {
        if (info == null || name == null || name.isEmpty()) {
            lastStatus = "No player on the card";
            return;
        }
        lastStatus = "Saved skin: " + name;
        try {
            var skin = info.getSkin();
            var texture = skin.body().texturePath();
            var resource = minecraft.getResourceManager().getResource(texture);
            if (resource.isEmpty()) {
                lastStatus = "Skin texture not found for " + name;
                return;
            }
            Path dir = minecraft.gameDirectory.toPath()
                    .resolve("moneykarty").resolve("skins");
            Files.createDirectories(dir);
            Path target = dir.resolve(sanitize(name) + ".png");
            try (InputStream in = resource.get().open()) {
                Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
            }
            lastStatus = "Saved skin: " + target.getFileName();
        } catch (IOException | RuntimeException e) {
            lastStatus = "Skin download failed: " + e.getClass().getSimpleName();
        }
    }

    public static String status() {
        return lastStatus;
    }

    private static String sanitize(String name) {
        StringBuilder out = new StringBuilder();
        for (char c : name.toCharArray()) {
            out.append(Character.isLetterOrDigit(c) ? c : '_');
        }
        return out.toString();
    }
}
