package io.github.jaklbela.world;

import static io.github.jaklbela.game.GameSettings.POSITION_ITERATIONS;
import static io.github.jaklbela.game.GameSettings.STEP_TIME;
import static io.github.jaklbela.game.GameSettings.VELOCITY_ITERATIONS;
import static io.github.jaklbela.objects.MapLayers.ACTOR;
import static io.github.jaklbela.objects.MapLayers.FLOOR_AND_WALL;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.maps.objects.RectangleMapObject;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.Box2D;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.Disposable;

import java.util.ArrayList;
import java.util.List;

import io.github.jaklbela.objects.MapObjects;
import io.github.jaklbela.objects.characters.Enemy;
import io.github.jaklbela.objects.characters.Player;
import io.github.jaklbela.objects.wrappers.StaticBlock;
import io.github.jaklbela.utils.MapManager;

public class B2WorldManager implements Disposable {
    public World world;
    private float accumulator;
    private Player player;
    private ArrayList<Actor> actorsList;
    private ArrayList<Disposable> disposablesList;

    public B2WorldManager() {
        Box2D.init();
        world = new World(new Vector2(0, -10), true);
        actorsList = new ArrayList<>();
        disposablesList = new ArrayList<>();
    }

    public void stepWorld() {
        float delta = Gdx.graphics.getDeltaTime();
        accumulator += Math.min(delta, 0.25f);

        if (accumulator >= STEP_TIME) {
            accumulator -= STEP_TIME;
            world.step(STEP_TIME, VELOCITY_ITERATIONS, POSITION_ITERATIONS);
        }
    }

    public void buildWorld(MapManager mapManager) {

        for (
            RectangleMapObject object :
            mapManager.getMap().getLayers().get(FLOOR_AND_WALL.getName()).getObjects().getByType(RectangleMapObject.class)
        ) {
            Rectangle rect = object.getRectangle();
            new StaticBlock(world, rect);
        }

        for (
            RectangleMapObject object :
            mapManager.getMap().getLayers().get(ACTOR.getName()).getObjects().getByType(RectangleMapObject.class)
        ) {
            Rectangle rect = object.getRectangle();

            if (object.getName().equals(MapObjects.PLAYER.getName())) {
                player = new Player(world, rect, mapManager.getTileScale());
                disposablesList.add(player);
            } else if (object.getName().equals(MapObjects.ENEMY.getName())) {
                Enemy enemy = new Enemy(world, rect, (int) object.getProperties().get("walkLength"), mapManager.getTileScale());
                actorsList.add(enemy);
                disposablesList.add(enemy);
            }
        }
    }

    public List<Actor> getAllActors() {
        List<Actor> actors = new ArrayList<>();
        actors.add(player);
        actors.addAll(actorsList);
        return actors;
    }

    public void clearWorld() {
        world = new World(new Vector2(0, -10), true);
        player = null;
        actorsList.clear();
        dispose();
    }

    @Override
    public void dispose() {
        for (Disposable disposable : disposablesList) {
            disposable.dispose();
        }
        disposablesList.clear();
    }

}
