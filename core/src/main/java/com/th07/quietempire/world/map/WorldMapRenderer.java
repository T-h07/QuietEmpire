package com.th07.quietempire.world.map;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Vector2;

public class WorldMapRenderer {
    private final ShapeRenderer shapeRenderer;
    private final WorldMap worldMap;

    public WorldMapRenderer(ShapeRenderer shapeRenderer, WorldMap worldMap) {
        this.shapeRenderer = shapeRenderer;
        this.worldMap = worldMap;
    }

    public void render(Matrix4 projection, boolean renderGrid, Vector2 markerPosition) {
        shapeRenderer.setProjectionMatrix(projection);
        drawGroundLayer(markerPosition);

        if (renderGrid) {
            drawGridLayer();
        }
    }

    private void drawGroundLayer(Vector2 markerPosition) {
        float worldWidth = worldMap.getWorldWidth();
        float worldHeight = worldMap.getWorldHeight();
        float districtInset = worldMap.getTileSize() * 6f;

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.08f, 0.09f, 0.1f, 1f);
        shapeRenderer.rect(0f, 0f, worldWidth, worldHeight);

        shapeRenderer.setColor(0.12f, 0.14f, 0.15f, 1f);
        shapeRenderer.rect(
                districtInset,
                districtInset,
                worldWidth - districtInset * 2f,
                worldHeight - districtInset * 2f
        );

        shapeRenderer.setColor(0.28f, 0.42f, 0.36f, 1f);
        shapeRenderer.circle(markerPosition.x, markerPosition.y, 0.35f, 18);
        shapeRenderer.end();
    }

    private void drawGridLayer() {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(0.2f, 0.23f, 0.25f, 0.7f);

        float tileSize = worldMap.getTileSize();
        float worldWidth = worldMap.getWorldWidth();
        float worldHeight = worldMap.getWorldHeight();

        for (int x = 0; x <= worldMap.getWidthInTiles(); x++) {
            float lineX = x * tileSize;
            shapeRenderer.line(lineX, 0f, lineX, worldHeight);
        }

        for (int y = 0; y <= worldMap.getHeightInTiles(); y++) {
            float lineY = y * tileSize;
            shapeRenderer.line(0f, lineY, worldWidth, lineY);
        }

        shapeRenderer.end();
    }
}
