package com.th07.quietempire.world.render;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.map.GroundBaseType;
import com.th07.quietempire.world.map.GroundDecalType;
import com.th07.quietempire.world.map.WorldLot;

public class GroundLayerRenderer {
    private final ShapeRenderer shapeRenderer;

    public GroundLayerRenderer(ShapeRenderer shapeRenderer) {
        this.shapeRenderer = shapeRenderer;
    }

    public void render(Matrix4 projection, WorldLot lot) {
        shapeRenderer.setProjectionMatrix(projection);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        for (int x = 0; x < lot.getWidthInTiles(); x++) {
            for (int y = 0; y < lot.getHeightInTiles(); y++) {
                drawBaseTile(lot, x, y);
            }
        }

        for (int x = 0; x < lot.getWidthInTiles(); x++) {
            for (int y = 0; y < lot.getHeightInTiles(); y++) {
                drawDecalTile(lot, x, y);
            }
        }

        shapeRenderer.end();
    }

    private void drawBaseTile(WorldLot lot, int tileX, int tileY) {
        float drawX = lot.tileToWorldX(tileX);
        float drawY = lot.tileToWorldY(tileY);
        float size = lot.getTileSize();

        shapeRenderer.setColor(resolveBaseColor(lot.getBaseType(tileX, tileY)));
        shapeRenderer.rect(drawX, drawY, size, size);
    }

    private void drawDecalTile(WorldLot lot, int tileX, int tileY) {
        GroundDecalType decal = lot.getDecalType(tileX, tileY);
        if (decal == GroundDecalType.NONE) {
            return;
        }

        float tileXWorld = lot.tileToWorldX(tileX);
        float tileYWorld = lot.tileToWorldY(tileY);
        float size = lot.getTileSize();

        if (decal == GroundDecalType.PATH) {
            shapeRenderer.setColor(WorldVisualConfig.TILE_DECAL_PATH);
            shapeRenderer.rect(tileXWorld + 0.08f, tileYWorld + 0.08f, size - 0.16f, size - 0.16f);
            return;
        }

        if (decal == GroundDecalType.PLOT) {
            shapeRenderer.setColor(WorldVisualConfig.TILE_DECAL_PLOT);
            shapeRenderer.rect(tileXWorld + 0.12f, tileYWorld + 0.12f, size - 0.24f, size - 0.24f);
            return;
        }

        if (decal == GroundDecalType.PATCH) {
            shapeRenderer.setColor(WorldVisualConfig.TILE_DECAL_PATCH);
            shapeRenderer.rect(tileXWorld + 0.17f, tileYWorld + 0.17f, size - 0.34f, size - 0.34f);
        }
    }

    private Color resolveBaseColor(GroundBaseType baseType) {
        return switch (baseType) {
            case SOIL_DARK -> WorldVisualConfig.TILE_BASE_SOIL_DARK;
            case SOIL_MID -> WorldVisualConfig.TILE_BASE_SOIL_MID;
            case COMPACT -> WorldVisualConfig.TILE_BASE_COMPACT;
        };
    }
}
