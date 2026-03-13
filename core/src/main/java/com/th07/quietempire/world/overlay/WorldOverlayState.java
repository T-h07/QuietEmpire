package com.th07.quietempire.world.overlay;

import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Vector2;
import com.th07.quietempire.world.map.TileArea;
import com.th07.quietempire.world.station.StationPlacementCheck;

import java.util.ArrayList;
import java.util.List;

public class WorldOverlayState {
    private final GridPoint2 hoveredTile;
    private final TileArea buildableArea;
    private final TileArea storageArea;
    private final TileArea workstationArea;
    private final List<Vector2> routeLinePoints;

    private TileArea selectedStationArea;
    private TileArea hoveredStationArea;
    private StationPlacementCheck placementCheck;

    public WorldOverlayState(
            TileArea buildableArea,
            TileArea storageArea,
            TileArea workstationArea,
            List<Vector2> routeLinePoints
    ) {
        this.hoveredTile = new GridPoint2(-1, -1);
        this.buildableArea = buildableArea;
        this.storageArea = storageArea;
        this.workstationArea = workstationArea;
        this.routeLinePoints = copyRoute(routeLinePoints);
        this.selectedStationArea = null;
        this.hoveredStationArea = null;
        this.placementCheck = null;
    }

    public GridPoint2 getHoveredTile() {
        return hoveredTile;
    }

    public TileArea getBuildableArea() {
        return buildableArea;
    }

    public TileArea getStorageArea() {
        return storageArea;
    }

    public TileArea getWorkstationArea() {
        return workstationArea;
    }

    public List<Vector2> getRouteLinePoints() {
        return routeLinePoints;
    }

    public TileArea getSelectedStationArea() {
        return selectedStationArea;
    }

    public TileArea getHoveredStationArea() {
        return hoveredStationArea;
    }

    public StationPlacementCheck getPlacementCheck() {
        return placementCheck;
    }

    public boolean hasHoveredTile() {
        return hoveredTile.x >= 0 && hoveredTile.y >= 0;
    }

    public boolean hasSelectedStationArea() {
        return selectedStationArea != null;
    }

    public boolean hasHoveredStationArea() {
        return hoveredStationArea != null;
    }

    public boolean hasPlacementCheck() {
        return placementCheck != null;
    }

    public void setHoveredTile(int tileX, int tileY) {
        hoveredTile.set(tileX, tileY);
    }

    public void clearHoveredTile() {
        hoveredTile.set(-1, -1);
    }

    public void setSelectedStationArea(TileArea selectedStationArea) {
        this.selectedStationArea = selectedStationArea;
    }

    public void clearSelectedStationArea() {
        this.selectedStationArea = null;
    }

    public void setHoveredStationArea(TileArea hoveredStationArea) {
        this.hoveredStationArea = hoveredStationArea;
    }

    public void clearHoveredStationArea() {
        this.hoveredStationArea = null;
    }

    public void setPlacementCheck(StationPlacementCheck placementCheck) {
        this.placementCheck = placementCheck;
    }

    public void clearPlacementCheck() {
        this.placementCheck = null;
    }

    private List<Vector2> copyRoute(List<Vector2> sourceRoute) {
        List<Vector2> copy = new ArrayList<>(sourceRoute.size());
        for (Vector2 point : sourceRoute) {
            copy.add(new Vector2(point));
        }
        return copy;
    }
}
