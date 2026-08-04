package com.fpsboost.optimization;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FPSOptimizerPlus implements ModInitializer {
    public static final String MOD_ID = "fps-optimizer-plus";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("FPS Optimizer Plus initialized - Experimental optimizations enabled");
        LOGGER.info("Complementing Entity Culling for maximum FPS boost");
        
        // Configurar optimizaciones iniciales
        OptimizationManager.initialize();
    }
}
