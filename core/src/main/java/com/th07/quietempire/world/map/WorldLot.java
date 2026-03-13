package com.th07.quietempire.world.map;

public class WorldLot {
    private final int widthInTiles;
    private final int heightInTiles;
    private final float tileSize;
    private final float originX;
    private final float originY;
    private final GroundBaseType[][] baseLayer;
    private final GroundDecalType[][] decalLayer;

    public WorldLot(int widthInTiles, int heightInTiles, float tileSize, float originX, float originY) {
        this.widthInTiles = widthInTiles;
        this.heightInTiles = heightInTiles;
        this.tileSize = tileSize;
        this.originX = originX;
        this.originY = originY;
        this.baseLayer = new GroundBaseType[widthInTiles][heightInTiles];
        this.decalLayer = new GroundDecalType[widthInTiles][heightInTiles];
        fillDefaults();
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

    public float getOriginX() {
        return originX;
    }

    public float getOriginY() {
        return originY;
    }

    public float getWorldWidth() {
        return widthInTiles * tileSize;
    }

    public float getWorldHeight() {
        return heightInTiles * tileSize;
    }

    public float getWorldMinX() {
        return originX;
    }

    public float getWorldMinY() {
        return originY;
    }

    public float getWorldMaxX() {
        return originX + getWorldWidth();
    }

    public float getWorldMaxY() {
        return originY + getWorldHeight();
    }

    public GroundBaseType getBaseType(int tileX, int tileY) {
        if (!containsTile(tileX, tileY)) {
            return GroundBaseType.SOIL_DARK;
        }
        return baseLayer[tileX][tileY];
    }

    public GroundDecalType getDecalType(int tileX, int tileY) {
        if (!containsTile(tileX, tileY)) {
            return GroundDecalType.NONE;
        }
        return decalLayer[tileX][tileY];
    }

    public void setBaseType(int tileX, int tileY, GroundBaseType type) {
        if (!containsTile(tileX, tileY)) {
            return;
        }
        baseLayer[tileX][tileY] = type;
    }

    public void setDecalType(int tileX, int tileY, GroundDecalType type) {
        if (!containsTile(tileX, tileY)) {
            return;
        }
        decalLayer[tileX][tileY] = type;
    }

    public boolean containsTile(int tileX, int tileY) {
        return tileX >= 0 && tileY >= 0 && tileX < widthInTiles && tileY < heightInTiles;
    }

    public int worldToTileX(float worldX) {
        return (int) Math.floor((worldX - originX) / tileSize);
    }

    public int worldToTileY(float worldY) {
        return (int) Math.floor((worldY - originY) / tileSize);
    }

    public float tileToWorldX(int tileX) {
        return originX + tileX * tileSize;
    }

    public float tileToWorldY(int tileY) {
        return originY + tileY * tileSize;
    }

    public float tileCenterWorldX(int tileX) {
        return tileToWorldX(tileX) + tileSize * 0.5f;
    }

    public float tileCenterWorldY(int tileY) {
        return tileToWorldY(tileY) + tileSize * 0.5f;
    }

    private void fillDefaults() {
        for (int x = 0; x < widthInTiles; x++) {
            for (int y = 0; y < heightInTiles; y++) {
                baseLayer[x][y] = GroundBaseType.SOIL_DARK;
                decalLayer[x][y] = GroundDecalType.NONE;
            }
        }
    }
}
