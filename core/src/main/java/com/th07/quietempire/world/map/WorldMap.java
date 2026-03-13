package com.th07.quietempire.world.map;

public class WorldMap {
    private final int widthInTiles;
    private final int heightInTiles;
    private final float tileSize;

    public WorldMap(int widthInTiles, int heightInTiles, float tileSize) {
        this.widthInTiles = widthInTiles;
        this.heightInTiles = heightInTiles;
        this.tileSize = tileSize;
    }

    public int getWidthInTiles() {
        return widthInTiles;
    }

    public int getHeightInTiles() {
        return heightInTiles;
    }

    public float getTileSize() {
        return tileSize;
    }

    public float getWorldWidth() {
        return widthInTiles * tileSize;
    }

    public float getWorldHeight() {
        return heightInTiles * tileSize;
    }
}
