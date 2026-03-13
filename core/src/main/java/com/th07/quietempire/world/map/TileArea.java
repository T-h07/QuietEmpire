package com.th07.quietempire.world.map;

import com.badlogic.gdx.math.Rectangle;

public class TileArea {
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public TileArea(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getMaxXInclusive() {
        return x + width - 1;
    }

    public int getMaxYInclusive() {
        return y + height - 1;
    }

    public boolean containsTile(int tileX, int tileY) {
        return tileX >= x && tileY >= y && tileX < x + width && tileY < y + height;
    }

    public boolean containsArea(TileArea other) {
        return other.x >= x
                && other.y >= y
                && other.x + other.width <= x + width
                && other.y + other.height <= y + height;
    }

    public Rectangle toWorldRectangle(WorldLot lot, Rectangle out) {
        out.set(
                lot.tileToWorldX(x),
                lot.tileToWorldY(y),
                lot.getTileSize() * width,
                lot.getTileSize() * height
        );
        return out;
    }
}
