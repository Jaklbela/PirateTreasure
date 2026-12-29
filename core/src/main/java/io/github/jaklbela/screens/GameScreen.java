package io.github.jaklbela.screens;

import static io.github.jaklbela.game.GameSettings.SCREEN_HEIGHT;
import static io.github.jaklbela.game.GameSettings.SCREEN_WIDTH;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.maps.tiled.renderers.OrthoCachedTiledMapRenderer;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;

import io.github.jaklbela.Main;
import io.github.jaklbela.game.GameResources;
import io.github.jaklbela.ui.components.LiveBackground;
import io.github.jaklbela.ui.screens.GameUi;
import io.github.jaklbela.utils.Level;
import io.github.jaklbela.utils.MapManager;
import io.github.jaklbela.world.B2WorldManager;

public class GameScreen extends BaseScreen {

    private OrthoCachedTiledMapRenderer mapRenderer;
    private Level level;
    private MapManager mapManager;
    private B2WorldManager b2WorldManager;

    private final GameUi gameUi;
    private final Stage hudStage;

    private final LiveBackground liveBackground;
    private final Stage backgroundStage;

    public GameScreen(Main mainClass) {
        super(mainClass);

        FitViewport gameUiViewport = new FitViewport(SCREEN_WIDTH, SCREEN_HEIGHT);
        gameUiViewport.setScreenBounds(0, 0, (int) SCREEN_WIDTH, (int) SCREEN_HEIGHT);
        hudStage = new Stage(gameUiViewport);
        backgroundStage = new Stage(gameUiViewport);

        b2WorldManager = new B2WorldManager();
        gameUi = new GameUi(mainClass.skin);
        liveBackground = new LiveBackground();

        backgroundStage.addActor(liveBackground);
        hudStage.addActor(gameUi);
    }

    @Override
    public void show() {
        Gdx.input.setInputProcessor(hudStage);
        startGame();
    }

    private void startGame() {
        loadLevel();
    }

    private void loadLevel() {
        mapManager = new MapManager(level.getPath());
        mapRenderer = new OrthoCachedTiledMapRenderer(mapManager.getMap(), mapManager.getTileScale());
        mapRenderer.setBlending(true);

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
        b2WorldManager.stepWorld();
        mainClass.camera.update();
        mainClass.camera.position.x =
            Math.min(
                Math.max(b2WorldManager.player.getX(), SCREEN_WIDTH / 2f),
                mapManager.getTileScale() * mapManager.getTileSize()
                    * mapManager.getCountOfTilesHorizontal() - SCREEN_WIDTH / 2f
            );
        liveBackground.computeCloudPositions(mainClass.camera.position.x);

        ScreenUtils.clear(0, 0, 0, 0);

        backgroundStage.act();
        backgroundStage.draw();
        mapRenderer.setView(mainClass.camera);
        mapRenderer.render();

        super.render(delta, false);
        hudStage.act();
        hudStage.draw();
    }

    @Override
    public void handleInput() {
        if (Gdx.input.isKeyPressed(Input.Keys.UP)
            || (gameUi.mobileController != null
            && gameUi.mobileController.upButton.isPressed())) {
            b2WorldManager.player.moveUp();
        }

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)
            || (gameUi.mobileController != null
            && gameUi.mobileController.backButton.isPressed())) {
            b2WorldManager.player.moveBack();


        } if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)
            || (gameUi.mobileController != null
            && gameUi.mobileController.forwardButton.isPressed())) {
            b2WorldManager.player.moveForward();


        } if (Gdx.input.isKeyPressed(Input.Keys.F)
            || (gameUi.mobileController != null
            && gameUi.mobileController.attackButton.isPressed())) {
            b2WorldManager.player.attack();
        }
    }

    @Override
    public void hide() {
        mainClass.camera.position.x = SCREEN_WIDTH / 2f;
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
        hudStage.dispose();
        backgroundStage.dispose();
        liveBackground.dispose();
        super.dispose();
    }

}
