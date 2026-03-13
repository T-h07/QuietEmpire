package com.th07.quietempire.bootstrap;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Screen;
import com.th07.quietempire.core.GameContext;
import com.th07.quietempire.screen.game.GameScreen;
import com.th07.quietempire.screen.menu.MainMenuScreen;
import com.th07.quietempire.util.ResizeUtils;

public class QuietEmpireGame extends Game {
    private GameContext context;

    @Override
    public void create() {
        context = new GameContext();
        switchScreen(GameBootstrap.createInitialScreen(this));
    }

    @Override
    public void render() {
        if (getScreen() == null) {
            return;
        }
        super.render();
    }

    @Override
    public void resize(int width, int height) {
        if (!ResizeUtils.isValidSize(width, height)) {
            return;
        }
        super.resize(width, height);
    }

    @Override
    public void dispose() {
        Screen activeScreen = getScreen();
        super.setScreen(null);
        if (activeScreen != null) {
            activeScreen.dispose();
        }
        if (context != null) {
            context.dispose();
            context = null;
        }
    }

    public GameContext getContext() {
        return context;
    }

    public void showMainMenu() {
        switchScreen(new MainMenuScreen(this));
    }

    public void startNewGame() {
        switchScreen(new GameScreen(this));
    }

    private void switchScreen(Screen nextScreen) {
        Screen previousScreen = getScreen();
        super.setScreen(nextScreen);
        if (previousScreen != null) {
            previousScreen.dispose();
        }
    }
}
