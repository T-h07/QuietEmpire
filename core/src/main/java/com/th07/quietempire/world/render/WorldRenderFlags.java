package com.th07.quietempire.world.render;

import com.th07.quietempire.config.WorldVisualConfig;

public class WorldRenderFlags {
    private boolean gridVisible;
    private boolean overlaysVisible;
    private boolean shadowsVisible;
    private boolean hoverCoordinatesVisible;
    private boolean debugTextVisible;

    public WorldRenderFlags() {
        gridVisible = WorldVisualConfig.DEBUG_GRID_DEFAULT;
        overlaysVisible = WorldVisualConfig.DEBUG_OVERLAYS_DEFAULT;
        shadowsVisible = WorldVisualConfig.DEBUG_SHADOWS_DEFAULT;
        hoverCoordinatesVisible = WorldVisualConfig.DEBUG_HOVER_COORDS_DEFAULT;
        debugTextVisible = WorldVisualConfig.DEBUG_TEXT_DEFAULT;
    }

    public boolean isGridVisible() {
        return gridVisible;
    }

    public boolean isOverlaysVisible() {
        return overlaysVisible;
    }

    public boolean isShadowsVisible() {
        return shadowsVisible;
    }

    public boolean isHoverCoordinatesVisible() {
        return hoverCoordinatesVisible;
    }

    public boolean isDebugTextVisible() {
        return debugTextVisible;
    }

    public void toggleGridVisible() {
        gridVisible = !gridVisible;
    }

    public void toggleOverlaysVisible() {
        overlaysVisible = !overlaysVisible;
    }

    public void toggleShadowsVisible() {
        shadowsVisible = !shadowsVisible;
    }

    public void toggleHoverCoordinatesVisible() {
        hoverCoordinatesVisible = !hoverCoordinatesVisible;
    }

    public void toggleDebugTextVisible() {
        debugTextVisible = !debugTextVisible;
    }
}
