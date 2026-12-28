package com.example.mobesp.mixin;

import com.example.mobesp.EspState;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderer.class)
public abstract class EntityRendererMixin {

    /**
     * A non-zero outlineColor makes vanilla draw its glow outline, which is a
     * post-process pass visible through blocks. Textures are not touched.
     */
    @Inject(method = "extractRenderState", at = @At("TAIL"))
    private void mobesp$outline(Entity entity, EntityRenderState state, float partialTick,
                                CallbackInfo ci) {
        if (EspState.isTarget(entity)) {
            state.outlineColor = EspState.colorFor(entity);
        }
    }

    /** Skip vanilla's distance cut-off for targets that are on screen. */
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void mobesp$noDistanceCulling(Entity entity, Frustum frustum,
                                          double camX, double camY, double camZ,
                                          CallbackInfoReturnable<Boolean> cir) {
        if (EspState.isTarget(entity)
                && frustum.isVisible(entity.getBoundingBox().inflate(0.5))) {
            cir.setReturnValue(true);
        }
    }
}
