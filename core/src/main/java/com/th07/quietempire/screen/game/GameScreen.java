package com.th07.quietempire.screen.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.math.GridPoint2;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.th07.quietempire.bootstrap.QuietEmpireGame;
import com.th07.quietempire.config.GameConfig;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.screen.BaseScreen;
import com.th07.quietempire.screen.game.ui.GameHudRenderer;
import com.th07.quietempire.screen.game.ui.HudAction;
import com.th07.quietempire.screen.game.ui.HudActionType;
import com.th07.quietempire.util.ResizeUtils;
import com.th07.quietempire.world.WorldCameraController;
import com.th07.quietempire.world.entity.WorldEntity;
import com.th07.quietempire.world.map.LotFactory;
import com.th07.quietempire.world.map.LotLayout;
import com.th07.quietempire.world.map.WorldLot;
import com.th07.quietempire.world.overlay.WorldOverlayState;
import com.th07.quietempire.world.prop.WorldProp;
import com.th07.quietempire.world.render.WorldRenderFlags;
import com.th07.quietempire.world.render.WorldSceneRenderer;
import com.th07.quietempire.world.station.BuildModeState;
import com.th07.quietempire.world.station.PlacedStation;
import com.th07.quietempire.world.station.StationManager;
import com.th07.quietempire.world.station.StationPlacementCheck;
import com.th07.quietempire.world.station.StationType;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GameScreen extends BaseScreen {
    private final OrthographicCamera worldCamera;
    private final FitViewport worldViewport;
    private final ScreenViewport uiViewport;

    private final WorldLot worldLot;
    private final List<WorldProp> worldProps;
    private final List<WorldEntity> worldEntities;
    private final WorldOverlayState overlayState;
    private final WorldRenderFlags renderFlags;
    private final WorldSceneRenderer worldSceneRenderer;

    private final StationManager stationManager;
    private final BuildModeState buildModeState;
    private final GameHudRenderer hudRenderer;

    private final WorldCameraController cameraController;
    private final GameInputHandler inputHandler;

    private final GlyphLayout textLayout;
    private final List<String> debugLines;
    private final Vector3 pointerWorld;
    private final GridPoint2 pointerTile;

    private StationPlacementCheck placementCheck;

    public GameScreen(QuietEmpireGame game) {
        super(game);

        LotLayout layout = LotFactory.createStarterLot();
        worldLot = layout.getLot();
        worldProps = new ArrayList<>(layout.getProps());
        worldEntities = new ArrayList<>(layout.getEntities());

        overlayState = new WorldOverlayState(
                layout.getBuildableArea(),
                layout.getStorageArea(),
                layout.getWorkstationArea(),
                layout.getRoutePath()
        );
        renderFlags = new WorldRenderFlags();

        stationManager = new StationManager(worldLot, layout.getBuildableArea(), worldProps);
        buildModeState = new BuildModeState();
        hudRenderer = new GameHudRenderer();

        worldCamera = new OrthographicCamera();
        worldViewport = new FitViewport(
                WorldVisualConfig.VIEWPORT_WIDTH_UNITS,
                WorldVisualConfig.VIEWPORT_HEIGHT_UNITS,
                worldCamera
        );
        uiViewport = new ScreenViewport(new OrthographicCamera());

        worldSceneRenderer = new WorldSceneRenderer(context.getShapeRenderer());
        cameraController = new WorldCameraController(
                worldCamera,
                worldLot.getWorldMinX(),
                worldLot.getWorldMinY(),
                worldLot.getWorldWidth(),
                worldLot.getWorldHeight(),
                WorldVisualConfig.CAMERA_MOVE_SPEED_UNITS,
                WorldVisualConfig.CAMERA_ZOOM_MIN,
                WorldVisualConfig.CAMERA_ZOOM_MAX
        );
        cameraController.setViewportSize(worldViewport.getWorldWidth(), worldViewport.getWorldHeight());
        cameraController.centerOnMap();

        inputHandler = new GameInputHandler(this);
        textLayout = new GlyphLayout();
        debugLines = new ArrayList<>(9);
        pointerWorld = new Vector3();
        pointerTile = new GridPoint2();
        placementCheck = null;
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(inputHandler);
        hudRenderer.resize(uiViewport);
        refreshPointerState(Gdx.input.getX(), Gdx.input.getY());
    }

    @Override
    public void render(float delta) {
        update(delta);
        drawWorld();
        drawUi();
        drawDebug();
    }

    @Override
    public void resize(int width, int height) {
        if (!ResizeUtils.isValidSize(width, height)) {
            return;
        }
        worldViewport.update(width, height, false);
        uiViewport.update(width, height, true);
        hudRenderer.resize(uiViewport);
        cameraController.setViewportSize(worldViewport.getWorldWidth(), worldViewport.getWorldHeight());
    }

    @Override
    public void hide() {
        if (Gdx.input.getInputProcessor() == inputHandler) {
            Gdx.input.setInputProcessor(null);
        }
    }

    private void update(float delta) {
        cameraController.update(delta);
        for (WorldEntity entity : worldEntities) {
            entity.update(delta);
        }
        refreshPointerState(Gdx.input.getX(), Gdx.input.getY());
        syncSelectedOverlay();
    }

    private void drawWorld() {
        ScreenUtils.clear(
                WorldVisualConfig.CLEAR_COLOR.r,
                WorldVisualConfig.CLEAR_COLOR.g,
                WorldVisualConfig.CLEAR_COLOR.b,
                WorldVisualConfig.CLEAR_COLOR.a
        );

        worldViewport.apply();
        worldSceneRenderer.render(
                worldCamera.combined,
                worldLot,
                worldProps,
                stationManager.getPlacedStations(),
                worldEntities,
                overlayState,
                stationManager.getSelectedStation(),
                stationManager.getHoveredStation(),
                renderFlags
        );
    }

    private void drawUi() {
        Viewport viewport = uiViewport;
        viewport.apply(false);

        hudRenderer.render(
                viewport,
                context.getShapeRenderer(),
                context.getBatch(),
                context.getFont(),
                textLayout,
                buildModeState,
                placementCheck,
                stationManager.getSelectedStation(),
                stationManager.getPlacedStations().size(),
                renderFlags.isDebugTextVisible()
        );
    }

    private void drawDebug() {
        if (!renderFlags.isDebugTextVisible()) {
            return;
        }

        debugLines.clear();
        debugLines.add("Screen: GameScreen");
        debugLines.add(String.format(
                Locale.US,
                "Cam: %.1f, %.1f  Zoom: %.2f  View: %.1f x %.1f",
                worldCamera.position.x,
                worldCamera.position.y,
                cameraController.getZoom(),
                worldViewport.getWorldWidth(),
                worldViewport.getWorldHeight()
        ));
        debugLines.add(String.format(
                Locale.US,
                "Mode: %s  BuildType: %s  Stations: %d",
                buildModeState.isActive() ? "BUILD" : "INSPECT",
                buildModeState.getSelectedType().name(),
                stationManager.getPlacedStations().size()
        ));

        if (renderFlags.isHoverCoordinatesVisible() && overlayState.hasHoveredTile()) {
            debugLines.add(String.format(
                    Locale.US,
                    "Hover Tile: (%d, %d)",
                    overlayState.getHoveredTile().x,
                    overlayState.getHoveredTile().y
            ));
        }
        if (placementCheck != null) {
            debugLines.add("Placement: " + (placementCheck.isValid() ? "valid" : "blocked"));
        }

        debugLines.add(String.format(
                Locale.US,
                "Flags: Grid[%s] Overlay[%s] Shadows[%s] Debug[%s]",
                renderFlags.isGridVisible() ? "on" : "off",
                renderFlags.isOverlaysVisible() ? "on" : "off",
                renderFlags.isShadowsVisible() ? "on" : "off",
                renderFlags.isDebugTextVisible() ? "on" : "off"
        ));

        if (GameConfig.DEBUG_SHOW_FPS) {
            debugLines.add("FPS: " + Gdx.graphics.getFramesPerSecond());
        }

        context.getDebugOverlay().render(uiViewport, debugLines);
    }

    public boolean handlePrimaryClick(int screenX, int screenY) {
        if (hudRenderer.isPointerOverUi(screenX, screenY, uiViewport)) {
            HudAction hudAction = hudRenderer.resolveClick(screenX, screenY, uiViewport);
            if (hudAction.type() != HudActionType.NONE) {
                applyHudAction(hudAction);
                refreshPointerState(screenX, screenY);
            }
            return true;
        }

        if (!mapScreenToTile(screenX, screenY)) {
            return false;
        }

        if (buildModeState.isActive()) {
            placementCheck = stationManager.validatePlacement(buildModeState.getSelectedType(), pointerTile.x, pointerTile.y);
            overlayState.setPlacementCheck(placementCheck);
            if (placementCheck.isValid()) {
                PlacedStation station = stationManager.placeStation(buildModeState.getSelectedType(), pointerTile.x, pointerTile.y);
                if (station != null) {
                    stationManager.selectStation(station);
                }
            }
            syncSelectedOverlay();
            return true;
        }

        PlacedStation hoveredStation = stationManager.findStationAtWorld(pointerWorld.x, pointerWorld.y);
        stationManager.selectStation(hoveredStation);
        syncSelectedOverlay();
        return true;
    }

    public boolean handleSecondaryClick(int screenX, int screenY) {
        if (buildModeState.isActive()) {
            buildModeState.setActive(false);
            placementCheck = null;
            overlayState.clearPlacementCheck();
            return true;
        }
        stationManager.clearSelection();
        overlayState.clearSelectedStationArea();
        return true;
    }

    public void handlePointerMoved(int screenX, int screenY) {
        refreshPointerState(screenX, screenY);
    }

    public void handleEscapeAction() {
        if (buildModeState.isActive()) {
            buildModeState.setActive(false);
            placementCheck = null;
            overlayState.clearPlacementCheck();
            return;
        }
        returnToMainMenu();
    }

    public void returnToMainMenu() {
        game.showMainMenu();
    }

    public void toggleBuildMode() {
        buildModeState.toggleActive();
        if (!buildModeState.isActive()) {
            placementCheck = null;
            overlayState.clearPlacementCheck();
        }
    }

    public void selectBuildType1() {
        buildModeState.setSelectedType(StationType.PLOT_BED);
    }

    public void selectBuildType2() {
        buildModeState.setSelectedType(StationType.WORK_TABLE);
    }

    public void selectBuildType3() {
        buildModeState.setSelectedType(StationType.STORAGE_UNIT);
    }

    public void toggleGrid() {
        renderFlags.toggleGridVisible();
    }

    public void toggleOverlays() {
        renderFlags.toggleOverlaysVisible();
    }

    public void toggleShadows() {
        renderFlags.toggleShadowsVisible();
    }

    public void toggleHoverCoordinates() {
        renderFlags.toggleHoverCoordinatesVisible();
    }

    public void toggleDebugText() {
        renderFlags.toggleDebugTextVisible();
    }

    public void adjustZoom(float zoomDelta) {
        cameraController.zoomBy(zoomDelta);
    }

    private void applyHudAction(HudAction hudAction) {
        if (hudAction.type() == HudActionType.TOGGLE_BUILD_MODE) {
            toggleBuildMode();
            return;
        }
        if (hudAction.type() == HudActionType.TOGGLE_DEBUG_TEXT) {
            toggleDebugText();
            return;
        }
        if (hudAction.type() == HudActionType.SELECT_STATION_TYPE && hudAction.stationType() != null) {
            buildModeState.setSelectedType(hudAction.stationType());
        }
    }

    private void syncSelectedOverlay() {
        PlacedStation selected = stationManager.getSelectedStation();
        if (selected == null) {
            overlayState.clearSelectedStationArea();
        } else {
            overlayState.setSelectedStationArea(selected.getTileArea());
        }
    }

    private void refreshPointerState(int screenX, int screenY) {
        if (hudRenderer.isPointerOverUi(screenX, screenY, uiViewport)) {
            overlayState.clearHoveredTile();
            overlayState.clearHoveredStationArea();
            stationManager.setHoveredStation(null);
            if (buildModeState.isActive()) {
                placementCheck = null;
                overlayState.clearPlacementCheck();
            }
            return;
        }

        if (!mapScreenToTile(screenX, screenY)) {
            overlayState.clearHoveredTile();
            overlayState.clearHoveredStationArea();
            stationManager.setHoveredStation(null);
            placementCheck = null;
            overlayState.clearPlacementCheck();
            return;
        }

        overlayState.setHoveredTile(pointerTile.x, pointerTile.y);
        PlacedStation hoveredStation = stationManager.findStationAtWorld(pointerWorld.x, pointerWorld.y);
        stationManager.setHoveredStation(hoveredStation);
        if (hoveredStation == null) {
            overlayState.clearHoveredStationArea();
        } else {
            overlayState.setHoveredStationArea(hoveredStation.getTileArea());
        }

        if (buildModeState.isActive()) {
            placementCheck = stationManager.validatePlacement(buildModeState.getSelectedType(), pointerTile.x, pointerTile.y);
            overlayState.setPlacementCheck(placementCheck);
        } else {
            placementCheck = null;
            overlayState.clearPlacementCheck();
        }
    }

    private boolean mapScreenToTile(int screenX, int screenY) {
        pointerWorld.set(screenX, screenY, 0f);
        worldViewport.unproject(pointerWorld);

        int tileX = worldLot.worldToTileX(pointerWorld.x);
        int tileY = worldLot.worldToTileY(pointerWorld.y);
        if (!worldLot.containsTile(tileX, tileY)) {
            return false;
        }

        pointerTile.set(tileX, tileY);
        return true;
    }
}
