package com.th07.quietempire.world.render;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.entity.WorldEntity;
import com.th07.quietempire.world.prop.WorldProp;
import com.th07.quietempire.world.prop.WorldPropType;
import com.th07.quietempire.world.station.PlacedStation;
import com.th07.quietempire.world.station.StationType;
import com.th07.quietempire.world.map.WorldLot;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ObjectLayerRenderer {
    private static final Comparator<DepthItem> DEPTH_ASCENDING = Comparator.comparingDouble(DepthItem::sortY);

    private final ShapeRenderer shapeRenderer;
    private final List<DepthItem> depthItems;

    public ObjectLayerRenderer(ShapeRenderer shapeRenderer) {
        this.shapeRenderer = shapeRenderer;
        this.depthItems = new ArrayList<>();
    }

    public void render(
            Matrix4 projection,
            WorldLot lot,
            List<WorldProp> props,
            List<PlacedStation> placedStations,
            List<WorldEntity> entities,
            PlacedStation selectedStation,
            PlacedStation hoveredStation,
            boolean renderShadows
    ) {
        shapeRenderer.setProjectionMatrix(projection);

        if (renderShadows) {
            renderShadows(lot, props, placedStations, entities);
        }

        renderDepthSorted(lot, props, placedStations, entities, selectedStation, hoveredStation);
        renderForegroundCaps(props);
    }

    private void renderShadows(
            WorldLot lot,
            List<WorldProp> props,
            List<PlacedStation> placedStations,
            List<WorldEntity> entities
    ) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(WorldVisualConfig.SHADOW_COLOR);

        for (WorldProp prop : props) {
            float shadowX = prop.getCenterX() - prop.getWidth() * 0.45f;
            float shadowY = prop.getY() - 0.08f;
            shapeRenderer.ellipse(shadowX, shadowY, prop.getWidth() * 0.9f, prop.getDepth() * 0.48f);
        }

        for (WorldEntity entity : entities) {
            float radius = entity.getRadius();
            shapeRenderer.ellipse(
                    entity.getPosition().x - radius * 0.95f,
                    entity.getPosition().y - radius * 0.95f,
                    radius * 1.9f,
                    radius * 0.9f
            );
        }

        for (PlacedStation station : placedStations) {
            float worldX = lot.tileToWorldX(station.getTileX());
            float worldY = lot.tileToWorldY(station.getTileY());
            float width = station.getFootprintWidthTiles() * lot.getTileSize();
            float depth = station.getFootprintHeightTiles() * lot.getTileSize();
            shapeRenderer.ellipse(
                    worldX + width * 0.08f,
                    worldY - 0.1f,
                    width * 0.84f,
                    Math.max(0.3f, depth * 0.34f)
            );
        }

        shapeRenderer.end();
    }

    private void renderDepthSorted(
            WorldLot lot,
            List<WorldProp> props,
            List<PlacedStation> placedStations,
            List<WorldEntity> entities,
            PlacedStation selectedStation,
            PlacedStation hoveredStation
    ) {
        depthItems.clear();

        for (WorldProp prop : props) {
            depthItems.add(DepthItem.forProp(prop));
        }
        for (PlacedStation station : placedStations) {
            depthItems.add(DepthItem.forStation(station, lot));
        }
        for (WorldEntity entity : entities) {
            depthItems.add(DepthItem.forEntity(entity));
        }

        depthItems.sort(DEPTH_ASCENDING);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (DepthItem item : depthItems) {
            if (item.prop != null) {
                drawPropBody(item.prop);
            } else if (item.station != null) {
                drawStationBody(lot, item.station, selectedStation, hoveredStation);
            } else if (item.entity != null) {
                drawEntity(item.entity);
            }
        }
        shapeRenderer.end();
    }

    private void renderForegroundCaps(List<WorldProp> props) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (WorldProp prop : props) {
            if (!prop.hasForegroundPart()) {
                continue;
            }
            drawForegroundPart(prop);
        }
        shapeRenderer.end();
    }

    private void drawPropBody(WorldProp prop) {
        WorldPropType type = prop.getType();
        if (type == WorldPropType.FENCE_POST) {
            shapeRenderer.setColor(WorldVisualConfig.PROP_FENCE_COLOR);
            shapeRenderer.rect(prop.getX(), prop.getY(), prop.getWidth(), prop.getDepth());
            return;
        }

        if (type == WorldPropType.STORAGE) {
            drawFilledWithTopBand(prop, WorldVisualConfig.PROP_STORAGE_COLOR, 0.12f);
            return;
        }

        if (type == WorldPropType.WORKSTATION) {
            drawFilledWithTopBand(prop, WorldVisualConfig.PROP_WORKSTATION_COLOR, 0.08f);
            shapeRenderer.setColor(applyShade(WorldVisualConfig.PROP_WORKSTATION_COLOR, 0.08f));
            shapeRenderer.rect(prop.getX() + prop.getWidth() * 0.64f, prop.getY(), prop.getWidth() * 0.22f, prop.getDepth() * 0.82f);
            return;
        }

        if (type == WorldPropType.BLOCKER) {
            drawFilledWithTopBand(prop, WorldVisualConfig.PROP_BLOCKER_COLOR, 0.11f);
            return;
        }

        if (type == WorldPropType.TREE) {
            shapeRenderer.setColor(WorldVisualConfig.PROP_TREE_TRUNK_COLOR);
            shapeRenderer.rect(
                    prop.getCenterX() - prop.getWidth() * 0.2f,
                    prop.getY(),
                    prop.getWidth() * 0.4f,
                    prop.getDepth() * 0.95f
            );
        }
    }

    private void drawForegroundPart(WorldProp prop) {
        if (prop.getType() != WorldPropType.TREE) {
            return;
        }
        shapeRenderer.setColor(WorldVisualConfig.PROP_TREE_CANOPY_COLOR);
        float canopyWidth = prop.getWidth() * 2.4f;
        float canopyHeight = prop.getHeight();
        shapeRenderer.ellipse(
                prop.getCenterX() - canopyWidth * 0.5f,
                prop.getY() + prop.getDepth() * 0.45f,
                canopyWidth,
                canopyHeight
        );
    }

    private void drawEntity(WorldEntity entity) {
        float radius = entity.getRadius();
        float baseX = entity.getPosition().x;
        float baseY = entity.getPosition().y;

        shapeRenderer.setColor(WorldVisualConfig.ENTITY_BODY_COLOR);
        shapeRenderer.rect(baseX - radius * 0.45f, baseY - radius * 0.5f, radius * 0.9f, radius * 0.8f);
        shapeRenderer.circle(baseX, baseY + radius * 0.25f, radius * 0.55f, 16);

        shapeRenderer.setColor(WorldVisualConfig.ENTITY_ACCENT_COLOR);
        shapeRenderer.rect(baseX - radius * 0.18f, baseY - radius * 0.1f, radius * 0.36f, radius * 0.38f);
    }

    private void drawStationBody(
            WorldLot lot,
            PlacedStation station,
            PlacedStation selectedStation,
            PlacedStation hoveredStation
    ) {
        float worldX = lot.tileToWorldX(station.getTileX());
        float worldY = lot.tileToWorldY(station.getTileY());
        float width = station.getFootprintWidthTiles() * lot.getTileSize();
        float depth = station.getFootprintHeightTiles() * lot.getTileSize();

        Color baseColor = resolveStationBaseColor(station.getType());
        Color accentColor = resolveStationAccentColor(station.getType());
        boolean selected = selectedStation != null && selectedStation.getId().equals(station.getId());
        boolean hovered = hoveredStation != null && hoveredStation.getId().equals(station.getId());

        if (selected) {
            baseColor = brighten(baseColor, 0.1f);
            accentColor = brighten(accentColor, 0.12f);
        } else if (hovered) {
            baseColor = brighten(baseColor, 0.05f);
        }

        shapeRenderer.setColor(baseColor);
        shapeRenderer.rect(worldX + 0.06f, worldY + 0.04f, width - 0.12f, depth - 0.08f);

        shapeRenderer.setColor(accentColor);
        if (station.getType() == StationType.PLOT_BED) {
            shapeRenderer.rect(worldX + 0.2f, worldY + depth * 0.55f, width - 0.4f, depth * 0.18f);
            shapeRenderer.rect(worldX + 0.2f, worldY + depth * 0.24f, width - 0.4f, depth * 0.12f);
        } else if (station.getType() == StationType.WORK_TABLE) {
            shapeRenderer.rect(worldX + 0.2f, worldY + depth * 0.38f, width - 0.4f, depth * 0.24f);
            shapeRenderer.rect(worldX + width * 0.65f, worldY + depth * 0.12f, width * 0.15f, depth * 0.2f);
        } else if (station.getType() == StationType.STORAGE_UNIT) {
            shapeRenderer.rect(worldX + 0.15f, worldY + depth * 0.15f, width * 0.36f, depth * 0.68f);
            shapeRenderer.rect(worldX + width * 0.54f, worldY + depth * 0.15f, width * 0.31f, depth * 0.68f);
        }

        shapeRenderer.setColor(applyShade(baseColor, 0.14f));
        shapeRenderer.rect(worldX + 0.1f, worldY + depth - 0.16f, width - 0.2f, 0.12f);
    }

    private void drawFilledWithTopBand(WorldProp prop, Color baseColor, float bandHeight) {
        shapeRenderer.setColor(baseColor);
        shapeRenderer.rect(prop.getX(), prop.getY(), prop.getWidth(), prop.getDepth());
        shapeRenderer.setColor(applyShade(baseColor, 0.1f));
        shapeRenderer.rect(
                prop.getX(),
                prop.getY() + Math.max(0f, prop.getDepth() - bandHeight),
                prop.getWidth(),
                Math.min(prop.getDepth(), bandHeight)
        );
    }

    private Color applyShade(Color source, float amount) {
        return new Color(
                Math.max(0f, source.r - amount),
                Math.max(0f, source.g - amount),
                Math.max(0f, source.b - amount),
                source.a
        );
    }

    private Color brighten(Color source, float amount) {
        return new Color(
                Math.min(1f, source.r + amount),
                Math.min(1f, source.g + amount),
                Math.min(1f, source.b + amount),
                source.a
        );
    }

    private Color resolveStationBaseColor(StationType type) {
        return switch (type) {
            case PLOT_BED -> WorldVisualConfig.STATION_PLOT_BED_BASE;
            case WORK_TABLE -> WorldVisualConfig.STATION_WORK_TABLE_BASE;
            case STORAGE_UNIT -> WorldVisualConfig.STATION_STORAGE_BASE;
        };
    }

    private Color resolveStationAccentColor(StationType type) {
        return switch (type) {
            case PLOT_BED -> WorldVisualConfig.STATION_PLOT_BED_ACCENT;
            case WORK_TABLE -> WorldVisualConfig.STATION_WORK_TABLE_ACCENT;
            case STORAGE_UNIT -> WorldVisualConfig.STATION_STORAGE_ACCENT;
        };
    }

    private static final class DepthItem {
        private final float sortY;
        private final WorldProp prop;
        private final PlacedStation station;
        private final WorldEntity entity;

        private DepthItem(float sortY, WorldProp prop, PlacedStation station, WorldEntity entity) {
            this.sortY = sortY;
            this.prop = prop;
            this.station = station;
            this.entity = entity;
        }

        public static DepthItem forProp(WorldProp prop) {
            return new DepthItem(prop.getSortY(), prop, null, null);
        }

        public static DepthItem forStation(PlacedStation station, WorldLot lot) {
            return new DepthItem(station.getSortY(lot), null, station, null);
        }

        public static DepthItem forEntity(WorldEntity entity) {
            return new DepthItem(entity.getSortY(), null, null, entity);
        }

        private float sortY() {
            return sortY;
        }
    }
}
