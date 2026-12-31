package com.moneykarty;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

/**
 * Common entry point. All rendering is client side, so the real work is done by
 * the client entrypoint declared in fabric.mod.json.
 */
@Environment(EnvType.CLIENT)
public final class MoneyKartyMod {
    public static final String MOD_ID = "moneykarty";

    private MoneyKartyMod() {
    }
}
