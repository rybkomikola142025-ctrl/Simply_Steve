package com.clearview.mod.mixin;

import com.clearview.mod.config.ClearViewConfig;
import net.minecraft.client.texture.SpriteAtlasTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Idea: OptiFine by sp614x (option to turn animations off). Written from scratch. */
@Mixin(SpriteAtlasTexture.class)
public abstract class MixinSpriteAtlasTexture {
    @Inject(method = "tickAnimatedSprites", at = @At("HEAD"), cancellable = true)
    private void clearviewNoAnimations(CallbackInfo ci) {
        if (ClearViewConfig.INSTANCE.noAnimations) ci.cancel();
    }
}
