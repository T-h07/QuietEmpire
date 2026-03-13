package com.th07.quietempire.screen.game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;

public class GameInputHandler extends InputAdapter {
    private final GameScreen screen;

    public GameInputHandler(GameScreen screen) {
        this.screen = screen;
    }

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.ESCAPE) {
            screen.returnToMainMenu();
            return true;
        }
        if (keycode == Input.Keys.G) {
            screen.toggleGrid();
            return true;
        }
        return false;
    }
}
