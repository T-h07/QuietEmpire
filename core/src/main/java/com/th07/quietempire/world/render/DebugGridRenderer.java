package com.th07.quietempire.world.render;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.map.WorldLot;

public class DebugGridRenderer {
    private final ShapeRenderer shapeRenderer;

    public DebugGridRenderer(ShapeRenderer shapeRenderer) {
        this.shapeRenderer = shapeRenderer;
    }

    public void render(Matrix4 projection, WorldLot lot) {
        shapeRenderer.setProjectionMatrix(projection);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        shapeRenderer.setColor(WorldVisualConfig.DEBUG_GRID_COLOR);
        for (int x = 0; x <= lot.getWidthInTiles(); x++) {
            float lineX = lot.tileToWorldX(x);
            shapeRenderer.line(lineX, lot.getWorldMinY(), lineX, lot.getWorldMaxY());
        }
        for (int y = 0; y <= lot.getHeightInTiles(); y++) {
            float lineY = lot.tileToWorldY(y);
            shapeRenderer.line(lot.getWorldMinX(), lineY, lot.getWorldMaxX(), lineY);
        }

        shapeRenderer.setColor(WorldVisualConfig.DEBUG_BOUNDS_COLOR);
        shapeRenderer.rect(lot.getWorldMinX(), lot.getWorldMinY(), lot.getWorldWidth(), lot.getWorldHeight());

        shapeRenderer.end();
    }
}
