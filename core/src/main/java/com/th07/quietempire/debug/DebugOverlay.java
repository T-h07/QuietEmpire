package com.th07.quietempire.debug;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.utils.viewport.Viewport;

import java.util.List;

public class DebugOverlay {
    private static final float LEFT_PADDING = 12f;
    private static final float TOP_PADDING = 14f;
    private static final float LINE_HEIGHT = 18f;

    private final SpriteBatch batch;
    private final BitmapFont font;

    public DebugOverlay(SpriteBatch batch, BitmapFont font) {
        this.batch = batch;
        this.font = font;
    }

    public void render(Viewport viewport, List<String> lines) {
        if (lines.isEmpty()) {
            return;
        }

        float previousR = font.getColor().r;
        float previousG = font.getColor().g;
        float previousB = font.getColor().b;
        float previousA = font.getColor().a;

        viewport.apply(false);
        batch.setProjectionMatrix(viewport.getCamera().combined);
        font.setColor(0.8f, 0.88f, 0.82f, 1f);
        batch.begin();
        float y = viewport.getWorldHeight() - TOP_PADDING;
        for (String line : lines) {
            font.draw(batch, line, LEFT_PADDING, y);
            y -= LINE_HEIGHT;
        }
        batch.end();

        font.setColor(previousR, previousG, previousB, previousA);
    }
}
