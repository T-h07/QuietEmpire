package com.th07.quietempire.config;

import com.badlogic.gdx.graphics.Color;

public final class WorldVisualConfig {
    public static final int TILE_PIXEL_SIZE = 32;
    public static final float TILE_SIZE_WORLD_UNITS = 1f;

    public static final int LOT_WIDTH_TILES = 42;
    public static final int LOT_HEIGHT_TILES = 28;
    public static final float WORLD_ORIGIN_X = 0f;
    public static final float WORLD_ORIGIN_Y = 0f;

    public static final float VIEWPORT_WIDTH_UNITS = 30f;
    public static final float VIEWPORT_HEIGHT_UNITS = 17f;

    public static final float CAMERA_MOVE_SPEED_UNITS = 17f;
    public static final float CAMERA_ZOOM_MIN = 0.7f;
    public static final float CAMERA_ZOOM_MAX = 1.8f;
    public static final float CAMERA_ZOOM_STEP = 0.1f;
    public static final float CAMERA_SCROLL_ZOOM_STEP = 0.075f;

    public static final boolean DEBUG_GRID_DEFAULT = true;
    public static final boolean DEBUG_OVERLAYS_DEFAULT = true;
    public static final boolean DEBUG_SHADOWS_DEFAULT = true;
    public static final boolean DEBUG_HOVER_COORDS_DEFAULT = true;

    public static final Color CLEAR_COLOR = new Color(0.035f, 0.04f, 0.045f, 1f);

    public static final Color TILE_BASE_SOIL_DARK = new Color(0.125f, 0.13f, 0.135f, 1f);
    public static final Color TILE_BASE_SOIL_MID = new Color(0.145f, 0.15f, 0.16f, 1f);
    public static final Color TILE_BASE_COMPACT = new Color(0.16f, 0.165f, 0.17f, 1f);

    public static final Color TILE_DECAL_PATH = new Color(0.24f, 0.25f, 0.255f, 1f);
    public static final Color TILE_DECAL_PLOT = new Color(0.19f, 0.235f, 0.195f, 1f);
    public static final Color TILE_DECAL_PATCH = new Color(0.205f, 0.185f, 0.16f, 1f);

    public static final Color SHADOW_COLOR = new Color(0f, 0f, 0f, 0.28f);

    public static final Color PROP_FENCE_COLOR = new Color(0.34f, 0.35f, 0.36f, 1f);
    public static final Color PROP_STORAGE_COLOR = new Color(0.36f, 0.42f, 0.46f, 1f);
    public static final Color PROP_WORKSTATION_COLOR = new Color(0.42f, 0.36f, 0.3f, 1f);
    public static final Color PROP_BLOCKER_COLOR = new Color(0.33f, 0.31f, 0.35f, 1f);
    public static final Color PROP_TREE_TRUNK_COLOR = new Color(0.31f, 0.24f, 0.18f, 1f);
    public static final Color PROP_TREE_CANOPY_COLOR = new Color(0.2f, 0.31f, 0.23f, 0.95f);

    public static final Color ENTITY_BODY_COLOR = new Color(0.72f, 0.77f, 0.82f, 1f);
    public static final Color ENTITY_ACCENT_COLOR = new Color(0.26f, 0.35f, 0.42f, 1f);

    public static final Color OVERLAY_WORKZONE_FILL = new Color(0.23f, 0.38f, 0.28f, 0.16f);
    public static final Color OVERLAY_WORKZONE_LINE = new Color(0.32f, 0.62f, 0.42f, 0.78f);
    public static final Color OVERLAY_ROUTE_LINE = new Color(0.7f, 0.82f, 0.58f, 0.78f);
    public static final Color OVERLAY_SELECTION_FILL = new Color(0.56f, 0.68f, 0.84f, 0.2f);
    public static final Color OVERLAY_SELECTION_LINE = new Color(0.7f, 0.84f, 0.98f, 0.95f);
    public static final Color OVERLAY_HOVER_LINE = new Color(0.92f, 0.92f, 0.8f, 0.92f);
    public static final Color OVERLAY_PREVIEW_FILL = new Color(0.66f, 0.54f, 0.38f, 0.16f);
    public static final Color OVERLAY_PREVIEW_LINE = new Color(0.82f, 0.66f, 0.48f, 0.9f);

    public static final Color DEBUG_GRID_COLOR = new Color(0.24f, 0.26f, 0.28f, 0.45f);
    public static final Color DEBUG_BOUNDS_COLOR = new Color(0.44f, 0.46f, 0.5f, 0.8f);

    private WorldVisualConfig() {
    }
}
