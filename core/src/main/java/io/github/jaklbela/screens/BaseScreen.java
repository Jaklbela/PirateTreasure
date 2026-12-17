package io.github.jaklbela.screens;

import static io.github.jaklbela.game.GameSettings.*;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;


import io.github.jaklbela.Main;

public abstract class BaseScreen extends ScreenAdapter {
    protected Stage baseStage;
    protected Main mainClass;

    protected Viewport baseViewport;

    public BaseScreen(Main mainClass) {
        this.mainClass = mainClass;
        baseViewport = new FitViewport(SCREEN_WIDTH, SCREEN_HEIGHT, mainClass.camera);
        baseStage = new Stage(baseViewport);
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(baseStage);
    }

    @Override
    public void render(float delta) {
        render(delta, true);
    }

    public void render(float delta, boolean clearScreen) {
        if (clearScreen) ScreenUtils.clear(Color.GRAY);
        baseStage.act(delta);
        baseStage.draw();
        handleInput();
    }

    public void handleInput() {
    }

    @Override
    public void resize(int width, int height) {
        baseStage.getViewport().update(width, height, false);
    }

    @Override
    public void dispose() {
        baseStage.dispose();
    }
}
