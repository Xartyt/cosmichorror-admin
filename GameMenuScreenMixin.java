package com.cosmichorror.admin.mixin;

import com.cosmichorror.admin.AdminState;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(GameMenuScreen.class)
public abstract class GameMenuScreenMixin extends Screen {
    private static final Random RANDOM = new Random();

    protected GameMenuScreenMixin(Text title) {
        super(title);
    }

    @Inject(method = "init", at = @At("TAIL"))
    private void onInit(CallbackInfo ci) {
        if (!AdminState.uiGlitches) return;
        if (RANDOM.nextFloat() < 0.45f) {
            this.children().forEach(child -> {
                if (child instanceof ButtonWidget btn) {
                    String msg = btn.getMessage().getString();
                    if (msg.contains("Disconnect") || msg.contains("Bağlantıyı Kes") || msg.contains("Save and Quit") || msg.contains("Kaydet ve Çık")) {
                        btn.setMessage(Text.literal("§4§lKaçamazsın..."));
                    }
                }
            });
        }
    }
}
