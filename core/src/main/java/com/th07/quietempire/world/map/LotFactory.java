package com.th07.quietempire.world.map;

import com.badlogic.gdx.math.Vector2;
import com.th07.quietempire.config.WorldVisualConfig;
import com.th07.quietempire.world.entity.WorldEntity;
import com.th07.quietempire.world.prop.WorldProp;
import com.th07.quietempire.world.prop.WorldPropType;
import com.th07.quietempire.world.render.WorldRenderLayer;

import java.util.ArrayList;
import java.util.List;

public final class LotFactory {
    private static final TileArea BUILDABLE_AREA = new TileArea(6, 6, 30, 16);
    private static final TileArea STORAGE_AREA = new TileArea(7, 7, 8, 5);
    private static final TileArea WORKSTATION_AREA = new TileArea(24, 7, 9, 5);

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
        addStructuralProps(lot, props);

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

        return new LotLayout(
                lot,
                props,
                entities,
                routePath,
                BUILDABLE_AREA,
                STORAGE_AREA,
                WORKSTATION_AREA
        );
    }

    private static void paintBaseGround(WorldLot lot) {
        for (int x = 0; x < lot.getWidthInTiles(); x++) {
            for (int y = 0; y < lot.getHeightInTiles(); y++) {
                GroundBaseType base = ((x + y) % 2 == 0) ? GroundBaseType.SOIL_DARK : GroundBaseType.SOIL_MID;
                lot.setBaseType(x, y, base);
            }
        }

        paintBaseRect(lot, BUILDABLE_AREA, GroundBaseType.COMPACT);
        paintBaseRect(lot, STORAGE_AREA, GroundBaseType.COMPACT);
        paintBaseRect(lot, WORKSTATION_AREA, GroundBaseType.COMPACT);
        paintBaseRect(lot, 16, 16, 10, 4, GroundBaseType.COMPACT);
    }

    private static void paintGroundDecals(WorldLot lot) {
        for (int x = BUILDABLE_AREA.getX(); x < BUILDABLE_AREA.getX() + BUILDABLE_AREA.getWidth(); x++) {
            lot.setDecalType(x, 13, GroundDecalType.PATH);
        }
        for (int y = BUILDABLE_AREA.getY(); y < BUILDABLE_AREA.getY() + BUILDABLE_AREA.getHeight(); y++) {
            lot.setDecalType(20, y, GroundDecalType.PATH);
        }

        paintDecalRect(lot, 10, 16, 7, 5, GroundDecalType.PLOT);
        paintDecalRect(lot, 26, 16, 6, 4, GroundDecalType.PLOT);
        paintDecalRect(lot, 8, 22, 8, 2, GroundDecalType.PATCH);
        paintDecalRect(lot, 30, 21, 4, 2, GroundDecalType.PATCH);
    }

    private static void addFences(WorldLot lot, List<WorldProp> props) {
        for (int x = 2; x <= lot.getWidthInTiles() - 3; x += 2) {
            if (x >= 18 && x <= 22) {
                continue;
            }
            props.add(createFenceProp("fence-south-" + x, lot.tileToWorldX(x) + 0.2f, lot.tileToWorldY(2) + 0.2f));
            props.add(createFenceProp("fence-north-" + x, lot.tileToWorldX(x) + 0.2f, lot.tileToWorldY(lot.getHeightInTiles() - 3) + 0.2f));
        }
        for (int y = 4; y <= lot.getHeightInTiles() - 5; y += 2) {
            props.add(createFenceProp("fence-west-" + y, lot.tileToWorldX(2) + 0.2f, lot.tileToWorldY(y) + 0.2f));
            props.add(createFenceProp("fence-east-" + y, lot.tileToWorldX(lot.getWidthInTiles() - 3) + 0.2f, lot.tileToWorldY(y) + 0.2f));
        }
    }

    private static void addStructuralProps(WorldLot lot, List<WorldProp> props) {
        props.add(new WorldProp(
                "storage-yard",
                WorldPropType.STORAGE,
                lot.tileToWorldX(8),
                lot.tileToWorldY(8),
                4f,
                2f,
                1.6f,
                WorldRenderLayer.WORLD_OBJECT,
                false
        ));
        props.add(new WorldProp(
                "workstation-a",
                WorldPropType.WORKSTATION,
                lot.tileToWorldX(26),
                lot.tileToWorldY(8),
                4f,
                2f,
                1.2f,
                WorldRenderLayer.WORLD_OBJECT,
                false
        ));
        props.add(new WorldProp(
                "barrier-stack",
                WorldPropType.BLOCKER,
                lot.tileToWorldX(18),
                lot.tileToWorldY(18),
                3f,
                2f,
                1.5f,
                WorldRenderLayer.WORLD_OBJECT,
                false
        ));
        props.add(new WorldProp(
                "tree-anchor",
                WorldPropType.TREE,
                lot.tileToWorldX(35),
                lot.tileToWorldY(21),
                1f,
                1f,
                2.8f,
                WorldRenderLayer.WORLD_OBJECT,
                true
        ));
        props.add(new WorldProp(
                "tree-anchor-2",
                WorldPropType.TREE,
                lot.tileToWorldX(5),
                lot.tileToWorldY(22),
                1f,
                1f,
                2.5f,
                WorldRenderLayer.WORLD_OBJECT,
                true
        ));
    }

    private static List<Vector2> buildRoutePath(WorldLot lot) {
        List<Vector2> route = new ArrayList<>();
        route.add(new Vector2(lot.tileCenterWorldX(9), lot.tileCenterWorldY(9)));
        route.add(new Vector2(lot.tileCenterWorldX(15), lot.tileCenterWorldY(13)));
        route.add(new Vector2(lot.tileCenterWorldX(21), lot.tileCenterWorldY(13)));
        route.add(new Vector2(lot.tileCenterWorldX(28), lot.tileCenterWorldY(9)));
        route.add(new Vector2(lot.tileCenterWorldX(31), lot.tileCenterWorldY(17)));
        route.add(new Vector2(lot.tileCenterWorldX(24), lot.tileCenterWorldY(20)));
        route.add(new Vector2(lot.tileCenterWorldX(13), lot.tileCenterWorldY(19)));
        return route;
    }

    private static WorldProp createFenceProp(String id, float x, float y) {
            return new WorldProp(
                    id,
                    WorldPropType.FENCE_POST,
                    x,
                    y,
                    0.6f,
                    0.3f,
                    0.9f,
                    WorldRenderLayer.WORLD_OBJECT,
                    false
            );
    }

    private static void paintBaseRect(WorldLot lot, TileArea area, GroundBaseType baseType) {
        paintBaseRect(lot, area.getX(), area.getY(), area.getWidth(), area.getHeight(), baseType);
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
