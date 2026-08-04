package com.fpsboost.optimization;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FPSOptimizerPlusClient implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("fps-optimizer-plus-client");

    @Override
    public void onInitializeClient() {
        LOGGER.info("FPS Optimizer Plus Client initialized");
        LOGGER.info("Loading experimental rendering optimizations...");
        
        // Registrar eventos de optimización
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            OptimizationManager.onClientTick();
        });
        
        WorldRenderEvents.BEFORE_ENTITIES.register(context -> {
            return OptimizationManager.shouldRenderEntities();
        });
        
        // Detectar si Entity Culling está presente
        if (isEntityCullingLoaded()) {
            LOGGER.info("Entity Culling detected - Enabling compatibility mode");
            OptimizationManager.enableEntityCullingIntegration();
        } else {
            LOGGER.info("Entity Culling not found - Using standalone optimizations");
        }
    }
    
    private boolean isEntityCullingLoaded() {
        try {
            Class.forName("dev.tr7zw.entityculling.EntityCullingMod");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }
}
