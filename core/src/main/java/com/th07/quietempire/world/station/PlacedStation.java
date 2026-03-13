package com.th07.quietempire.world.station;

import com.badlogic.gdx.math.Rectangle;
import com.th07.quietempire.world.map.TileArea;
import com.th07.quietempire.world.map.WorldLot;

public class PlacedStation {
    private final String id;
    private final StationType type;
    private final int tileX;
    private final int tileY;

    public PlacedStation(String id, StationType type, int tileX, int tileY) {
        this.id = id;
        this.type = type;
        this.tileX = tileX;
        this.tileY = tileY;
    }

    public String getId() {
        return id;
    }

    public StationType getType() {
        return type;
    }

    public int getTileX() {
        return tileX;
    }

    public int getTileY() {
        return tileY;
    }

    public int getFootprintWidthTiles() {
        return type.getFootprintWidthTiles();
    }

    public int getFootprintHeightTiles() {
        return type.getFootprintHeightTiles();
    }

    public TileArea getTileArea() {
        return new TileArea(tileX, tileY, getFootprintWidthTiles(), getFootprintHeightTiles());
    }

    public float getSortY(WorldLot lot) {
        return lot.tileToWorldY(tileY + getFootprintHeightTiles());
    }

    public Rectangle toWorldBounds(WorldLot lot, Rectangle out) {
        out.set(
                lot.tileToWorldX(tileX),
                lot.tileToWorldY(tileY),
                lot.getTileSize() * getFootprintWidthTiles(),
                lot.getTileSize() * getFootprintHeightTiles()
        );
        return out;
    }

    public boolean containsWorldPoint(WorldLot lot, float worldX, float worldY) {
        float minX = lot.tileToWorldX(tileX);
        float minY = lot.tileToWorldY(tileY);
        float maxX = minX + lot.getTileSize() * getFootprintWidthTiles();
        float maxY = minY + lot.getTileSize() * getFootprintHeightTiles();
        return worldX >= minX && worldX <= maxX && worldY >= minY && worldY <= maxY;
    }
}
