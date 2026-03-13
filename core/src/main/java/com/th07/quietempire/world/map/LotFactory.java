package com.th07.quietempire.world.map;

import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.entity.WorldEntity;
import com.th07.quietempire.world.prop.WorldProp;
import com.th07.quietempire.world.prop.WorldPropType;
import com.th07.quietempire.world.render.WorldRenderLayer;

import java.util.ArrayList;
import java.util.List;

public final class LotFactory {
    private LotFactory() {
    }

    public static LotLayout createStarterLot() {
        WorldLot lot = new WorldLot(
                WorldVisualConfig.LOT_WIDTH_TILES,
                WorldVisualConfig.LOT_HEIGHT_TILES,
                WorldVisualConfig.TILE_SIZE_WORLD_UNITS,
                WorldVisualConfig.WORLD_ORIGIN_X,
                WorldVisualConfig.WORLD_ORIGIN_Y
        );

        paintBaseGround(lot);
        paintGroundDecals(lot);

        List<WorldProp> props = new ArrayList<>();
        addFences(lot, props);
        addProps(lot, props);

        List<Vector2> routePath = buildRoutePath(lot);
        List<WorldEntity> entities = List.of(
                new WorldEntity(
                        "worker-placeholder-1",
                        routePath.get(0).x,
                        routePath.get(0).y,
                        0.32f,
                        2.8f,
                        routePath
                )
        );

        Rectangle workZone = new Rectangle(
                lot.tileToWorldX(8),
                lot.tileToWorldY(14),
                lot.getTileSize() * 10f,
                lot.getTileSize() * 8f
        );

        return new LotLayout(lot, props, entities, routePath, workZone);
    }

    private static void paintBaseGround(WorldLot lot) {
        for (int x = 0; x < lot.getWidthInTiles(); x++) {
            for (int y = 0; y < lot.getHeightInTiles(); y++) {
                GroundBaseType base = ((x + y) % 2 == 0) ? GroundBaseType.SOIL_DARK : GroundBaseType.SOIL_MID;
                lot.setBaseType(x, y, base);
            }
        }

        paintBaseRect(lot, 3, 4, 14, 9, GroundBaseType.COMPACT);
        paintBaseRect(lot, 20, 4, 15, 7, GroundBaseType.COMPACT);
        paintBaseRect(lot, 25, 14, 12, 9, GroundBaseType.COMPACT);
    }

    private static void paintGroundDecals(WorldLot lot) {
        for (int x = 2; x < lot.getWidthInTiles() - 2; x++) {
            lot.setDecalType(x, 12, GroundDecalType.PATH);
            lot.setDecalType(x, 13, GroundDecalType.PATH);
        }
        for (int y = 2; y < lot.getHeightInTiles() - 2; y++) {
            lot.setDecalType(20, y, GroundDecalType.PATH);
            lot.setDecalType(21, y, GroundDecalType.PATH);
        }

        paintDecalRect(lot, 9, 15, 8, 6, GroundDecalType.PLOT);
        paintDecalRect(lot, 28, 16, 6, 4, GroundDecalType.PLOT);
        paintDecalRect(lot, 5, 21, 7, 3, GroundDecalType.PATCH);
    }

    private static void addFences(WorldLot lot, List<WorldProp> props) {
        for (int x = 2; x <= lot.getWidthInTiles() - 3; x += 2) {
            props.add(createFenceProp("fence-south-" + x, lot.tileToWorldX(x) + 0.18f, lot.tileToWorldY(2) + 0.16f));
            props.add(createFenceProp("fence-north-" + x, lot.tileToWorldX(x) + 0.18f, lot.tileToWorldY(lot.getHeightInTiles() - 3) + 0.16f));
        }
        for (int y = 4; y <= lot.getHeightInTiles() - 5; y += 2) {
            props.add(createFenceProp("fence-west-" + y, lot.tileToWorldX(2) + 0.18f, lot.tileToWorldY(y) + 0.16f));
            props.add(createFenceProp("fence-east-" + y, lot.tileToWorldX(lot.getWidthInTiles() - 3) + 0.18f, lot.tileToWorldY(y) + 0.16f));
        }
    }

    private static void addProps(WorldLot lot, List<WorldProp> props) {
        props.add(new WorldProp(
                "storage-yard",
                WorldPropType.STORAGE,
                lot.tileToWorldX(6),
                lot.tileToWorldY(6),
                3f,
                2f,
                1.6f,
                WorldRenderLayer.WORLD_OBJECT,
                false
        ));
        props.add(new WorldProp(
                "workstation-a",
                WorldPropType.WORKSTATION,
                lot.tileToWorldX(27),
                lot.tileToWorldY(7),
                2.5f,
                1.8f,
                1.2f,
                WorldRenderLayer.WORLD_OBJECT,
                false
        ));
        props.add(new WorldProp(
                "barrier-stack",
                WorldPropType.BLOCKER,
                lot.tileToWorldX(25),
                lot.tileToWorldY(18),
                2.2f,
                1.3f,
                1.5f,
                WorldRenderLayer.WORLD_OBJECT,
                false
        ));
        props.add(new WorldProp(
                "tree-anchor",
                WorldPropType.TREE,
                lot.tileToWorldX(19),
                lot.tileToWorldY(20),
                1.1f,
                1.0f,
                2.8f,
                WorldRenderLayer.WORLD_OBJECT,
                true
        ));
    }

    private static List<Vector2> buildRoutePath(WorldLot lot) {
        List<Vector2> route = new ArrayList<>();
        route.add(new Vector2(lot.tileCenterWorldX(8), lot.tileCenterWorldY(7)));
        route.add(new Vector2(lot.tileCenterWorldX(15), lot.tileCenterWorldY(13)));
        route.add(new Vector2(lot.tileCenterWorldX(21), lot.tileCenterWorldY(13)));
        route.add(new Vector2(lot.tileCenterWorldX(28), lot.tileCenterWorldY(8)));
        route.add(new Vector2(lot.tileCenterWorldX(32), lot.tileCenterWorldY(17)));
        route.add(new Vector2(lot.tileCenterWorldX(22), lot.tileCenterWorldY(21)));
        route.add(new Vector2(lot.tileCenterWorldX(10), lot.tileCenterWorldY(18)));
        return route;
    }

    private static WorldProp createFenceProp(String id, float x, float y) {
        return new WorldProp(
                id,
                WorldPropType.FENCE_POST,
                x,
                y,
                0.64f,
                0.34f,
                0.9f,
                WorldRenderLayer.WORLD_OBJECT,
                false
        );
    }

    private static void paintBaseRect(
            WorldLot lot,
            int startX,
            int startY,
            int width,
            int height,
            GroundBaseType baseType
    ) {
        for (int x = startX; x < startX + width; x++) {
            for (int y = startY; y < startY + height; y++) {
                lot.setBaseType(x, y, baseType);
            }
        }
    }

    private static void paintDecalRect(
            WorldLot lot,
            int startX,
            int startY,
            int width,
            int height,
            GroundDecalType decalType
    ) {
        for (int x = startX; x < startX + width; x++) {
            for (int y = startY; y < startY + height; y++) {
                lot.setDecalType(x, y, decalType);
            }
        }
    }
}
