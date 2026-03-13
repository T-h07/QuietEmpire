package com.th07.quietempire.config;

public final class GameConfig {
    public static final String WINDOW_TITLE = "Quiet Empire";
    public static final int WINDOW_WIDTH = 1280;
    public static final int WINDOW_HEIGHT = 720;

    public static final float UI_VIEWPORT_WIDTH = 1280f;
    public static final float UI_VIEWPORT_HEIGHT = 720f;

    public static final float WORLD_VIEWPORT_WIDTH = 32f;
    public static final float WORLD_VIEWPORT_HEIGHT = 18f;

    public static final int WORLD_MAP_WIDTH_TILES = 96;
    public static final int WORLD_MAP_HEIGHT_TILES = 96;
    public static final float WORLD_TILE_SIZE = 1f;

    public static final float CAMERA_MOVE_SPEED_UNITS = 20f;

    public static final boolean DEBUG_SHOW_FPS = true;
    public static final boolean DEBUG_GRID_ENABLED = true;

    private GameConfig() {
    }
}
