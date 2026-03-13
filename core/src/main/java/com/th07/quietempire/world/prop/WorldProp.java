package com.th07.quietempire.world.prop;

import com.th07.quietempire.world.render.WorldRenderLayer;

public class WorldProp {
    private final String id;
    private final WorldPropType type;
    private final float x;
    private final float y;
    private final float width;
    private final float depth;
    private final float height;
    private final WorldRenderLayer layer;
    private final boolean hasForegroundPart;

    public WorldProp(
            String id,
            WorldPropType type,
            float x,
            float y,
            float width,
            float depth,
            float height,
            WorldRenderLayer layer,
            boolean hasForegroundPart
    ) {
        this.id = id;
        this.type = type;
        this.x = x;
        this.y = y;
        this.width = width;
        this.depth = depth;
        this.height = height;
        this.layer = layer;
        this.hasForegroundPart = hasForegroundPart;
    }

    public String getId() {
        return id;
    }

    public WorldPropType getType() {
        return type;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public float getWidth() {
        return width;
    }

    public float getDepth() {
        return depth;
    }

    public float getHeight() {
        return height;
    }

    public WorldRenderLayer getLayer() {
        return layer;
    }

    public boolean hasForegroundPart() {
        return hasForegroundPart;
    }

    public float getSortY() {
        return y + depth;
    }

    public float getCenterX() {
        return x + width * 0.5f;
    }

    public float getCenterY() {
        return y + depth * 0.5f;
    }
}
