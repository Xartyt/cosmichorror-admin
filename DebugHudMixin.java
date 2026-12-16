package com.cosmichorror.admin.mixin;

import com.cosmichorror.admin.AdminState;
import net.minecraft.client.gui.hud.DebugHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.Random;

@Mixin(DebugHud.class)
public class DebugHudMixin {
    private static final Random RANDOM = new Random();

    @Inject(method = "getLeftText", at = @At("RETURN"))
    private void onGetLeftText(CallbackInfoReturnable<List<String>> cir) {
        if (!AdminState.uiGlitches) return;
        List<String> lines = cir.getReturnValue();
        for (int i = 0; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.startsWith("XYZ:") || line.startsWith("Block:") || line.startsWith("Chunk:")) {
                lines.set(i, "§4XYZ: §k" + (100000 + RANDOM.nextInt(899999)) + " / ??? / " + (100000 + RANDOM.nextInt(899999)));
            }
        }
    }
}
