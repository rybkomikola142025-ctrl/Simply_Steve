package com.clearview.mod.mixin;

import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MobEntity.class)
public abstract class MixinMobEntity {
    @Unique
    private int clearviewTicks;

    @Inject(method = "mobTick", at = @At("HEAD"), cancellable = true)
    private void clearviewThrottle(CallbackInfo ci) {
        ClearViewConfig c = ClearViewConfig.INSTANCE;
        MobEntity self = (MobEntity) (Object) this;
        if (!c.mobAiThrottle || self.world.isClient) return;
        PlayerEntity player = self.world.getClosestPlayer(self, -1.0D);
        if (player == null || self.distanceTo(player) <= c.throttleDistance) return;
        if (++clearviewTicks % (Math.max(0, c.skipTicks) + 1) != 0) ci.cancel();
    }
}
