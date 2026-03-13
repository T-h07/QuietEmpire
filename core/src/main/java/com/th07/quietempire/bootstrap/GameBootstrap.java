package com.th07.quietempire.bootstrap;

import com.badlogic.gdx.Screen;
import com.th07.quietempire.screen.menu.MainMenuScreen;

public final class GameBootstrap {
    private GameBootstrap() {
    }

    public static Screen createInitialScreen(QuietEmpireGame game) {
        return new MainMenuScreen(game);
    }
}
