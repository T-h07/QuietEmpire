package com.th07.quietempire.screen;

import com.badlogic.gdx.ScreenAdapter;
import com.th07.quietempire.bootstrap.QuietEmpireGame;
import com.th07.quietempire.core.GameContext;

public abstract class BaseScreen extends ScreenAdapter {
    protected final QuietEmpireGame game;
    protected final GameContext context;

    protected BaseScreen(QuietEmpireGame game) {
        this.game = game;
        this.context = game.getContext();
    }
}
