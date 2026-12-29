package io.github.jaklbela.objects.characters;

import static io.github.jaklbela.game.GameSettings.ENEMY_BIT;
import static io.github.jaklbela.game.GameSettings.PLAYER_BIT;
import static io.github.jaklbela.game.GameSettings.PLAYER_LIVES;
import static io.github.jaklbela.game.GameSettings.SCALE;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.badlogic.gdx.physics.box2d.BodyDef;
import com.badlogic.gdx.physics.box2d.World;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Array;
import com.badlogic.gdx.utils.Disposable;

import io.github.jaklbela.game.GameResources;
import io.github.jaklbela.objects.PhysicalObject;

public class Enemy extends PhysicalActor implements Disposable {

    private enum State {IDLE, RUNNING}

    private Animation<TextureRegion> idleAnimation;
    private Animation<TextureRegion> runAnimation;
    private TextureRegionDrawable drawable;
    private float timer;
    private float tileScale;
    private State state;
    private int walkLength;
    private boolean needToBeSwapped;
    private float initialX;
    private boolean moveRightFlag;

    public Enemy(World world, Rectangle bounds, int walkLength, float tileScale) {
        this.tileScale = tileScale;

        setPhysicalObject(
            new PhysicalObject.PhysicalObjectBuilder(world, BodyDef.BodyType.DynamicBody)
                .addCircularFixture(bounds.getHeight() / 2, ENEMY_BIT)
                .setInitialPosition(bounds.x + bounds.getWidth() / 2, bounds.y + bounds.getHeight() / 2)
                .build(this)
        );

        initialX = bounds.getX();
        moveRightFlag = true;
        timer = 0;
        state = State.IDLE;
        this.walkLength = walkLength;
        setSize(bounds.getWidth() * 2 * tileScale, bounds.getHeight() * tileScale);
        createAnimations();
        moveRight();
    }

    private void createAnimations() {
        Texture texture = new Texture(GameResources.ENEMY_IMAGE_PATH);
        Array<TextureRegion> frames = new Array<>();
        drawable = new TextureRegionDrawable();
        setDrawable(drawable);

        for (int i = 0; i < 7; i++) {
            frames.add(new TextureRegion(texture, 34 * i, 0, 34, 30));
        }
        idleAnimation = new Animation<>(0.15f, frames, Animation.PlayMode.LOOP);
        frames.clear();

        for (int i = 0; i < 6; i++) {
            frames.add(new TextureRegion(texture, i * 34, 30, 34, 30));
        }
        runAnimation = new Animation<>(0.15f, frames, Animation.PlayMode.LOOP);
        frames.clear();
    }

    private void moveLeft() {
        getPhysicalObject().getBody().applyForceToCenter(new Vector2(-5f, 0), true);
        needToBeSwapped = true;
        state = State.RUNNING;
    }

    private void moveRight() {
        getPhysicalObject().getBody().applyForceToCenter(new Vector2(5f, 0), true);
        needToBeSwapped = false;
        state = State.RUNNING;
    }

    private void setAppropriateDrawable(float delta) {
        TextureRegion region;

        switch (state) {
            case RUNNING: {
                region = runAnimation.getKeyFrame(timer);
                break;
            }
            default:
                region = idleAnimation.getKeyFrame(timer);
        }

        if (needToBeSwapped == region.isFlipX()) region.flip(true, false);

        timer += delta;
        drawable.setRegion(region);
    }

    @Override
    public void act(float delta) {
        setAppropriateDrawable(delta);

        if (walkLength != 0) {
            if (moveRightFlag) moveRight();
            else moveLeft();

            if (getPhysicalObject().getBody().getPosition().x / SCALE - initialX > walkLength * 32) {
                moveRightFlag = false;
            } else if (getPhysicalObject().getBody().getPosition().x / SCALE - initialX < 0) {
                moveRightFlag = true;
            }
        }

        setPosition(
            (getPhysicalObject().getBody().getPosition().x) / SCALE * tileScale - getWidth() / 2,
            (getPhysicalObject().getBody().getPosition().y) / SCALE * tileScale - getHeight() / 1.5f
        );
    }

    @Override
    public void dispose() {
        idleAnimation.getKeyFrame(0).getTexture().dispose();
    }

}
