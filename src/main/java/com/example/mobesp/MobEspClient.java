package com.example.mobesp;

import net.fabricmc.api.ClientModInitializer;

/** Client entry point. All wiring happens here. */
public final class MobEspClient implements ClientModInitializer {
    public static final String MOD_ID = "mobesp";

    @Override
    public void onInitializeClient() {
        EspKeybind.register();
    }
}
