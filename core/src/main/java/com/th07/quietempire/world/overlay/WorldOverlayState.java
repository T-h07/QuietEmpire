package com.th07.quietempire.world.overlay;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.th07.quietempire.world.map.WorldLot;

import java.util.ArrayList;
import java.util.List;

public class WorldOverlayState {
    private static final int PREVIEW_WIDTH_TILES = 3;
    private static final int PREVIEW_HEIGHT_TILES = 2;

    private final GridPoint2 hoveredTile;
    private final GridPoint2 selectedTile;
    private final Rectangle placementPreviewBounds;
    private final Rectangle workZoneBounds;
    private final List<Vector2> routeLinePoints;

    public WorldOverlayState(Rectangle workZoneBounds, List<Vector2> routeLinePoints) {
        this.hoveredTile = new GridPoint2(-1, -1);
        this.selectedTile = new GridPoint2(-1, -1);
        this.placementPreviewBounds = new Rectangle();
        this.workZoneBounds = new Rectangle(workZoneBounds);
        this.routeLinePoints = copyRoute(routeLinePoints);
    }

    public GridPoint2 getHoveredTile() {
        return hoveredTile;
    }

    public GridPoint2 getSelectedTile() {
        return selectedTile;
    }

    public Rectangle getPlacementPreviewBounds() {
        return placementPreviewBounds;
    }

    public Rectangle getWorkZoneBounds() {
        return workZoneBounds;
    }

    public List<Vector2> getRouteLinePoints() {
        return routeLinePoints;
    }

    public boolean hasHoveredTile() {
        return hoveredTile.x >= 0 && hoveredTile.y >= 0;
    }

    public boolean hasSelectedTile() {
        return selectedTile.x >= 0 && selectedTile.y >= 0;
    }

    public void setHoveredTile(int tileX, int tileY) {
        hoveredTile.set(tileX, tileY);
    }

    public void clearHoveredTile() {
        hoveredTile.set(-1, -1);
    }

    public void setSelectedTile(WorldLot lot, int tileX, int tileY) {
        selectedTile.set(tileX, tileY);
        placementPreviewBounds.set(
                lot.tileToWorldX(tileX),
                lot.tileToWorldY(tileY),
                lot.getTileSize() * PREVIEW_WIDTH_TILES,
                lot.getTileSize() * PREVIEW_HEIGHT_TILES
        );
    }

    public void clearSelectedTile() {
        selectedTile.set(-1, -1);
        placementPreviewBounds.set(0f, 0f, 0f, 0f);
    }

    private List<Vector2> copyRoute(List<Vector2> sourceRoute) {
        List<Vector2> copy = new ArrayList<>(sourceRoute.size());
        for (Vector2 point : sourceRoute) {
            copy.add(new Vector2(point));
        }
        return copy;
    }
}
