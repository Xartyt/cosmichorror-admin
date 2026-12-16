package com.cosmichorror.admin.mixin;

import com.cosmichorror.admin.AdminState;
import net.minecraft.client.option.SimpleOption;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SimpleOption.class)
public class SimpleOptionMixin<T> {

    @Shadow T value;

    @Inject(method = "setValue", at = @At("HEAD"), cancellable = true)
    private void onSetValue(T newValue, CallbackInfo ci) {
        if (AdminState.fullbright && newValue instanceof Double d && d >= 10.0) {
            this.value = newValue;
            ci.cancel();
        }
    }
}
