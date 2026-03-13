package com.th07.quietempire.screen.game;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import com.th07.quietempire.bootstrap.QuietEmpireGame;
import com.th07.quietempire.config.GameConfig;
import com.th07.quietempire.screen.BaseScreen;
import com.th07.quietempire.ui.UiText;
import com.th07.quietempire.util.ResizeUtils;
import com.th07.quietempire.world.WorldCameraController;
import com.th07.quietempire.world.map.WorldMap;
import com.th07.quietempire.world.map.WorldMapRenderer;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class GameScreen extends BaseScreen {
    private final OrthographicCamera worldCamera;
    private final FitViewport worldViewport;
    private final ScreenViewport uiViewport;

    private final WorldMap worldMap;
    private final WorldMapRenderer worldMapRenderer;
    private final WorldCameraController cameraController;

    private final GameInputHandler inputHandler;
    private final GlyphLayout textLayout;
    private final Vector2 cameraMarkerPosition;
    private final List<String> debugLines;

    private boolean gridVisible;

    public GameScreen(QuietEmpireGame game) {
        super(game);

        worldMap = new WorldMap(
                GameConfig.WORLD_MAP_WIDTH_TILES,
                GameConfig.WORLD_MAP_HEIGHT_TILES,
                GameConfig.WORLD_TILE_SIZE
        );

        worldCamera = new OrthographicCamera();
        worldViewport = new FitViewport(
                GameConfig.WORLD_VIEWPORT_WIDTH,
                GameConfig.WORLD_VIEWPORT_HEIGHT,
                worldCamera
        );
        uiViewport = new ScreenViewport(new OrthographicCamera());

        worldMapRenderer = new WorldMapRenderer(context.getShapeRenderer(), worldMap);
        cameraController = new WorldCameraController(
                worldCamera,
                worldMap.getWorldWidth(),
                worldMap.getWorldHeight(),
                GameConfig.CAMERA_MOVE_SPEED_UNITS
        );
        cameraController.setViewportSize(worldViewport.getWorldWidth(), worldViewport.getWorldHeight());
        cameraController.centerOnMap();

        inputHandler = new GameInputHandler(this);
        textLayout = new GlyphLayout();
        cameraMarkerPosition = new Vector2(worldCamera.position.x, worldCamera.position.y);
        debugLines = new ArrayList<>(4);

        gridVisible = GameConfig.DEBUG_GRID_ENABLED;
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(inputHandler);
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
        cameraMarkerPosition.set(worldCamera.position.x, worldCamera.position.y);
    }

    private void drawWorld() {
        ScreenUtils.clear(0.04f, 0.05f, 0.06f, 1f);
        worldViewport.apply();
        worldMapRenderer.render(worldCamera.combined, gridVisible, cameraMarkerPosition);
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

        String title = "Gameplay Shell - Quiet Empire";
        font.setColor(0.86f, 0.9f, 0.84f, 1f);
        font.draw(batch, title, UiText.centerX(textLayout, font, title, viewport.getWorldWidth()), viewport.getWorldHeight() - 18f);

        font.setColor(0.58f, 0.66f, 0.62f, 1f);
        font.draw(batch, "WASD / Arrows: Move Camera   G: Toggle Grid   ESC: Main Menu", 12f, 28f);

        batch.end();
        font.setColor(previousR, previousG, previousB, previousA);
    }

    private void drawDebug() {
        debugLines.clear();
        debugLines.add("Screen: GameScreen");
        debugLines.add(String.format(
                Locale.US,
                "World View: %.1f x %.1f   Camera: %.1f, %.1f",
                worldViewport.getWorldWidth(),
                worldViewport.getWorldHeight(),
                worldCamera.position.x,
                worldCamera.position.y
        ));
        debugLines.add(String.format(
                Locale.US,
                "Map: %d x %d tiles (tile %.1f)   Grid: %s",
                worldMap.getWidthInTiles(),
                worldMap.getHeightInTiles(),
                worldMap.getTileSize(),
                gridVisible ? "on" : "off"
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
        gridVisible = !gridVisible;
    }
}
