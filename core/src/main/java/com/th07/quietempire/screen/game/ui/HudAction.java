package com.th07.quietempire.screen.game.ui;

import com.th07.quietempire.world.station.StationType;

public record HudAction(HudActionType type, StationType stationType) {
    public static HudAction none() {
        return new HudAction(HudActionType.NONE, null);
    }

    public static HudAction toggleBuildMode() {
        return new HudAction(HudActionType.TOGGLE_BUILD_MODE, null);
    }

    public static HudAction selectStation(StationType stationType) {
        return new HudAction(HudActionType.SELECT_STATION_TYPE, stationType);
    }

    public static HudAction toggleDebugText() {
        return new HudAction(HudActionType.TOGGLE_DEBUG_TEXT, null);
    }
}
