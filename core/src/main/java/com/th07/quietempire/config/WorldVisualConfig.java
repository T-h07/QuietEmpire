package com.th07.quietempire.config;

import com.badlogic.gdx.graphics.Color;

public final class WorldVisualConfig {
    public static final int TILE_PIXEL_SIZE = 32;
    public static final float TILE_SIZE_WORLD_UNITS = 1f;

    public static final int LOT_WIDTH_TILES = 42;
    public static final int LOT_HEIGHT_TILES = 28;
    public static final float WORLD_ORIGIN_X = 0f;
    public static final float WORLD_ORIGIN_Y = 0f;

    public static final float VIEWPORT_WIDTH_UNITS = 28f;
    public static final float VIEWPORT_HEIGHT_UNITS = 16f;

    public static final float CAMERA_MOVE_SPEED_UNITS = 14f;
    public static final float CAMERA_ZOOM_MIN = 0.7f;
    public static final float CAMERA_ZOOM_MAX = 2.0f;
    public static final float CAMERA_ZOOM_STEP = 0.1f;
    public static final float CAMERA_SCROLL_ZOOM_STEP = 0.065f;

    public static final boolean DEBUG_GRID_DEFAULT = false;
    public static final boolean DEBUG_OVERLAYS_DEFAULT = true;
    public static final boolean DEBUG_SHADOWS_DEFAULT = true;
    public static final boolean DEBUG_HOVER_COORDS_DEFAULT = false;
    public static final boolean DEBUG_TEXT_DEFAULT = false;

    public static final Color CLEAR_COLOR = new Color(0.025f, 0.03f, 0.034f, 1f);

    public static final Color TILE_BASE_SOIL_DARK = new Color(0.094f, 0.102f, 0.108f, 1f);
    public static final Color TILE_BASE_SOIL_MID = new Color(0.106f, 0.116f, 0.123f, 1f);
    public static final Color TILE_BASE_COMPACT = new Color(0.127f, 0.136f, 0.144f, 1f);

    public static final Color TILE_DECAL_PATH = new Color(0.156f, 0.164f, 0.172f, 1f);
    public static final Color TILE_DECAL_PLOT = new Color(0.128f, 0.166f, 0.138f, 1f);
    public static final Color TILE_DECAL_PATCH = new Color(0.145f, 0.134f, 0.118f, 1f);

    public static final Color SHADOW_COLOR = new Color(0f, 0f, 0f, 0.36f);

    public static final Color PROP_FENCE_COLOR = new Color(0.286f, 0.295f, 0.304f, 1f);
    public static final Color PROP_STORAGE_COLOR = new Color(0.28f, 0.34f, 0.38f, 1f);
    public static final Color PROP_WORKSTATION_COLOR = new Color(0.35f, 0.305f, 0.26f, 1f);
    public static final Color PROP_BLOCKER_COLOR = new Color(0.28f, 0.27f, 0.3f, 1f);
    public static final Color PROP_TREE_TRUNK_COLOR = new Color(0.265f, 0.21f, 0.17f, 1f);
    public static final Color PROP_TREE_CANOPY_COLOR = new Color(0.152f, 0.238f, 0.175f, 0.94f);

    public static final Color ENTITY_BODY_COLOR = new Color(0.67f, 0.72f, 0.76f, 1f);
    public static final Color ENTITY_ACCENT_COLOR = new Color(0.22f, 0.31f, 0.39f, 1f);

    public static final Color ZONE_BUILDABLE_FILL = new Color(0.22f, 0.33f, 0.25f, 0.08f);
    public static final Color ZONE_BUILDABLE_LINE = new Color(0.34f, 0.48f, 0.38f, 0.32f);
    public static final Color ZONE_STORAGE_FILL = new Color(0.28f, 0.42f, 0.55f, 0.09f);
    public static final Color ZONE_WORK_FILL = new Color(0.46f, 0.34f, 0.24f, 0.08f);
    public static final Color OVERLAY_ROUTE_LINE = new Color(0.64f, 0.74f, 0.5f, 0.42f);

    public static final Color OVERLAY_TILE_HOVER_FILL = new Color(0.86f, 0.86f, 0.7f, 0.09f);
    public static final Color OVERLAY_TILE_HOVER_LINE = new Color(0.88f, 0.88f, 0.76f, 0.55f);
    public static final Color OVERLAY_SELECTED_OBJECT_FILL = new Color(0.58f, 0.72f, 0.9f, 0.14f);
    public static final Color OVERLAY_SELECTED_OBJECT_LINE = new Color(0.68f, 0.82f, 1f, 0.9f);
    public static final Color OVERLAY_HOVERED_OBJECT_LINE = new Color(0.78f, 0.86f, 0.96f, 0.62f);

    public static final Color OVERLAY_PLACE_VALID_FILL = new Color(0.36f, 0.66f, 0.43f, 0.16f);
    public static final Color OVERLAY_PLACE_VALID_LINE = new Color(0.55f, 0.88f, 0.63f, 0.88f);
    public static final Color OVERLAY_PLACE_INVALID_FILL = new Color(0.72f, 0.26f, 0.26f, 0.2f);
    public static final Color OVERLAY_PLACE_INVALID_LINE = new Color(0.92f, 0.38f, 0.38f, 0.9f);
    public static final Color OVERLAY_BLOCKED_TILE_FILL = new Color(0.78f, 0.24f, 0.24f, 0.2f);

    public static final Color STATION_PLOT_BED_BASE = new Color(0.26f, 0.36f, 0.28f, 1f);
    public static final Color STATION_PLOT_BED_ACCENT = new Color(0.38f, 0.52f, 0.4f, 1f);
    public static final Color STATION_WORK_TABLE_BASE = new Color(0.41f, 0.34f, 0.25f, 1f);
    public static final Color STATION_WORK_TABLE_ACCENT = new Color(0.56f, 0.46f, 0.34f, 1f);
    public static final Color STATION_STORAGE_BASE = new Color(0.31f, 0.38f, 0.44f, 1f);
    public static final Color STATION_STORAGE_ACCENT = new Color(0.47f, 0.56f, 0.62f, 1f);

    public static final Color UI_PANEL_BG = new Color(0.06f, 0.07f, 0.08f, 0.92f);
    public static final Color UI_PANEL_BORDER = new Color(0.26f, 0.29f, 0.32f, 0.9f);
    public static final Color UI_PANEL_SOFT = new Color(0.1f, 0.115f, 0.128f, 0.9f);
    public static final Color UI_BUTTON_BG = new Color(0.12f, 0.14f, 0.16f, 0.96f);
    public static final Color UI_BUTTON_ACTIVE = new Color(0.2f, 0.32f, 0.26f, 0.98f);
    public static final Color UI_BUTTON_HOTKEY = new Color(0.44f, 0.54f, 0.48f, 1f);
    public static final Color UI_TEXT_PRIMARY = new Color(0.84f, 0.88f, 0.86f, 1f);
    public static final Color UI_TEXT_MUTED = new Color(0.56f, 0.61f, 0.59f, 1f);
    public static final Color UI_TEXT_ACCENT = new Color(0.65f, 0.78f, 0.68f, 1f);

    public static final Color DEBUG_GRID_COLOR = new Color(0.24f, 0.26f, 0.28f, 0.18f);
    public static final Color DEBUG_BOUNDS_COLOR = new Color(0.44f, 0.46f, 0.5f, 0.38f);

    private WorldVisualConfig() {
    }
}
