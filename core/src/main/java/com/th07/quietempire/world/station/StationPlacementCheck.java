package com.th07.quietempire.world.station;

import com.badlogic.gdx.math.GridPoint2;
import com.th07.quietempire.world.map.TileArea;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StationPlacementCheck {
    private final TileArea footprint;
    private final boolean valid;
    private final boolean outOfWorldBounds;
    private final boolean outsideBuildArea;
    private final List<GridPoint2> blockedTiles;

    public StationPlacementCheck(
            TileArea footprint,
            boolean valid,
            boolean outOfWorldBounds,
            boolean outsideBuildArea,
            List<GridPoint2> blockedTiles
    ) {
        this.footprint = footprint;
        this.valid = valid;
        this.outOfWorldBounds = outOfWorldBounds;
        this.outsideBuildArea = outsideBuildArea;
        this.blockedTiles = Collections.unmodifiableList(copyTiles(blockedTiles));
    }

    public TileArea getFootprint() {
        return footprint;
    }

    public boolean isValid() {
        return valid;
    }

    public boolean isOutOfWorldBounds() {
        return outOfWorldBounds;
    }

    public boolean isOutsideBuildArea() {
        return outsideBuildArea;
    }

    public List<GridPoint2> getBlockedTiles() {
        return blockedTiles;
    }

    private List<GridPoint2> copyTiles(List<GridPoint2> source) {
        List<GridPoint2> copy = new ArrayList<>(source.size());
        for (GridPoint2 point : source) {
            copy.add(new GridPoint2(point));
        }
        return copy;
    }
}
