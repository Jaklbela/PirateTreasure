package io.github.jaklbela;

import static io.github.jaklbela.game.GameSettings.*;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import io.github.jaklbela.screens.BaseScreen;
import io.github.jaklbela.screens.GameScreen;
import io.github.jaklbela.screens.MenuScreen;
import io.github.jaklbela.screens.SettingsScreen;

public class Main extends Game {

    public OrthographicCamera camera;
    public Skin skin;

    public GameScreen gameScreen;
    public MenuScreen menuScreen;
    public SettingsScreen settingsScreen;

    @Override
    public void create() {
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCREEN_WIDTH, SCREEN_HEIGHT);
        skin = new Skin(Gdx.files.internal(SKIN_PATH));

        gameScreen = new GameScreen(this);
        menuScreen = new MenuScreen(this);
        settingsScreen = new SettingsScreen(this);

        setScreen(menuScreen);
    }


    @Override
    public void dispose() {
        skin.dispose();
    }
}
