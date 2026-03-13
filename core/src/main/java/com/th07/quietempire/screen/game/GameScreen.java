package com.th07.quietempire.screen.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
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
import com.th07.quietempire.ui.UiText;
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

    private final WorldCameraController cameraController;

    private final GameInputHandler inputHandler;
    private final GlyphLayout textLayout;
    private final List<String> debugLines;
    private final Vector3 pointerWorld;
    private final GridPoint2 pointerTile;

    public GameScreen(QuietEmpireGame game) {
        super(game);

        LotLayout layout = LotFactory.createStarterLot();
        worldLot = layout.getLot();
        worldProps = new ArrayList<>(layout.getProps());
        worldEntities = new ArrayList<>(layout.getEntities());
        overlayState = new WorldOverlayState(layout.getWorkZoneBounds(), layout.getRoutePath());
        renderFlags = new WorldRenderFlags();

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
        debugLines = new ArrayList<>(7);
        pointerWorld = new Vector3();
        pointerTile = new GridPoint2();
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(inputHandler);
        updateHoveredTileFromScreenCoordinates(Gdx.input.getX(), Gdx.input.getY());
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
        updateHoveredTileFromScreenCoordinates(Gdx.input.getX(), Gdx.input.getY());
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
                worldEntities,
                overlayState,
                renderFlags
        );
    }

    private void drawUi() {
        Viewport viewport = uiViewport;
        viewport.apply(false);

        SpriteBatch batch = context.getBatch();
        BitmapFont font = context.getFont();

        float previousR = font.getColor().r;
        float previousG = font.getColor().g;
        float previousB = font.getColor().b;
        float previousA = font.getColor().a;

        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();

        String title = "Quiet Empire - World Visual Foundation";
        font.setColor(0.86f, 0.9f, 0.84f, 1f);
        font.draw(batch, title, UiText.centerX(textLayout, font, title, viewport.getWorldWidth()), viewport.getWorldHeight() - 18f);

        font.setColor(0.58f, 0.66f, 0.62f, 1f);
        font.draw(batch, "WASD/Arrows: Move  Mouse Wheel/PageUp/PageDown: Zoom", 12f, 44f);
        font.draw(batch, "LMB: Select Tile  RMB: Clear Selection  G: Grid  O: Overlays  H: Shadows  C: Hover Coords  ESC: Menu", 12f, 24f);

        batch.end();
        font.setColor(previousR, previousG, previousB, previousA);
    }

    private void drawDebug() {
        debugLines.clear();
        debugLines.add("Screen: GameScreen");
        debugLines.add(String.format(
                Locale.US,
                "World View: %.1f x %.1f   Camera: %.1f, %.1f   Zoom: %.2f",
                worldViewport.getWorldWidth(),
                worldViewport.getWorldHeight(),
                worldCamera.position.x,
                worldCamera.position.y,
                cameraController.getZoom()
        ));
        debugLines.add(String.format(
                Locale.US,
                "Lot: %d x %d tiles @ %dpx / %.1fwu",
                worldLot.getWidthInTiles(),
                worldLot.getHeightInTiles(),
                WorldVisualConfig.TILE_PIXEL_SIZE,
                worldLot.getTileSize()
        ));
        if (renderFlags.isHoverCoordinatesVisible() && overlayState.hasHoveredTile()) {
            debugLines.add(String.format(
                    Locale.US,
                    "Hover Tile: (%d, %d)",
                    overlayState.getHoveredTile().x,
                    overlayState.getHoveredTile().y
            ));
        }
        debugLines.add(String.format(
                Locale.US,
                "Layers: base>variation>objects/entities>foreground>overlay>debug"
        ));
        debugLines.add(String.format(
                Locale.US,
                "Flags: Grid[%s] Overlay[%s] Shadows[%s] Hover[%s]",
                renderFlags.isGridVisible() ? "on" : "off",
                renderFlags.isOverlaysVisible() ? "on" : "off",
                renderFlags.isShadowsVisible() ? "on" : "off",
                renderFlags.isHoverCoordinatesVisible() ? "on" : "off"
        ));
        if (GameConfig.DEBUG_SHOW_FPS) {
            debugLines.add("FPS: " + Gdx.graphics.getFramesPerSecond());
        }
        context.getDebugOverlay().render(uiViewport, debugLines);
    }

    public void returnToMainMenu() {
        game.showMainMenu();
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

    public void adjustZoom(float zoomDelta) {
        cameraController.zoomBy(zoomDelta);
    }

    public void handlePointerMoved(int screenX, int screenY) {
        updateHoveredTileFromScreenCoordinates(screenX, screenY);
    }

    public void handlePointerSelection(int screenX, int screenY) {
        if (mapScreenToTile(screenX, screenY)) {
            overlayState.setSelectedTile(worldLot, pointerTile.x, pointerTile.y);
        }
    }

    public void clearSelection() {
        overlayState.clearSelectedTile();
    }

    private void updateHoveredTileFromScreenCoordinates(int screenX, int screenY) {
        if (mapScreenToTile(screenX, screenY)) {
            overlayState.setHoveredTile(pointerTile.x, pointerTile.y);
        } else {
            overlayState.clearHoveredTile();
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
