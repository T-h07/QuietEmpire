package com.th07.quietempire.world;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.MathUtils;

public class WorldCameraController {
    private final OrthographicCamera camera;
    private final float worldMinX;
    private final float worldMinY;
    private final float worldMaxX;
    private final float worldMaxY;
    private final float moveSpeed;
    private final float minZoom;
    private final float maxZoom;

    private float viewportWidth;
    private float viewportHeight;

    public WorldCameraController(
            OrthographicCamera camera,
            float worldMinX,
            float worldMinY,
            float worldWidth,
            float worldHeight,
            float moveSpeed,
            float minZoom,
            float maxZoom
    ) {
        this.camera = camera;
        this.worldMinX = worldMinX;
        this.worldMinY = worldMinY;
        this.worldMaxX = worldMinX + worldWidth;
        this.worldMaxY = worldMinY + worldHeight;
        this.moveSpeed = moveSpeed;
        this.minZoom = minZoom;
        this.maxZoom = maxZoom;
    }

    public void setViewportSize(float viewportWidth, float viewportHeight) {
        this.viewportWidth = viewportWidth;
        this.viewportHeight = viewportHeight;
        clampToWorldBounds();
        camera.update();
    }

    public void centerOnMap() {
        camera.position.set(
                (worldMinX + worldMaxX) * 0.5f,
                (worldMinY + worldMaxY) * 0.5f,
                0f
        );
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

        float adjustedSpeed = moveSpeed * camera.zoom;
        camera.position.add(moveX * adjustedSpeed * delta, moveY * adjustedSpeed * delta, 0f);
        clampToWorldBounds();
        camera.update();
    }

    public void zoomBy(float zoomDelta) {
        camera.zoom = MathUtils.clamp(camera.zoom + zoomDelta, minZoom, maxZoom);
        clampToWorldBounds();
        camera.update();
    }

    public float getZoom() {
        return camera.zoom;
    }

    private void clampToWorldBounds() {
        float effectiveViewportWidth = viewportWidth * camera.zoom;
        float effectiveViewportHeight = viewportHeight * camera.zoom;
        float halfViewportWidth = effectiveViewportWidth * 0.5f;
        float halfViewportHeight = effectiveViewportHeight * 0.5f;
        float worldWidth = worldMaxX - worldMinX;
        float worldHeight = worldMaxY - worldMinY;

        if (worldWidth <= effectiveViewportWidth) {
            camera.position.x = worldMinX + worldWidth * 0.5f;
        } else {
            camera.position.x = MathUtils.clamp(camera.position.x, worldMinX + halfViewportWidth, worldMaxX - halfViewportWidth);
        }

        if (worldHeight <= effectiveViewportHeight) {
            camera.position.y = worldMinY + worldHeight * 0.5f;
        } else {
            camera.position.y = MathUtils.clamp(camera.position.y, worldMinY + halfViewportHeight, worldMaxY - halfViewportHeight);
        }
    }

    private boolean isPressed(int primary, int secondary) {
        return Gdx.input.isKeyPressed(primary) || Gdx.input.isKeyPressed(secondary);
    }
}
