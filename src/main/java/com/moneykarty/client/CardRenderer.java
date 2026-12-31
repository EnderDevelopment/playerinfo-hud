package com.moneykarty.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

public final class CardRenderer {
    private static final int WIDTH = 230;
    private static final int HEIGHT = 300;
    private static final int GOLD = 0xFFFFC857;
    private static final Identifier LOGO = Identifier.fromNamespaceAndPath("moneykarty", "textures/card_logo.png");

    private CardRenderer() {}

    public static void renderCard(GuiGraphics g, DeltaTracker ignored) {
        render(g, 0.0f);
    }

    public static void render(GuiGraphics g, float tickDelta) {
        if (!CardState.isOpen()) return;
        Minecraft mc = Minecraft.getInstance();
        Font font = mc.font;
        int x = (g.guiWidth() - WIDTH) / 2;
        int y = (g.guiHeight() - HEIGHT) / 2;
        float angle = CardState.rotation();
        boolean back = Math.abs(Mth.wrapDegrees(angle)) > 90.0f;
        int visibleWidth = Math.max(32, (int) (WIDTH * Math.abs(Mth.cos(angle))));
        int left = x + (WIDTH - visibleWidth) / 2;
        g.fill(left, y, left + visibleWidth, y + HEIGHT, 0xF0111720);
        g.fill(left + 2, y + 2, left + visibleWidth - 2, y + HEIGHT - 2, 0xFF202C3B);
        if (back) {
            g.drawCenteredString(font, "SERVER CARD", x + WIDTH / 2, y + 22, GOLD);
            g.blit(LOGO, x + WIDTH / 2 - 40, y + 65, 0, 0, 80, 80, 80, 80);
            g.drawCenteredString(font, StatsService.serverName(), x + WIDTH / 2, y + 165, 0xFFFFFFFF);
            g.drawCenteredString(font, "Data provided by this server", x + WIDTH / 2, y + 185, 0xFFB8C6D4);
            return;
        }
        g.drawCenteredString(font, CardState.playerName(), x + WIDTH / 2, y + 14, GOLD);
        if (CardState.playerInfo() != null) {
            Identifier skin = CardState.playerInfo().getSkin().body().texturePath();
            g.blit(skin, x + WIDTH / 2 - 48, y + 42, 0, 0, 96, 96, 64, 64);
        }
        int sy = y + 156;
        g.drawString(font, "Deaths: " + StatsService.deaths(), x + 18, sy, 0xFFFFFFFF, true);
        g.drawString(font, "Kills: " + StatsService.kills(), x + 18, sy + 22, 0xFFFFFFFF, true);
        g.drawString(font, "Time played: " + StatsService.timePlayed(), x + 18, sy + 44, 0xFFFFFFFF, true);
        g.fill(x + 18, y + HEIGHT - 43, x + WIDTH - 18, y + HEIGHT - 16, 0xFFB8862D);
        g.drawCenteredString(font, "K: Download skin", x + WIDTH / 2, y + HEIGHT - 35, 0xFF10151C);
    }
}
