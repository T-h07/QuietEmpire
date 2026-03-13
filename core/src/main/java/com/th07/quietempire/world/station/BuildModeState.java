package com.th07.quietempire.world.station;

public class BuildModeState {
    private boolean active;
    private StationType selectedType;

    public BuildModeState() {
        this.active = false;
        this.selectedType = StationType.PLOT_BED;
    }

    public boolean isActive() {
        return active;
    }

    public StationType getSelectedType() {
        return selectedType;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void toggleActive() {
        this.active = !active;
    }

    public void setSelectedType(StationType selectedType) {
        this.selectedType = selectedType;
        this.active = true;
    }
}
