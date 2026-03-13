package com.th07.quietempire.screen.game.ui;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.station.BuildModeState;
import com.th07.quietempire.world.station.PlacedStation;
import com.th07.quietempire.world.station.StationPlacementCheck;
import com.th07.quietempire.world.station.StationType;

import java.util.ArrayList;
import java.util.List;

public class GameHudRenderer {
    private static final float MARGIN = 12f;

    private final Rectangle bottomBar;
    private final Rectangle topBar;
    private final Rectangle infoPanel;
    private final Rectangle buildModeButton;
    private final Rectangle debugButton;
    private final List<StationButton> stationButtons;
    private final Vector2 pointerUi;

    public GameHudRenderer() {
        bottomBar = new Rectangle();
        topBar = new Rectangle();
        infoPanel = new Rectangle();
        buildModeButton = new Rectangle();
        debugButton = new Rectangle();
        stationButtons = new ArrayList<>();
        pointerUi = new Vector2();

        for (StationType stationType : StationType.values()) {
            stationButtons.add(new StationButton(stationType));
        }
    }

    public void resize(Viewport viewport) {
        float vw = viewport.getWorldWidth();
        float vh = viewport.getWorldHeight();

        topBar.set(MARGIN, vh - 44f, vw - MARGIN * 2f, 32f);
        bottomBar.set(MARGIN, MARGIN, vw * 0.62f, 106f);
        infoPanel.set(vw - 280f - MARGIN, MARGIN, 280f, 126f);

        buildModeButton.set(bottomBar.x + 12f, bottomBar.y + 56f, 122f, 36f);
        debugButton.set(bottomBar.x + 12f, bottomBar.y + 14f, 122f, 30f);

        float buttonX = buildModeButton.x + buildModeButton.width + 14f;
        for (StationButton button : stationButtons) {
            button.bounds.set(buttonX, bottomBar.y + 14f, 118f, 78f);
            buttonX += button.bounds.width + 10f;
        }
    }

    public HudAction resolveClick(int screenX, int screenY, Viewport viewport) {
        toUiCoordinates(screenX, screenY, viewport);

        if (buildModeButton.contains(pointerUi)) {
            return HudAction.toggleBuildMode();
        }
        if (debugButton.contains(pointerUi)) {
            return HudAction.toggleDebugText();
        }
        for (StationButton button : stationButtons) {
            if (button.bounds.contains(pointerUi)) {
                return HudAction.selectStation(button.stationType);
            }
        }
        return HudAction.none();
    }

    public boolean isPointerOverUi(int screenX, int screenY, Viewport viewport) {
        toUiCoordinates(screenX, screenY, viewport);
        return topBar.contains(pointerUi)
                || bottomBar.contains(pointerUi)
                || infoPanel.contains(pointerUi);
    }

    public void render(
            Viewport viewport,
            ShapeRenderer shapeRenderer,
            SpriteBatch batch,
            BitmapFont font,
            GlyphLayout layout,
            BuildModeState buildModeState,
            StationPlacementCheck placementCheck,
            PlacedStation selectedStation,
            int placedStationCount,
            boolean debugTextVisible
    ) {
        viewport.apply(false);
        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(WorldVisualConfig.UI_PANEL_BG);
        shapeRenderer.rect(topBar.x, topBar.y, topBar.width, topBar.height);
        shapeRenderer.rect(bottomBar.x, bottomBar.y, bottomBar.width, bottomBar.height);
        shapeRenderer.rect(infoPanel.x, infoPanel.y, infoPanel.width, infoPanel.height);

        drawButtonFill(shapeRenderer, buildModeButton, buildModeState.isActive());
        drawButtonFill(shapeRenderer, debugButton, debugTextVisible);

        for (StationButton button : stationButtons) {
            boolean selected = buildModeState.isActive() && buildModeState.getSelectedType() == button.stationType;
            drawButtonFill(shapeRenderer, button.bounds, selected);
            shapeRenderer.setColor(WorldVisualConfig.UI_PANEL_SOFT);
            shapeRenderer.rect(button.bounds.x + 8f, button.bounds.y + 33f, button.bounds.width - 16f, 38f);
        }
        shapeRenderer.end();

        shapeRenderer.begin(ShapeRenderer.ShapeType.Line);
        shapeRenderer.setColor(WorldVisualConfig.UI_PANEL_BORDER);
        shapeRenderer.rect(topBar.x, topBar.y, topBar.width, topBar.height);
        shapeRenderer.rect(bottomBar.x, bottomBar.y, bottomBar.width, bottomBar.height);
        shapeRenderer.rect(infoPanel.x, infoPanel.y, infoPanel.width, infoPanel.height);
        shapeRenderer.rect(buildModeButton.x, buildModeButton.y, buildModeButton.width, buildModeButton.height);
        shapeRenderer.rect(debugButton.x, debugButton.y, debugButton.width, debugButton.height);
        for (StationButton button : stationButtons) {
            shapeRenderer.rect(button.bounds.x, button.bounds.y, button.bounds.width, button.bounds.height);
        }
        shapeRenderer.end();

        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();

        font.setColor(WorldVisualConfig.UI_TEXT_PRIMARY);
        font.draw(batch, "Quiet Empire | Starter Lot", topBar.x + 12f, topBar.y + 21f);
        font.setColor(WorldVisualConfig.UI_TEXT_MUTED);
        font.draw(batch, "Mode: " + (buildModeState.isActive() ? "Build" : "Inspect"), topBar.x + 256f, topBar.y + 21f);
        font.draw(batch, "Placed Stations: " + placedStationCount, topBar.x + 412f, topBar.y + 21f);

        font.setColor(WorldVisualConfig.UI_TEXT_PRIMARY);
        font.draw(batch, buildModeState.isActive() ? "Build Mode On" : "Build Mode Off", buildModeButton.x + 10f, buildModeButton.y + 23f);
        font.draw(batch, debugTextVisible ? "Debug Text On" : "Debug Text Off", debugButton.x + 10f, debugButton.y + 20f);

        for (StationButton button : stationButtons) {
            drawStationButtonText(batch, font, layout, button, buildModeState.getSelectedType() == button.stationType);
        }

        drawInfoPanelText(batch, font, layout, selectedStation, placementCheck, infoPanel);

        batch.end();
    }

