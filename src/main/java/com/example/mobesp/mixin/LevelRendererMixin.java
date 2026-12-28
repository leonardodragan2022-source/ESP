package com.example.mobesp.mixin;

import com.example.mobesp.EspState;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.LevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {

    /**
     * Vanilla skips entities in chunk sections that are hidden behind terrain
     * (for example, unexplored caves). While ESP is on, let them through.
     */
    @ModifyExpressionValue(
            method = "extractVisibleEntities",
            at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/client/renderer/LevelRenderer;isSectionCompiledAndVisible(Lnet/minecraft/core/BlockPos;)Z"))
    private boolean mobesp$includeHiddenSections(boolean original) {
        return original || EspState.isEnabled();
    }
}
