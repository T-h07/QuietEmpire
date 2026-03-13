package com.th07.quietempire.world.render;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.map.WorldLot;
import com.th07.quietempire.world.overlay.WorldOverlayState;

import java.util.List;

public class OverlayLayerRenderer {
    private final ShapeRenderer shapeRenderer;

    public OverlayLayerRenderer(ShapeRenderer shapeRenderer) {
        this.shapeRenderer = shapeRenderer;
    }

    public void render(Matrix4 projection, WorldLot lot, WorldOverlayState overlayState) {
        shapeRenderer.setProjectionMatrix(projection);
        drawFilledOverlays(lot, overlayState);
        drawLineOverlays(lot, overlayState);
    }

    private void drawFilledOverlays(WorldLot lot, WorldOverlayState overlayState) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);

        Rectangle workZone = overlayState.getWorkZoneBounds();
        shapeRenderer.setColor(WorldVisualConfig.OVERLAY_WORKZONE_FILL);
        shapeRenderer.rect(workZone.x, workZone.y, workZone.width, workZone.height);

        if (overlayState.hasSelectedTile()) {
            GridPoint2 selected = overlayState.getSelectedTile();
            shapeRenderer.setColor(WorldVisualConfig.OVERLAY_SELECTION_FILL);
            shapeRenderer.rect(
                    lot.tileToWorldX(selected.x),
                    lot.tileToWorldY(selected.y),
                    lot.getTileSize(),
                    lot.getTileSize()
            );
        }

        if (overlayState.hasSelectedTile()) {
            Rectangle preview = overlayState.getPlacementPreviewBounds();
            shapeRenderer.setColor(WorldVisualConfig.OVERLAY_PREVIEW_FILL);
            shapeRenderer.rect(preview.x, preview.y, preview.width, preview.height);
        }

        shapeRenderer.end();
    }

    private void drawLineOverlays(WorldLot lot, WorldOverlayState overlayState) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);

        Rectangle workZone = overlayState.getWorkZoneBounds();
        shapeRenderer.setColor(WorldVisualConfig.OVERLAY_WORKZONE_LINE);
        shapeRenderer.rect(workZone.x, workZone.y, workZone.width, workZone.height);

        drawRouteLine(overlayState.getRouteLinePoints());

        if (overlayState.hasSelectedTile()) {
            GridPoint2 selected = overlayState.getSelectedTile();
            shapeRenderer.setColor(WorldVisualConfig.OVERLAY_SELECTION_LINE);
            shapeRenderer.rect(
                    lot.tileToWorldX(selected.x),
                    lot.tileToWorldY(selected.y),
                    lot.getTileSize(),
                    lot.getTileSize()
            );
        }

        if (overlayState.hasHoveredTile()) {
            GridPoint2 hovered = overlayState.getHoveredTile();
            shapeRenderer.setColor(WorldVisualConfig.OVERLAY_HOVER_LINE);
            shapeRenderer.rect(
                    lot.tileToWorldX(hovered.x),
                    lot.tileToWorldY(hovered.y),
                    lot.getTileSize(),
                    lot.getTileSize()
            );
        }

        if (overlayState.hasSelectedTile()) {
            Rectangle preview = overlayState.getPlacementPreviewBounds();
            shapeRenderer.setColor(WorldVisualConfig.OVERLAY_PREVIEW_LINE);
            shapeRenderer.rect(preview.x, preview.y, preview.width, preview.height);
        }

        shapeRenderer.end();
    }

    private void drawRouteLine(List<Vector2> route) {
        if (route.size() < 2) {
            return;
        }
        shapeRenderer.setColor(WorldVisualConfig.OVERLAY_ROUTE_LINE);
        for (int i = 0; i < route.size(); i++) {
            Vector2 from = route.get(i);
            Vector2 to = route.get((i + 1) % route.size());
            shapeRenderer.line(from.x, from.y, to.x, to.y);
        }
    }
}