    private void drawInfoPanelText(
            SpriteBatch batch,
            BitmapFont font,
            GlyphLayout layout,
            PlacedStation selectedStation,
            StationPlacementCheck placementCheck,
            Rectangle panel
    ) {
        font.setColor(WorldVisualConfig.UI_TEXT_PRIMARY);
        font.draw(batch, "Selection", panel.x + 10f, panel.y + panel.height - 10f);

        font.setColor(WorldVisualConfig.UI_TEXT_MUTED);
        if (selectedStation == null) {
            font.draw(batch, "No station selected", panel.x + 10f, panel.y + panel.height - 30f);
        } else {
            font.draw(batch, selectedStation.getType().getDisplayName(), panel.x + 10f, panel.y + panel.height - 30f);
            font.draw(batch, "ID: " + selectedStation.getId(), panel.x + 10f, panel.y + panel.height - 48f);
            font.draw(
                    batch,
                    "Footprint: " + selectedStation.getFootprintWidthTiles() + "x" + selectedStation.getFootprintHeightTiles(),
                    panel.x + 10f,
                    panel.y + panel.height - 66f
            );
            font.draw(batch, "Tile: " + selectedStation.getTileX() + ", " + selectedStation.getTileY(), panel.x + 10f, panel.y + panel.height - 84f);
        }

        font.setColor(WorldVisualConfig.UI_TEXT_ACCENT);
        String placementLabel;
        if (placementCheck == null) {
            placementLabel = "Placement: idle";
        } else if (placementCheck.isValid()) {
            placementLabel = "Placement: valid";
        } else {
            placementLabel = "Placement: blocked";
        }
        font.draw(batch, placementLabel, panel.x + 10f, panel.y + 20f);
    }

    private void drawStationButtonText(
            SpriteBatch batch,
            BitmapFont font,
            GlyphLayout layout,
            StationButton button,
            boolean selected
    ) {
        font.setColor(selected ? WorldVisualConfig.UI_TEXT_ACCENT : WorldVisualConfig.UI_TEXT_PRIMARY);
        font.draw(batch, button.stationType.getDisplayName(), button.bounds.x + 8f, button.bounds.y + 24f);

        font.setColor(WorldVisualConfig.UI_BUTTON_HOTKEY);
        String keyLabel = "[" + button.stationType.getHotkeyLabel() + "]";
        font.draw(batch, keyLabel, button.bounds.x + button.bounds.width - layoutWidth(layout, font, keyLabel) - 8f, button.bounds.y + 24f);

        font.setColor(WorldVisualConfig.UI_TEXT_MUTED);
        font.draw(batch, button.stationType.getFootprintWidthTiles() + "x" + button.stationType.getFootprintHeightTiles(), button.bounds.x + 8f, button.bounds.y + 46f);
        font.draw(batch, button.stationType.getSummary(), button.bounds.x + 8f, button.bounds.y + 64f);
    }

    private void drawButtonFill(ShapeRenderer shapeRenderer, Rectangle bounds, boolean active) {
        shapeRenderer.setColor(active ? WorldVisualConfig.UI_BUTTON_ACTIVE : WorldVisualConfig.UI_BUTTON_BG);
        shapeRenderer.rect(bounds.x, bounds.y, bounds.width, bounds.height);
    }

    private void toUiCoordinates(int screenX, int screenY, Viewport viewport) {
        pointerUi.set(screenX, screenY);
        viewport.unproject(pointerUi);
    }

    private float layoutWidth(GlyphLayout layout, BitmapFont font, String text) {
        layout.setText(font, text);
        return layout.width;
    }

    private static final class StationButton {
        private final StationType stationType;
        private final Rectangle bounds;

        private StationButton(StationType stationType) {
            this.stationType = stationType;
            this.bounds = new Rectangle();
        }
    }
}
