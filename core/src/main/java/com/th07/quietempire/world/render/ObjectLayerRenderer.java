package com.th07.quietempire.world.render;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.entity.WorldEntity;
import com.th07.quietempire.world.prop.WorldProp;
import com.th07.quietempire.world.prop.WorldPropType;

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
            List<WorldProp> props,
            List<WorldEntity> entities,
            boolean renderShadows
    ) {
        shapeRenderer.setProjectionMatrix(projection);

        if (renderShadows) {
            renderShadows(props, entities);
        }

        renderDepthSorted(props, entities);
        renderForegroundCaps(props);
    }

    private void renderShadows(List<WorldProp> props, List<WorldEntity> entities) {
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

        shapeRenderer.end();
    }

    private void renderDepthSorted(List<WorldProp> props, List<WorldEntity> entities) {
        depthItems.clear();

        for (WorldProp prop : props) {
            depthItems.add(DepthItem.forProp(prop));
        }
        for (WorldEntity entity : entities) {
            depthItems.add(DepthItem.forEntity(entity));
        }

        depthItems.sort(DEPTH_ASCENDING);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        for (DepthItem item : depthItems) {
            if (item.prop != null) {
                drawPropBody(item.prop);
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

    private static final class DepthItem {
        private final float sortY;
        private final WorldProp prop;
        private final WorldEntity entity;

        private DepthItem(float sortY, WorldProp prop, WorldEntity entity) {
            this.sortY = sortY;
            this.prop = prop;
            this.entity = entity;
        }

        public static DepthItem forProp(WorldProp prop) {
            return new DepthItem(prop.getSortY(), prop, null);
        }

        public static DepthItem forEntity(WorldEntity entity) {
            return new DepthItem(entity.getSortY(), null, entity);
        }

        private float sortY() {
            return sortY;
        }
    }
}
