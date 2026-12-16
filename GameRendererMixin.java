package com.cosmichorror.admin.mixin;

import com.cosmichorror.admin.AdminState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GameRenderer.class)
public class GameRendererMixin {

    @Shadow @Final private MinecraftClient client;

    @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
    private void onGetFov(Camera camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Float> cir) {
        if (AdminState.fovLock) {
            cir.setReturnValue(63.0f);
        }
    }

    @Inject(method = "render", at = @At("HEAD"))
    private void onRenderTick(CallbackInfo ci) {
        if (this.client != null && this.client.options != null) {
            SimpleOption<Double> gamma = this.client.options.getGamma();
            if (AdminState.fullbright && gamma.getValue() < 16.0) {
                gamma.setValue(16.0);
            } else if (!AdminState.fullbright && gamma.getValue() > 1.0) {
                gamma.setValue(1.0);
            }
        }
    }
}
