package com.th07.quietempire.world.entity;

import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;
import java.util.List;

public class WorldEntity {
    private static final float ARRIVAL_THRESHOLD = 0.03f;

    private final String id;
    private final Vector2 position;
    private final float radius;
    private final float moveSpeed;
    private final List<Vector2> route;

    private int routeIndex;

    public WorldEntity(String id, float startX, float startY, float radius, float moveSpeed, List<Vector2> route) {
        this.id = id;
        this.position = new Vector2(startX, startY);
        this.radius = radius;
        this.moveSpeed = moveSpeed;
        this.route = copyRoute(route);
        this.routeIndex = 0;
    }

    public String getId() {
        return id;
    }

    public Vector2 getPosition() {
        return position;
    }

    public float getRadius() {
        return radius;
    }

    public float getSortY() {
        return position.y;
    }

    public void update(float delta) {
        if (route.isEmpty()) {
            return;
        }

        Vector2 target = route.get(routeIndex);
        float dx = target.x - position.x;
        float dy = target.y - position.y;
        float distance = (float) Math.sqrt(dx * dx + dy * dy);

        if (distance <= ARRIVAL_THRESHOLD) {
            routeIndex = (routeIndex + 1) % route.size();
            return;
        }

        float travel = moveSpeed * delta;
        if (travel >= distance) {
            position.set(target);
            routeIndex = (routeIndex + 1) % route.size();
            return;
        }

        position.x += dx / distance * travel;
        position.y += dy / distance * travel;
    }

    private List<Vector2> copyRoute(List<Vector2> sourceRoute) {
        List<Vector2> copy = new ArrayList<>(sourceRoute.size());
        for (Vector2 point : sourceRoute) {
            copy.add(new Vector2(point));
        }
        return copy;
    }
}
