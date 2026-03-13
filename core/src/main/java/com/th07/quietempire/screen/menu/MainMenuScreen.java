package com.th07.quietempire.screen.menu;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.th07.quietempire.bootstrap.QuietEmpireGame;
import com.th07.quietempire.config.GameConfig;
import com.th07.quietempire.screen.BaseScreen;
import com.th07.quietempire.ui.UiText;
import com.th07.quietempire.util.ResizeUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainMenuScreen extends BaseScreen {
    private static final int START_GAME_INDEX = 0;
    private static final int EXIT_INDEX = 1;
    private static final int OPTION_COUNT = 2;

    private static final float BUTTON_WIDTH = 300f;
    private static final float BUTTON_HEIGHT = 56f;
    private static final float BUTTON_GAP = 18f;

    private final FitViewport viewport;
    private final MainMenuInputHandler inputHandler;
    private final GlyphLayout textLayout;
    private final Rectangle startButtonBounds;
    private final Rectangle exitButtonBounds;
    private final Vector2 pointerWorld;
    private final List<String> debugLines;

    private int selectedIndex;

    public MainMenuScreen(QuietEmpireGame game) {
        super(game);
        viewport = new FitViewport(
                GameConfig.UI_VIEWPORT_WIDTH,
                GameConfig.UI_VIEWPORT_HEIGHT,
                new OrthographicCamera()
        );
        inputHandler = new MainMenuInputHandler(this);
        textLayout = new GlyphLayout();
        startButtonBounds = new Rectangle();
        exitButtonBounds = new Rectangle();
        pointerWorld = new Vector2();
        debugLines = new ArrayList<>(3);
        selectedIndex = START_GAME_INDEX;
        rebuildLayout();
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(inputHandler);
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0.03f, 0.035f, 0.04f, 1f);
        viewport.apply();
        drawMenu();
        drawDebug();
    }

    @Override
    public void resize(int width, int height) {
        if (!ResizeUtils.isValidSize(width, height)) {
            return;
        }
        viewport.update(width, height, true);
        rebuildLayout();
    }

    @Override
    public void hide() {
        if (Gdx.input.getInputProcessor() == inputHandler) {
            Gdx.input.setInputProcessor(null);
        }
    }

    public void moveSelection(int offset) {
        selectedIndex = Math.floorMod(selectedIndex + offset, OPTION_COUNT);
    }

    public void activateSelection() {
        if (selectedIndex == START_GAME_INDEX) {
            game.startNewGame();
        } else {
            exitGame();
        }
    }

    public void exitGame() {
        Gdx.app.exit();
    }

    public boolean onPointerMoved(int screenX, int screenY) {
        return updateSelectionFromPointer(screenX, screenY);
    }

    public boolean onPointerClicked(int screenX, int screenY) {
        if (!updateSelectionFromPointer(screenX, screenY)) {
            return false;
        }
        activateSelection();
        return true;
    }

    private void drawMenu() {
        ShapeRenderer shapeRenderer = context.getShapeRenderer();
        SpriteBatch batch = context.getBatch();
        BitmapFont font = context.getFont();

        shapeRenderer.setProjectionMatrix(viewport.getCamera().combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(0.06f, 0.07f, 0.08f, 1f);
        shapeRenderer.rect(0f, 0f, viewport.getWorldWidth(), viewport.getWorldHeight());
        drawButton(shapeRenderer, startButtonBounds, selectedIndex == START_GAME_INDEX);
        drawButton(shapeRenderer, exitButtonBounds, selectedIndex == EXIT_INDEX);
        shapeRenderer.end();

        float previousR = font.getColor().r;
        float previousG = font.getColor().g;
        float previousB = font.getColor().b;
        float previousA = font.getColor().a;

        batch.setProjectionMatrix(viewport.getCamera().combined);
        batch.begin();
        font.setColor(0.86f, 0.9f, 0.84f, 1f);
        String title = "Quiet Empire";
        font.draw(batch, title, UiText.centerX(textLayout, font, title, viewport.getWorldWidth()), viewport.getWorldHeight() * 0.74f);

        drawButtonLabel(batch, font, "Start Game", startButtonBounds);
        drawButtonLabel(batch, font, "Exit", exitButtonBounds);

        font.setColor(0.56f, 0.62f, 0.58f, 1f);
        String hint = "Use Mouse or Up/Down + Enter";
        font.draw(batch, hint, UiText.centerX(textLayout, font, hint, viewport.getWorldWidth()), viewport.getWorldHeight() * 0.28f);
        batch.end();

        font.setColor(previousR, previousG, previousB, previousA);
    }

    private void drawDebug() {
        debugLines.clear();
        debugLines.add("Screen: MainMenuScreen");
        debugLines.add(String.format(Locale.US, "Viewport: %.0f x %.0f", viewport.getWorldWidth(), viewport.getWorldHeight()));
        if (GameConfig.DEBUG_SHOW_FPS) {
            debugLines.add("FPS: " + Gdx.graphics.getFramesPerSecond());
        }
        context.getDebugOverlay().render(viewport, debugLines);
    }

    private void drawButton(ShapeRenderer shapeRenderer, Rectangle bounds, boolean selected) {
        if (selected) {
            shapeRenderer.setColor(0.24f, 0.3f, 0.26f, 1f);
        } else {
            shapeRenderer.setColor(0.14f, 0.17f, 0.16f, 1f);
        }
        shapeRenderer.rect(bounds.x, bounds.y, bounds.width, bounds.height);
    }

    private void drawButtonLabel(SpriteBatch batch, BitmapFont font, String label, Rectangle bounds) {
        font.setColor(0.83f, 0.86f, 0.84f, 1f);
        float x = UiText.centerX(textLayout, font, label, bounds.width) + bounds.x;
        float y = bounds.y + (bounds.height * 0.63f);
        font.draw(batch, label, x, y);
    }

    private boolean updateSelectionFromPointer(int screenX, int screenY) {
        pointerWorld.set(screenX, screenY);
        viewport.unproject(pointerWorld);
        if (startButtonBounds.contains(pointerWorld)) {
            selectedIndex = START_GAME_INDEX;
            return true;
        }
        if (exitButtonBounds.contains(pointerWorld)) {
            selectedIndex = EXIT_INDEX;
            return true;
        }
        return false;
    }

    private void rebuildLayout() {
        float centerX = viewport.getWorldWidth() * 0.5f;
        float firstButtonY = viewport.getWorldHeight() * 0.5f - BUTTON_HEIGHT * 0.5f;
        startButtonBounds.set(centerX - BUTTON_WIDTH * 0.5f, firstButtonY, BUTTON_WIDTH, BUTTON_HEIGHT);
        exitButtonBounds.set(centerX - BUTTON_WIDTH * 0.5f, firstButtonY - BUTTON_HEIGHT - BUTTON_GAP, BUTTON_WIDTH, BUTTON_HEIGHT);
    }
}
