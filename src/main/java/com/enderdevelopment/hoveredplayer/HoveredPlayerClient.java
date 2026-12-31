package com.enderdevelopment.hoveredplayer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.world.entity.Entity;

public final class HoveredPlayerClient implements ClientModInitializer {
    private static final int PANEL_WIDTH = 148;
    private static final int PANEL_HEIGHT = 48;
    private static final int PANEL_MARGIN = 6;
    private static final int HEAD_SIZE = 32;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register(HoveredPlayerClient::renderHoveredPlayer);
    }

    private static void renderHoveredPlayer(GuiGraphics graphics, net.minecraft.client.DeltaTracker tickCounter) {
        Minecraft minecraft = Minecraft.getInstance();
        Entity target = minecraft.crosshairPickEntity;
        if (!(target instanceof AbstractClientPlayer player) || target == minecraft.player) {
            return;
        }

        int x = graphics.guiWidth() - PANEL_WIDTH - PANEL_MARGIN;
        int y = PANEL_MARGIN;

        graphics.fill(x, y, x + PANEL_WIDTH, y + PANEL_HEIGHT, 0xCC101014);
        graphics.renderOutline(x, y, PANEL_WIDTH, PANEL_HEIGHT, 0xFF808090);
        graphics.drawString(minecraft.font, player.getName(), x + 48, y + 12, 0xFFFFFFFF);
        graphics.drawString(minecraft.font, "Looking at player", x + 48, y + 28, 0xFFB0B0B0);
    }
}
