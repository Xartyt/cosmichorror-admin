package com.cosmichorror.admin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class AdminScreen extends Screen {

    public AdminScreen() {
        super(Text.literal("§4§lCosmicHorror §7- §fYönetici Paneli"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - 65;
        int btnWidth = 220;
        int btnHeight = 20;
        int gap = 25;

        this.addDrawableChild(ButtonWidget.builder(getLabel("Fullbright (Gece Görüşü)", AdminState.fullbright), button -> {
            AdminState.fullbright = !AdminState.fullbright;
            button.setMessage(getLabel("Fullbright (Gece Görüşü)", AdminState.fullbright));
        }).dimensions(centerX - btnWidth / 2, startY, btnWidth, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(getLabel("Sinema Şeritleri", AdminState.letterbox), button -> {
            AdminState.letterbox = !AdminState.letterbox;
            button.setMessage(getLabel("Sinema Şeritleri", AdminState.letterbox));
        }).dimensions(centerX - btnWidth / 2, startY + gap, btnWidth, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(getLabel("Kısıtlı FOV (63)", AdminState.fovLock), button -> {
            AdminState.fovLock = !AdminState.fovLock;
            button.setMessage(getLabel("Kısıtlı FOV (63)", AdminState.fovLock));
        }).dimensions(centerX - btnWidth / 2, startY + gap * 2, btnWidth, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(getLabel("F3 / Esc Bozulmaları", AdminState.uiGlitches), button -> {
            AdminState.uiGlitches = !AdminState.uiGlitches;
            button.setMessage(getLabel("F3 / Esc Bozulmaları", AdminState.uiGlitches));
        }).dimensions(centerX - btnWidth / 2, startY + gap * 3, btnWidth, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(getLabel("Siyah-Beyaz Atmosfer", AdminState.grayscale), button -> {
            AdminState.grayscale = !AdminState.grayscale;
            button.setMessage(getLabel("Siyah-Beyaz Atmosfer", AdminState.grayscale));
        }).dimensions(centerX - btnWidth / 2, startY + gap * 4, btnWidth, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("§7Kapat"), button -> this.close())
                .dimensions(centerX - 60, startY + gap * 5 + 8, 120, btnHeight).build());
    }

    private Text getLabel(String name, boolean active) {
        return Text.literal(name + ": " + (active ? "§aAÇIK" : "§cKAPALI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 90, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
