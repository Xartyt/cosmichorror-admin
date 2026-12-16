package com.cosmichorror.admin.mixin;

import com.cosmichorror.admin.AdminState;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void onRenderHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        int width = context.getScaledWindowWidth();
        int height = context.getScaledWindowHeight();

        if (AdminState.letterbox) {
            int barHeight = Math.max(14, (int) (height * 0.06f));
            context.fill(0, 0, width, barHeight, 0xFF000000);
            context.fill(0, height - barHeight, width, height, 0xFF000000);
        }

        if (AdminState.grayscale) {
            context.fill(0, 0, width, height, 0x45121216);
        }
    }
}
