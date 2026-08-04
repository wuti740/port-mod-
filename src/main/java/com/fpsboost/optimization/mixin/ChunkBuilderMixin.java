package com.fpsboost.optimization.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.render.chunk.ChunkBuilder;
import com.fpsboost.optimization.OptimizationManager;

@Mixin(ChunkBuilder.class)
public class ChunkBuilderMixin {
    
    @Inject(method = "scheduleRebuild", at = @At("HEAD"), cancellable = true)
    private void onScheduleRebuild(int x, int y, int z, boolean important, CallbackInfo ci) {
        // Optimización experimental: reducir rebuilds de chunks no importantes
        if (OptimizationManager.isAggressiveCulling() && !important) {
            // Priorizar solo rebuilds críticos
            // Esto puede causar popping visual pero mejora FPS
        }
    }
}
