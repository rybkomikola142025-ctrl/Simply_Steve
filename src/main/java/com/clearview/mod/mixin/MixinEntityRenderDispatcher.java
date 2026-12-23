package com.clearview.mod.mixin;

import com.clearview.mod.Culling;
import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.client.render.VisibleRegion;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(EntityRenderDispatcher.class)
public abstract class MixinEntityRenderDispatcher {
    @Inject(method = "shouldRender", at = @At("RETURN"), cancellable = true)
    private void clearviewCull(Entity entity, VisibleRegion region, double x, double y, double z,
                               CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValue()) return;
        boolean mob = entity instanceof MobEntity;
        if (!mob && !(entity instanceof ItemEntity)) return;
        // never hide glowing or very large mobs
        if (entity.isGlowing() || entity.getWidth() > 3.0F) return;

        ClearViewConfig c = ClearViewConfig.INSTANCE;
        double dx = entity.x - x, dy = entity.y - y, dz = entity.z - z;
        if (c.cullFar && dx * dx + dy * dy + dz * dz > c.cullDistance * c.cullDistance) {
            cir.setReturnValue(false);
        } else if (c.cullHidden && mob && Culling.isHidden(entity, new Vec3d(x, y, z))) {
            cir.setReturnValue(false);
        }
    }
}
