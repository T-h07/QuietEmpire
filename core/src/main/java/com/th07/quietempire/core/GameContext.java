package com.th07.quietempire.core;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.th07.quietempire.debug.DebugOverlay;

public class GameContext {
    private final SpriteBatch batch;
    private final ShapeRenderer shapeRenderer;
    private final BitmapFont font;
    private final DebugOverlay debugOverlay;

    public GameContext() {
        batch = new SpriteBatch();
        shapeRenderer = new ShapeRenderer();
        font = new BitmapFont();
        font.getData().setScale(1.1f);
        debugOverlay = new DebugOverlay(batch, font);
    }

    public SpriteBatch getBatch() {
        return batch;
    }

    public ShapeRenderer getShapeRenderer() {
        return shapeRenderer;
    }

    public BitmapFont getFont() {
        return font;
    }

    public DebugOverlay getDebugOverlay() {
        return debugOverlay;
    }

    public void dispose() {
        font.dispose();
        shapeRenderer.dispose();
        batch.dispose();
    }
}
