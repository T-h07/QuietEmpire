package com.th07.quietempire.world.render;

import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Matrix4;
import com.th07.quietempire.world.entity.WorldEntity;
import com.th07.quietempire.world.map.WorldLot;
import com.th07.quietempire.world.overlay.WorldOverlayState;
import com.th07.quietempire.world.prop.WorldProp;
import com.th07.quietempire.world.station.PlacedStation;

import java.util.List;

public class WorldSceneRenderer {
    private final GroundLayerRenderer groundLayerRenderer;
    private final ObjectLayerRenderer objectLayerRenderer;
    private final OverlayLayerRenderer overlayLayerRenderer;
    private final DebugGridRenderer debugGridRenderer;

    public WorldSceneRenderer(ShapeRenderer shapeRenderer) {
        this.groundLayerRenderer = new GroundLayerRenderer(shapeRenderer);
        this.objectLayerRenderer = new ObjectLayerRenderer(shapeRenderer);
        this.overlayLayerRenderer = new OverlayLayerRenderer(shapeRenderer);
        this.debugGridRenderer = new DebugGridRenderer(shapeRenderer);
    }

    public void render(
            Matrix4 projection,
            WorldLot lot,
            List<WorldProp> props,
            List<PlacedStation> placedStations,
            List<WorldEntity> entities,
            WorldOverlayState overlays,
            PlacedStation selectedStation,
            PlacedStation hoveredStation,
            WorldRenderFlags renderFlags
    ) {
        groundLayerRenderer.render(projection, lot);
        objectLayerRenderer.render(
                projection,
                lot,
                props,
                placedStations,
                entities,
                selectedStation,
                hoveredStation,
                renderFlags.isShadowsVisible()
        );

        if (renderFlags.isOverlaysVisible()) {
            overlayLayerRenderer.render(projection, lot, overlays);
        }
        if (renderFlags.isGridVisible()) {
            debugGridRenderer.render(projection, lot);
        }
    }
}
