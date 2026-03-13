package com.th07.quietempire.world.station;

public enum StationType {
    PLOT_BED("Plot Bed", "Starter plot footprint", 2, 2, "1"),
    WORK_TABLE("Work Table", "Generic processing table", 2, 1, "2"),
    STORAGE_UNIT("Storage Unit", "Simple storage station", 2, 2, "3");

    private final String displayName;
    private final String summary;
    private final int footprintWidthTiles;
    private final int footprintHeightTiles;
    private final String hotkeyLabel;

    StationType(String displayName, String summary, int footprintWidthTiles, int footprintHeightTiles, String hotkeyLabel) {
        this.displayName = displayName;
        this.summary = summary;
        this.footprintWidthTiles = footprintWidthTiles;
        this.footprintHeightTiles = footprintHeightTiles;
        this.hotkeyLabel = hotkeyLabel;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getSummary() {
        return summary;
    }

    public int getFootprintWidthTiles() {
        return footprintWidthTiles;
    }

    public int getFootprintHeightTiles() {
        return footprintHeightTiles;
    }

    public String getHotkeyLabel() {
        return hotkeyLabel;
    }
}
