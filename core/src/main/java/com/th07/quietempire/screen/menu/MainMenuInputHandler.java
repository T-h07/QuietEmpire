package com.th07.quietempire.screen.menu;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;

public class MainMenuInputHandler extends InputAdapter {
    private final MainMenuScreen screen;

    public MainMenuInputHandler(MainMenuScreen screen) {
        this.screen = screen;
    }

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.UP || keycode == Input.Keys.W) {
            screen.moveSelection(-1);
            return true;
        }
        if (keycode == Input.Keys.DOWN || keycode == Input.Keys.S) {
            screen.moveSelection(1);
            return true;
        }
        if (keycode == Input.Keys.ENTER || keycode == Input.Keys.SPACE) {
            screen.activateSelection();
            return true;
        }
        if (keycode == Input.Keys.ESCAPE) {
            screen.exitGame();
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        return screen.onPointerMoved(screenX, screenY);
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button != Input.Buttons.LEFT) {
            return false;
        }
        return screen.onPointerClicked(screenX, screenY);
    }
}
