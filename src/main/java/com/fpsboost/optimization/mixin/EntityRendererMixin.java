package com.fpsboost.optimization.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import com.fpsboost.optimization.OptimizationManager;

@Mixin(EntityRenderDispatcher.class)
public class EntityRendererMixin {
    
    @Inject(method = "shouldRender", at = @At("HEAD"), cancellable = true)
    private void onShouldRender(Entity entity, Vec3d cameraPos, CallbackInfoReturnable<Boolean> cir) {
        // Aplicar optimizaciones deEntity Culling
        if (!OptimizationManager.shouldRenderEntity(entity, cameraPos)) {
            cir.setReturnValue(false);
            cir.cancel();
        }
    }
}
