package com.moneykarty.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

public final class ServerLogoTexture {
    private static boolean registered;
    private ServerLogoTexture() {}

    public static Identifier logoTexture() {
        Identifier id = Identifier.fromNamespaceAndPath("moneykarty", "textures/card_logo.png");
        Minecraft mc = Minecraft.getInstance();
        if (!registered) {
            mc.getTextureManager().register(id, new DynamicTexture(() -> "MoneyKarty server logo", 64, 64, false));
            registered = true;
        }
        return id;
    }
}
