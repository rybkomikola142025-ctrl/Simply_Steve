package com.clearview.mod.mixin;

import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Idea: OptiFine by sp614x (option to turn rain and snow off). Written from scratch. */
@Mixin(GameRenderer.class)
public abstract class MixinGameRenderer {
    @Inject(method = "renderWeather", at = @At("HEAD"), cancellable = true)
    private void clearviewNoWeather(float delta, CallbackInfo ci) {
        if (ClearViewConfig.INSTANCE.noWeather) ci.cancel();
    }
}
