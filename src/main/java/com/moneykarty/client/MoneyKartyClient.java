package com.moneykarty.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import com.mojang.blaze3d.platform.InputConstants;
import org.lwjgl.glfw.GLFW;

/**
 * Client entrypoint: registers the J key (show card) and the K key
 * (download skin) and hooks the HUD render event.
 */
public final class MoneyKartyClient implements ClientModInitializer {
    private static KeyMapping showCardKey;
    private static KeyMapping downloadSkinKey;

    @Override
    public void onInitializeClient() {
        showCardKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.moneykarty.show_card", InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_J, KeyMapping.Category.MISC));
        downloadSkinKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.moneykarty.download_skin", InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_K, KeyMapping.Category.MISC));

        ClientTickEvents.END_CLIENT_TICK.register(minecraft -> {
            while (showCardKey.consumeClick()) {
                CardState.toggle(minecraft);
            }
            while (downloadSkinKey.consumeClick()) {
                SkinDownloader.download(minecraft, CardState.playerInfo(), CardState.playerName());
            }
            CardState.tick(minecraft);
        });

        HudRenderCallback.EVENT.register((context, tickDelta) -> {
            if (CardState.isOpen()) {
                CardRenderer.renderCard(context, tickDelta);
            }
        });
    }
}
