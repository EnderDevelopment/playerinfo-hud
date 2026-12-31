package com.moneykarty.client;

import com.mojang.blaze3d.pipeline.TextureTarget;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.Identifier;

import java.util.function.IntSupplier;

/**
 * Simple dynamic texture holding the card logo pixels.
 */
public final class CardLogoTexture extends AbstractTexture {
    private final DynamicTexture contents;

    public CardLogoTexture() {
        this.contents = new DynamicTexture(64, 64);
    }

    @Override
    public void load(Identifier id) throws java.io.IOException {
    }

    @Override
    public int[] getPixels() {
        return contents.getPixels();
    }
}
