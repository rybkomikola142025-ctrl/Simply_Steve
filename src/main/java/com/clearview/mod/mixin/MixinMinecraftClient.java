package com.clearview.mod.mixin;

import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public abstract class MixinMinecraftClient {
    @Inject(method = "getFramerateLimit", at = @At("RETURN"), cancellable = true)
    private void clearviewLimit(CallbackInfoReturnable<Integer> cir) {
        MinecraftClient self = (MinecraftClient) (Object) this;
        if (ClearViewConfig.INSTANCE.menuFpsLimit && self.world != null
                && (self.currentScreen != null || !self.isWindowFocused())) {
            cir.setReturnValue(Math.min(30, cir.getReturnValue()));
        }
    }
}
