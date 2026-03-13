package com.th07.quietempire.world.render;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Matrix4;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.map.TileArea;
import com.th07.quietempire.world.map.WorldLot;
import com.th07.quietempire.world.overlay.WorldOverlayState;
import com.th07.quietempire.world.station.StationPlacementCheck;

import java.util.List;

public class OverlayLayerRenderer {
    private final ShapeRenderer shapeRenderer;
    private final Rectangle scratchAreaBounds;

    public OverlayLayerRenderer(ShapeRenderer shapeRenderer) {
        this.shapeRenderer = shapeRenderer;
        this.scratchAreaBounds = new Rectangle();
    }

    public void render(Matrix4 projection, WorldLot lot, WorldOverlayState overlayState) {
        shapeRenderer.setProjectionMatrix(projection);
        drawAreaOverlays(lot, overlayState);
        drawInteractionOverlays(lot, overlayState);
    }

    private void drawAreaOverlays(WorldLot lot, WorldOverlayState overlayState) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        drawAreaFill(lot, overlayState.getBuildableArea(), WorldVisualConfig.ZONE_BUILDABLE_FILL);
        drawAreaFill(lot, overlayState.getStorageArea(), WorldVisualConfig.ZONE_STORAGE_FILL);
        drawAreaFill(lot, overlayState.getWorkstationArea(), WorldVisualConfig.ZONE_WORK_FILL);
        shapeRenderer.end();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        drawAreaLine(lot, overlayState.getBuildableArea(), WorldVisualConfig.ZONE_BUILDABLE_LINE);
        drawRouteLine(overlayState.getRouteLinePoints());
        shapeRenderer.end();
    }

    private void drawInteractionOverlays(WorldLot lot, WorldOverlayState overlayState) {
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        if (overlayState.hasHoveredTile()) {
            GridPoint2 hovered = overlayState.getHoveredTile();
            shapeRenderer.setColor(WorldVisualConfig.OVERLAY_TILE_HOVER_FILL);
            shapeRenderer.rect(
                    lot.tileToWorldX(hovered.x),
                    lot.tileToWorldY(hovered.y),
                    lot.getTileSize(),
                    lot.getTileSize()
            );
        }
        if (overlayState.hasSelectedStationArea()) {
            drawAreaFill(lot, overlayState.getSelectedStationArea(), WorldVisualConfig.OVERLAY_SELECTED_OBJECT_FILL);
        }
        drawPlacementFill(lot, overlayState);
        shapeRenderer.end();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        if (overlayState.hasHoveredTile()) {
            GridPoint2 hovered = overlayState.getHoveredTile();
            shapeRenderer.setColor(WorldVisualConfig.OVERLAY_TILE_HOVER_LINE);
            shapeRenderer.rect(
                    lot.tileToWorldX(hovered.x),
                    lot.tileToWorldY(hovered.y),
                    lot.getTileSize(),
                    lot.getTileSize()
            );
        }
        if (overlayState.hasHoveredStationArea()) {
            drawAreaLine(lot, overlayState.getHoveredStationArea(), WorldVisualConfig.OVERLAY_HOVERED_OBJECT_LINE);
        }
        if (overlayState.hasSelectedStationArea()) {
            drawAreaLine(lot, overlayState.getSelectedStationArea(), WorldVisualConfig.OVERLAY_SELECTED_OBJECT_LINE);
        }
        drawPlacementLine(lot, overlayState);
        shapeRenderer.end();
    }

    private void drawPlacementFill(WorldLot lot, WorldOverlayState overlayState) {
        if (!overlayState.hasPlacementCheck()) {
            return;
        }
        StationPlacementCheck check = overlayState.getPlacementCheck();
        drawAreaFill(
                lot,
                check.getFootprint(),
                check.isValid() ? WorldVisualConfig.OVERLAY_PLACE_VALID_FILL : WorldVisualConfig.OVERLAY_PLACE_INVALID_FILL
        );
        shapeRenderer.setColor(WorldVisualConfig.OVERLAY_BLOCKED_TILE_FILL);
        for (GridPoint2 blockedTile : check.getBlockedTiles()) {
            shapeRenderer.rect(
                    lot.tileToWorldX(blockedTile.x),
                    lot.tileToWorldY(blockedTile.y),
                    lot.getTileSize(),
                    lot.getTileSize()
            );
        }
    }

    private void drawPlacementLine(WorldLot lot, WorldOverlayState overlayState) {
        if (!overlayState.hasPlacementCheck()) {
            return;
        }
        StationPlacementCheck check = overlayState.getPlacementCheck();
        drawAreaLine(
                lot,
                check.getFootprint(),
                check.isValid() ? WorldVisualConfig.OVERLAY_PLACE_VALID_LINE : WorldVisualConfig.OVERLAY_PLACE_INVALID_LINE
        );
    }

    private void drawRouteLine(List<Vector2> route) {
        if (route.size() < 2) {
            return;
        }
        shapeRenderer.setColor(WorldVisualConfig.OVERLAY_ROUTE_LINE);
        for (int i = 0; i < route.size() - 1; i++) {
            Vector2 from = route.get(i);
            Vector2 to = route.get(i + 1);
            shapeRenderer.line(from.x, from.y, to.x, to.y);
        }
    }

    private void drawAreaFill(WorldLot lot, TileArea area, com.badlogic.gdx.graphics.Color color) {
        area.toWorldRectangle(lot, scratchAreaBounds);
        shapeRenderer.setColor(color);
        shapeRenderer.rect(scratchAreaBounds.x, scratchAreaBounds.y, scratchAreaBounds.width, scratchAreaBounds.height);
    }

    private void drawAreaLine(WorldLot lot, TileArea area, com.badlogic.gdx.graphics.Color color) {
        area.toWorldRectangle(lot, scratchAreaBounds);
        shapeRenderer.setColor(color);
        shapeRenderer.rect(scratchAreaBounds.x, scratchAreaBounds.y, scratchAreaBounds.width, scratchAreaBounds.height);
    }
}
