package com.fpsboost.optimization;

import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OptimizationManager {
    private static final Logger LOGGER = LoggerFactory.getLogger("fps-optimizer-plus-optim");
    
    // Cache de entidades visibles
    private static final ConcurrentHashMap<Integer, Long> entityVisibilityCache = new ConcurrentHashMap<>();
    private static final long CACHE_EXPIRY_MS = 100; // 100ms de caché
    
    // Configuración de optimizaciones
    private static boolean entityCullingIntegration = false;
    private static boolean aggressiveCulling = false;
    private static boolean smartChunkUpdates = true;
    private static int renderDistanceOptimization = 2;
    
    // Contadores de rendimiento
    private static int entitiesSkipped = 0;
    private static int framesProcessed = 0;
    private static long lastResetTime = System.currentTimeMillis();
    
    public static void initialize() {
        LOGGER.info("Initializing Optimization Manager...");
        
        // Cargar configuración desde archivo si existe
        loadConfiguration();
        
        // Iniciar hilo de monitoreo de rendimiento
        startPerformanceMonitor();
    }
    
    private static void loadConfiguration() {
        // Aquí se cargaría la configuración desde un archivo JSON o similar
        // Por ahora usamos valores por defecto
        aggressiveCulling = true;
        LOGGER.info("Loaded optimization config: AggressiveCulling={}, SmartChunkUpdates={}", 
                    aggressiveCulling, smartChunkUpdates);
    }
    
    public static void onClientTick() {
        framesProcessed++;
        
        // Resetear contadores cada segundo
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastResetTime >= 1000) {
            LOGGER.debug("FPS Stats - Frames: {}, Entities Skipped: {}", 
                        framesProcessed, entitiesSkipped);
            framesProcessed = 0;
            entitiesSkipped = 0;
            lastResetTime = currentTime;
            
            // Limpiar cache expirada
            cleanupCache();
        }
    }
    
    public static boolean shouldRenderEntities() {
        return true; // El filtrado real se hace en el mixin
    }
    
    public static boolean shouldRenderEntity(Entity entity, Vec3d cameraPos) {
        if (!entityCullingIntegration && !aggressiveCulling) {
            return true;
        }
        
        // Verificar cache primero
        Long lastCheck = entityVisibilityCache.get(entity.getId());
        if (lastCheck != null && System.currentTimeMillis() - lastCheck < CACHE_EXPIRY_MS) {
            entitiesSkipped++;
            return false; // Usar resultado cacheado
        }
        
        // Optimización: no renderizar entidades muy lejos
        double distance = entity.getPos().distanceTo(cameraPos);
        if (distance > getOptimizedRenderDistance()) {
            entityVisibilityCache.put(entity.getId(), System.currentTimeMillis());
            entitiesSkipped++;
            return false;
        }
        
        // Optimización: no renderizar entidades detrás del jugador
        if (isBehindCamera(entity, cameraPos)) {
            entityVisibilityCache.put(entity.getId(), System.currentTimeMillis());
            entitiesSkipped++;
            return false;
        }
        
        // Si Entity Culling está activo, dejar que él decida
        if (entityCullingIntegration) {
            return true; // Entity Culling tomará la decisión final
        }
        
        return true;
    }
    
    private static boolean isBehindCamera(Entity entity, Vec3d cameraPos) {
        // Implementación simplificada - en producción sería más compleja
        return false;
    }
    
    private static double getOptimizedRenderDistance() {
        // Reducir distancia de renderizado basado en configuración
        return 128.0 * (1.0 - (renderDistanceOptimization * 0.1));
    }
    
    public static void enableEntityCullingIntegration() {
        entityCullingIntegration = true;
        LOGGER.info("Entity Culling integration enabled");
    }
    
    private static void cleanupCache() {
        long now = System.currentTimeMillis();
        entityVisibilityCache.entrySet().removeIf(entry -> 
            now - entry.getValue() > CACHE_EXPIRY_MS * 2);
    }
    
    private static void startPerformanceMonitor() {
        Thread monitorThread = new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(5000);
                    // Aquí se podría agregar lógica para ajustar dinámicamente las optimizaciones
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "FPSOptimizer-Monitor");
        monitorThread.setDaemon(true);
        monitorThread.start();
    }
    
    // Getters para configuración
    public static boolean isAggressiveCulling() {
        return aggressiveCulling;
    }
    
    public static void setAggressiveCulling(boolean value) {
        aggressiveCulling = value;
        LOGGER.info("Aggressive culling set to: {}", value);
    }
}
