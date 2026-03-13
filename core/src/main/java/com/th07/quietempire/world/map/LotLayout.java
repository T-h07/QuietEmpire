package com.th07.quietempire.world.map;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.th07.quietempire.world.entity.WorldEntity;
import com.th07.quietempire.world.prop.WorldProp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LotLayout {
    private final WorldLot lot;
    private final List<WorldProp> props;
    private final List<WorldEntity> entities;
    private final List<Vector2> routePath;
    private final Rectangle workZoneBounds;

    public LotLayout(
            WorldLot lot,
            List<WorldProp> props,
            List<WorldEntity> entities,
            List<Vector2> routePath,
            Rectangle workZoneBounds
    ) {
        this.lot = lot;
        this.props = Collections.unmodifiableList(new ArrayList<>(props));
        this.entities = Collections.unmodifiableList(new ArrayList<>(entities));
        this.routePath = Collections.unmodifiableList(copyRoute(routePath));
        this.workZoneBounds = new Rectangle(workZoneBounds);
    }

    public WorldLot getLot() {
        return lot;
    }

    public List<WorldProp> getProps() {
        return props;
    }

    public List<WorldEntity> getEntities() {
        return entities;
    }

    public List<Vector2> getRoutePath() {
        return routePath;
    }

    public Rectangle getWorkZoneBounds() {
        return workZoneBounds;
    }

    private List<Vector2> copyRoute(List<Vector2> sourceRoute) {
        List<Vector2> copy = new ArrayList<>(sourceRoute.size());
        for (Vector2 point : sourceRoute) {
            copy.add(new Vector2(point));
        }
        return copy;
    }
}
