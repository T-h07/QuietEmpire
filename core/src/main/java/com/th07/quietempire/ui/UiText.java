package com.th07.quietempire.ui;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;

public final class UiText {
    private UiText() {
    }

    public static float centerX(GlyphLayout layout, BitmapFont font, String text, float containerWidth) {
        layout.setText(font, text);
        return (containerWidth - layout.width) * 0.5f;
    }
}
