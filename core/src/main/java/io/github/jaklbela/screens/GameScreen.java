package io.github.jaklbela.screens;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;

import io.github.jaklbela.Main;
import io.github.jaklbela.game.GameResources;
import io.github.jaklbela.utils.Level;
import io.github.jaklbela.utils.MapManager;
import io.github.jaklbela.world.B2WorldManager;

public class GameScreen extends BaseScreen {

    private OrthoCachedTiledMapRenderer mapRenderer;
    private Level level;
    private MapManager mapManager;
    private B2WorldManager b2WorldManager;

    public GameScreen(Main mainClass) {
        super(mainClass);
        b2WorldManager = new B2WorldManager();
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
        b2WorldManager.buildWorld(mapManager);

        for (Actor actor : b2WorldManager.getAllActors()) {
            baseStage.addActor(actor);
        }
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
        b2WorldManager.stepWorld();
        mainClass.camera.update();
    }

    private void clearLevel() {
        for (Actor actor : b2WorldManager.getAllActors()) {
            actor.remove();
        }
        b2WorldManager.clearWorld();
    }

    @Override
    public void dispose() {
        mapManager.dispose();
        mapRenderer.dispose();
        b2WorldManager.dispose();
        super.dispose();
    }

}
