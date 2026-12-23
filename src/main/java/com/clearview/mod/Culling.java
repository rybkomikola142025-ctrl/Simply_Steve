package com.clearview.mod;

import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.BlockView;
import net.minecraft.world.RayTraceContext;

import java.util.Map;
import java.util.WeakHashMap;

public final class Culling {
    private static final class Result {
        long time;
        boolean hidden;
    }

    private static final Map<Entity, Result> CACHE = new WeakHashMap<>();

    /** True when solid blocks cover the bottom, middle and top of the entity. Rechecked every 150 ms. */
    public static boolean isHidden(Entity entity, Vec3d camera) {
        Result r = CACHE.computeIfAbsent(entity, e -> new Result());
        long now = System.currentTimeMillis();
        if (now - r.time >= 150) {
            r.time = now;
            Box box = entity.getBoundingBox();
            r.hidden = blocked(entity, camera, box.minY + 0.1D)
                    && blocked(entity, camera, (box.minY + box.maxY) / 2.0D)
                    && blocked(entity, camera, box.maxY);
        }
        return r.hidden;
    }

    private static boolean blocked(Entity entity, Vec3d camera, double y) {
        RayTraceContext context = new RayTraceContext(camera, new Vec3d(entity.x, y, entity.z),
                RayTraceContext.ShapeType.COLLIDER, RayTraceContext.FluidHandling.NONE, entity);
        return BlockView.rayTrace(context, (c, pos) -> {
            BlockState state = entity.world.getBlockState(pos);
            return state.isFullOpaque(entity.world, pos) ? Boolean.TRUE : null;
        }, c -> Boolean.FALSE);
    }
}
