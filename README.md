# FPS Optimizer Plus

Mod experimental para Minecraft Fabric que complementa **Entity Culling** con optimizaciones avanzadas para mejorar los FPS.

## Características

- **Integración con Entity Culling**: Detecta automáticamente si tienes Entity Culling instalado y trabaja junto a él
- **Culling agresivo de entidades**: Salta el renderizado de entidades fuera del campo de visión
- **Cache de visibilidad**: Sistema de cache inteligente para reducir cálculos repetitivos
- **Optimización de chunks**: Reduce rebuilds de chunks no críticos
- **Monitoreo de rendimiento**: Estadísticas en tiempo real sobre entidades saltadas

## Instalación

1. Instala [Fabric Loader](https://fabricmc.net/use/)
2. (Opcional pero recomendado) Instala [Entity Culling](https://modrinth.com/mod/entityculling)
3. Descarga este mod y colócalo en tu carpeta `mods`

## Requisitos

- Minecraft 1.20.4
- Fabric Loader 0.15.0 o superior
- Java 17 o superior

## Configuración

El mod funciona automáticamente, pero puedes ajustar la configuración:

```json
{
  "aggressiveCulling": true,
  "smartChunkUpdates": true,
  "renderDistanceOptimization": 2
}
```

## Advertencia

Este es un mod **experimental**. Algunas optimizaciones pueden causar:
- Popping visual en chunks
- Entidades que aparecen/desaparecen repentinamente
- Incompatibilidades con otros mods de renderizado

Úsalo bajo tu propio riesgo.

## Desarrollo

### Construir desde código fuente

```bash
./gradlew build
```

El archivo JAR se encontrará en `build/libs/`

## Licencia

MIT License - Ver [LICENSE](LICENSE) para más detalles

## Créditos

- Inspirado en [Entity Culling](https://github.com/tr7zw/EntityCulling) de tr7zw
- Desarrollado como proyecto experimental de optimización
