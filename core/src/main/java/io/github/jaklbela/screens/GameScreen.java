package io.github.jaklbela.screens;

import com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.jaklbela.Main;
import io.github.jaklbela.utils.Level;
import io.github.jaklbela.utils.MapManager;

public class GameScreen extends BaseScreen {

    private OrthoCachedTiledMapRenderer mapRenderer;
    private Level level;
    private MapManager mapManager;

    public GameScreen(Main mainClass) {
        super(mainClass);
    }

    @Override
    public void show() {
        super.show();
        startGame();
    }

    private void startGame() {
        loadLevel();
    }

    private void loadLevel() {
        mapManager = new MapManager(level.getPath());
        mapRenderer = new OrthoCachedTiledMapRenderer(mapManager.getMap(), mapManager.getTileScale());
    }

    public void setLevel(Level level) {
        this.level = level;
    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0, 0);
        mapRenderer.setView(mainClass.camera);
        mapRenderer.render();
        super.render(delta, false);
    }
}
