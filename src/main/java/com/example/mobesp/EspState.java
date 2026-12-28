package com.example.mobesp;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;

/**
 * Holds the on/off flag and decides what gets outlined, and in which colour.
 * No entity list is cached: the renderer asks every frame, so spawns,
 * despawns, movement and toggling are all reflected immediately.
 */
public final class EspState {
    private static final int HOSTILE = 0xFFFF3030; // red (ARGB)
    private static final int PLAYER = 0xFF30E0FF;  // cyan
    private static final int OTHER = 0xFF40FF40;   // green

    private static boolean enabled;

    private EspState() {}

    public static boolean isEnabled() {
        return enabled;
    }

    public static boolean toggle() {
        enabled = !enabled;
        return enabled;
    }

    /** Living entities except yourself and armour stands. */
    public static boolean isTarget(Entity entity) {
        return enabled
                && entity instanceof LivingEntity
                && !(entity instanceof ArmorStand)
                && entity != Minecraft.getInstance().player;
    }

    public static int colorFor(Entity entity) {
        if (entity instanceof Player) return PLAYER;
        if (entity instanceof Enemy) return HOSTILE;
        return OTHER;
    }
}
