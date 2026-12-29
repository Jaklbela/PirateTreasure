package io.github.jaklbela.objects.characters;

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

public class Player extends PhysicalActor implements Disposable {

    private enum State {IDLE, RUNNING, JUMPING, ATTACKING}

    private Animation<TextureRegion> idleAnimation;
    private Animation<TextureRegion> runAnimation;
    private Animation<TextureRegion> jumpAnimation;
    private Animation<TextureRegion> attackAnimation;
    private TextureRegionDrawable drawable;
    private float timer;
    private float tileScale;
    private State state;
    private int leftLives;
    private boolean needToBeSwapped;

    public Player(World world, Rectangle bounds, float tileScale) {
        this.tileScale = tileScale;

        setPhysicalObject(
            new PhysicalObject.PhysicalObjectBuilder(world, BodyDef.BodyType.DynamicBody)
                .addCircularFixture(bounds.getHeight() / 2, PLAYER_BIT)
                .setInitialPosition(bounds.x + bounds.getWidth() / 2, bounds.y + bounds.getHeight() / 2)
                .build(this)
        );

        timer = 0;
        state = State.IDLE;
        leftLives = PLAYER_LIVES;
        setSize(bounds.getWidth() * 2 * tileScale, bounds.getHeight() * tileScale);
        createAnimations();
    }

    public void moveUp() {
        getPhysicalObject().getBody().setLinearVelocity(
            new Vector2( getPhysicalObject().getBody().getLinearVelocity().x, 5f ) );
        state = State.JUMPING;
    }

    public void moveBack() {
        if (state == State.ATTACKING && !attackAnimation.isAnimationFinished(timer)) {
            return;
        }

        getPhysicalObject().getBody().applyForceToCenter(
            new Vector2(-10f, 0), true
        );

        needToBeSwapped = true;
        state = State.RUNNING;
    }

    public void moveForward() {
        if (state == State.ATTACKING && !attackAnimation.isAnimationFinished(timer)) {
            return;
        }

        getPhysicalObject().getBody().applyForceToCenter(
            new Vector2(10f, 0), true
        );

        needToBeSwapped = false;
        state = State.RUNNING;
    }

    public void attack() {
        state = State.ATTACKING;
    }

    private void createAnimations() {
        Texture texture = new Texture(GameResources.HERO_IMAGE_PATH);
        Array<TextureRegion> frames = new Array<>();
        drawable = new TextureRegionDrawable();
        setDrawable(drawable);

        for (int i = 0; i < 5; i++) {
            frames.add(new TextureRegion(texture, 64 * i, 4 * 40, 64, 40));
        }
        idleAnimation = new Animation<>(0.15f, frames, Animation.PlayMode.LOOP);
        frames.clear();

        for (int i = 0; i < 6; i++) {
            frames.add(new TextureRegion(texture, 64 * i, 0, 64, 40));
        }
        runAnimation = new Animation<>(0.15f, frames, Animation.PlayMode.LOOP);
        frames.clear();

        for (int i = 0; i < 3; i++) {
            frames.add(new TextureRegion(texture, 64 * i, 40, 64, 40));
        }
        jumpAnimation = new Animation<>(0.15f, frames, Animation.PlayMode.NORMAL);
        frames.clear();

        for (int i = 0; i < 3; i++) {
            frames.add(new TextureRegion(texture, 64 * i, 3 * 40, 64, 40));
        }
        attackAnimation = new Animation<>(0.15f, frames, Animation.PlayMode.NORMAL);
    }

    private void setAppropriateDrawable(float delta) {
        TextureRegion region;
         switch (state) {
             case RUNNING:
                 region = runAnimation.getKeyFrame(timer);
                 break;
             case JUMPING:
                 region = jumpAnimation.getKeyFrame(timer);
                 break;
             case ATTACKING:
                 region = attackAnimation.getKeyFrame(timer);
                 break;
             default:
                 region = idleAnimation.getKeyFrame(timer);
         }
        if (needToBeSwapped != region.isFlipX())
            region.flip(true, false);

        timer += delta;
        drawable.setRegion(region);
    }

    @Override
    public void act(float delta) {
        setAppropriateDrawable(delta);

        if (
            state == State.RUNNING
                && getPhysicalObject().getBody().getLinearVelocity().y == 0
                && getPhysicalObject().getBody().getLinearVelocity().x == 0
                || state == State.ATTACKING && attackAnimation.isAnimationFinished(timer)
                || state == State.JUMPING && jumpAnimation.isAnimationFinished(timer)
        ) {
            state = State.IDLE;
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
