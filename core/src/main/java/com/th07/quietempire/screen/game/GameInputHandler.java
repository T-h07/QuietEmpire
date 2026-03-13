package com.th07.quietempire.screen.game;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;
import com.th07.quietempire.config.WorldVisualConfig;

public class GameInputHandler extends InputAdapter {
    private final GameScreen screen;

    public GameInputHandler(GameScreen screen) {
        this.screen = screen;
    }

    @Override
    public boolean keyDown(int keycode) {
        if (keycode == Input.Keys.ESCAPE) {
            screen.handleEscapeAction();
            return true;
        }
        if (keycode == Input.Keys.B) {
            screen.toggleBuildMode();
            return true;
        }
        if (keycode == Input.Keys.NUM_1) {
            screen.selectBuildType1();
            return true;
        }
        if (keycode == Input.Keys.NUM_2) {
            screen.selectBuildType2();
            return true;
        }
        if (keycode == Input.Keys.NUM_3) {
            screen.selectBuildType3();
            return true;
        }
        if (keycode == Input.Keys.G) {
            screen.toggleGrid();
            return true;
        }
        if (keycode == Input.Keys.O) {
            screen.toggleOverlays();
            return true;
        }
        if (keycode == Input.Keys.H) {
            screen.toggleShadows();
            return true;
        }
        if (keycode == Input.Keys.F2) {
            screen.toggleHoverCoordinates();
            return true;
        }
        if (keycode == Input.Keys.F3) {
            screen.toggleDebugText();
            return true;
        }
        if (keycode == Input.Keys.PAGE_UP || keycode == Input.Keys.EQUALS || keycode == Input.Keys.NUMPAD_ADD) {
            screen.adjustZoom(-WorldVisualConfig.CAMERA_ZOOM_STEP);
            return true;
        }
        if (keycode == Input.Keys.PAGE_DOWN || keycode == Input.Keys.MINUS || keycode == Input.Keys.NUMPAD_SUBTRACT) {
            screen.adjustZoom(WorldVisualConfig.CAMERA_ZOOM_STEP);
            return true;
        }
        return false;
    }

    @Override
    public boolean mouseMoved(int screenX, int screenY) {
        screen.handlePointerMoved(screenX, screenY);
        return false;
    }

    @Override
    public boolean touchDragged(int screenX, int screenY, int pointer) {
        screen.handlePointerMoved(screenX, screenY);
        return false;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        if (button == Input.Buttons.LEFT) {
            return screen.handlePrimaryClick(screenX, screenY);
        }
        if (button == Input.Buttons.RIGHT) {
            return screen.handleSecondaryClick(screenX, screenY);
        }
        return false;
    }

    @Override
    public boolean scrolled(float amountX, float amountY) {
        screen.adjustZoom(amountY * WorldVisualConfig.CAMERA_SCROLL_ZOOM_STEP);
        return true;
    }
}
