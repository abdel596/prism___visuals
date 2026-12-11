package com.abdel.prism.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class StatsHudRenderer {
    public static int hudX = 8;
    public static int hudY = 8;

    public static void render(DrawContext context, boolean enabled) {
        if (!enabled) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) return;

        int fps = client.getCurrentFps();
        String text = "PRISM | " + fps + " FPS";
        int w = client.textRenderer.getWidth(text) + 12;
        int h = 18;

        context.fill(hudX, hudY, hudX + w, hudY + h, 0xCC14101F);
        context.fill(hudX, hudY, hudX + 2, hudY + h, 0xFF7C4DFF);
        context.drawTextWithShadow(client.textRenderer, text, hudX + 6, hudY + 5, 0xFFF5F2FF);
    }
}
