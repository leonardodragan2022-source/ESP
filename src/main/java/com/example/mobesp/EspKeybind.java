package com.example.mobesp;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

/** Registers the rebindable toggle key and reacts to it once per physical press. */
public final class EspKeybind {
    private static KeyMapping toggleKey;
    private static boolean wasDown;

    private EspKeybind() {}

    public static void register() {
        KeyMapping.Category category = KeyMapping.Category.register(
                Identifier.fromNamespaceAndPath(MobEspClient.MOD_ID, "main"));

        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.mobesp.toggle",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_9,
                category));

        ClientTickEvents.END_CLIENT_TICK.register(EspKeybind::onTick);
    }

    private static void onTick(Minecraft client) {
        // Drain queued clicks. Holding a key queues OS key-repeats too,
        // so only act if the key was not already down on the previous tick.
        boolean clicked = false;
        while (toggleKey.consumeClick()) {
            clicked = true;
        }

        if (clicked && !wasDown) {
            boolean enabled = EspState.toggle();
            if (client.player != null) {
                client.player.displayClientMessage(Component.translatable(
                        enabled ? "message.mobesp.enabled" : "message.mobesp.disabled"), true);
            }
        }
        wasDown = toggleKey.isDown();
    }
}
