package com.th07.quietempire.world;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;

public class WorldCameraController {
    private final OrthographicCamera camera;
    private final float worldWidth;
    private final float worldHeight;
    private final float moveSpeed;

    private float viewportWidth;
    private float viewportHeight;

    public WorldCameraController(OrthographicCamera camera, float worldWidth, float worldHeight, float moveSpeed) {
        this.camera = camera;
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
        this.moveSpeed = moveSpeed;
    }

    public void setViewportSize(float viewportWidth, float viewportHeight) {
        this.viewportWidth = viewportWidth;
        this.viewportHeight = viewportHeight;
        clampToWorldBounds();
        camera.update();
    }

    public void centerOnMap() {
        camera.position.set(worldWidth * 0.5f, worldHeight * 0.5f, 0f);
        clampToWorldBounds();
        camera.update();
    }

    public void update(float delta) {
        float moveX = 0f;
        float moveY = 0f;

        if (isPressed(Input.Keys.A, Input.Keys.LEFT)) {
            moveX -= 1f;
        }
        if (isPressed(Input.Keys.D, Input.Keys.RIGHT)) {
            moveX += 1f;
        }
        if (isPressed(Input.Keys.S, Input.Keys.DOWN)) {
            moveY -= 1f;
        }
        if (isPressed(Input.Keys.W, Input.Keys.UP)) {
            moveY += 1f;
        }

        if (moveX == 0f && moveY == 0f) {
            return;
        }

        float length = (float) Math.sqrt(moveX * moveX + moveY * moveY);
        moveX /= length;
        moveY /= length;

        camera.position.add(moveX * moveSpeed * delta, moveY * moveSpeed * delta, 0f);
        clampToWorldBounds();
        camera.update();
    }

    private void clampToWorldBounds() {
        float halfViewportWidth = viewportWidth * 0.5f;
        float halfViewportHeight = viewportHeight * 0.5f;

        if (worldWidth <= viewportWidth) {
            camera.position.x = worldWidth * 0.5f;
        } else {
            camera.position.x = MathUtils.clamp(camera.position.x, halfViewportWidth, worldWidth - halfViewportWidth);
        }

        if (worldHeight <= viewportHeight) {
            camera.position.y = worldHeight * 0.5f;
        } else {
            camera.position.y = MathUtils.clamp(camera.position.y, halfViewportHeight, worldHeight - halfViewportHeight);
        }
    }

    private boolean isPressed(int primary, int secondary) {
        return Gdx.input.isKeyPressed(primary) || Gdx.input.isKeyPressed(secondary);
    }
}
