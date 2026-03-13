package com.th07.quietempire.world.station;

import com.badlogic.gdx.math.GridPoint2;
import com.th07.quietempire.world.map.TileArea;
import com.th07.quietempire.world.map.WorldLot;
import com.th07.quietempire.world.prop.WorldProp;
import com.th07.quietempire.world.prop.WorldPropType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StationManager {
    private final WorldLot lot;
    private final TileArea buildableArea;
    private final boolean[][] staticBlockedTiles;
    private final List<PlacedStation> placedStations;

    private String selectedStationId;
    private String hoveredStationId;
    private int nextStationId;

    public StationManager(WorldLot lot, TileArea buildableArea, List<WorldProp> staticProps) {
        this.lot = lot;
        this.buildableArea = buildableArea;
        this.staticBlockedTiles = new boolean[lot.getWidthInTiles()][lot.getHeightInTiles()];
        this.placedStations = new ArrayList<>();
        this.nextStationId = 1;
        markStaticBlockedTiles(staticProps);
    }

    public List<PlacedStation> getPlacedStations() {
        return Collections.unmodifiableList(placedStations);
    }

    public TileArea getBuildableArea() {
        return buildableArea;
    }

    public StationPlacementCheck validatePlacement(StationType type, int tileX, int tileY) {
        TileArea footprint = new TileArea(tileX, tileY, type.getFootprintWidthTiles(), type.getFootprintHeightTiles());

        boolean outOfWorldBounds =
                footprint.getX() < 0
                        || footprint.getY() < 0
                        || footprint.getMaxXInclusive() >= lot.getWidthInTiles()
                        || footprint.getMaxYInclusive() >= lot.getHeightInTiles();

        boolean outsideBuildArea = !buildableArea.containsArea(footprint);

        List<GridPoint2> blockedTiles = new ArrayList<>();
        if (!outOfWorldBounds) {
            for (int x = footprint.getX(); x <= footprint.getMaxXInclusive(); x++) {
                for (int y = footprint.getY(); y <= footprint.getMaxYInclusive(); y++) {
                    if (isTileBlocked(x, y)) {
                        blockedTiles.add(new GridPoint2(x, y));
                    }
                }
            }
        }

        boolean valid = !outOfWorldBounds && !outsideBuildArea && blockedTiles.isEmpty();
        return new StationPlacementCheck(footprint, valid, outOfWorldBounds, outsideBuildArea, blockedTiles);
    }

    public PlacedStation placeStation(StationType type, int tileX, int tileY) {
        StationPlacementCheck check = validatePlacement(type, tileX, tileY);
        if (!check.isValid()) {
            return null;
        }

        PlacedStation station = new PlacedStation("station-" + nextStationId++, type, tileX, tileY);
        placedStations.add(station);
        selectedStationId = station.getId();
        return station;
    }

    public PlacedStation findStationAtWorld(float worldX, float worldY) {
        PlacedStation best = null;
        float bestSortY = Float.NEGATIVE_INFINITY;

        for (PlacedStation station : placedStations) {
            if (!station.containsWorldPoint(lot, worldX, worldY)) {
                continue;
            }
            float sortY = station.getSortY(lot);
            if (best == null || sortY > bestSortY) {
                best = station;
                bestSortY = sortY;
            }
        }

        return best;
    }

    public void setHoveredStation(PlacedStation station) {
        hoveredStationId = station != null ? station.getId() : null;
    }

    public PlacedStation getHoveredStation() {
        return findById(hoveredStationId);
    }

    public void selectStation(PlacedStation station) {
        selectedStationId = station != null ? station.getId() : null;
    }

    public PlacedStation getSelectedStation() {
        return findById(selectedStationId);
    }

    public void clearSelection() {
        selectedStationId = null;
    }

    private boolean isTileBlocked(int tileX, int tileY) {
        if (staticBlockedTiles[tileX][tileY]) {
            return true;
        }
        for (PlacedStation station : placedStations) {
            TileArea area = station.getTileArea();
            if (area.containsTile(tileX, tileY)) {
                return true;
            }
        }
        return false;
    }

    private void markStaticBlockedTiles(List<WorldProp> staticProps) {
        for (WorldProp prop : staticProps) {
            if (!isBlockingProp(prop.getType())) {
                continue;
            }

            int startX = lot.worldToTileX(prop.getX());
            int startY = lot.worldToTileY(prop.getY());
            int endX = lot.worldToTileX(prop.getX() + prop.getWidth() - 0.001f);
            int endY = lot.worldToTileY(prop.getY() + prop.getDepth() - 0.001f);

            for (int x = Math.max(0, startX); x <= Math.min(lot.getWidthInTiles() - 1, endX); x++) {
                for (int y = Math.max(0, startY); y <= Math.min(lot.getHeightInTiles() - 1, endY); y++) {
                    staticBlockedTiles[x][y] = true;
                }
            }
        }
    }

    private boolean isBlockingProp(WorldPropType type) {
        return type == WorldPropType.STORAGE
                || type == WorldPropType.WORKSTATION
                || type == WorldPropType.BLOCKER
                || type == WorldPropType.TREE;
    }

    private PlacedStation findById(String id) {
        if (id == null) {
            return null;
        }
        for (PlacedStation station : placedStations) {
            if (station.getId().equals(id)) {
                return station;
            }
        }
        return null;
    }
}
