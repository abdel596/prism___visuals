package com.abdel.prism.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public class TargetHudRenderer {
    public static int hudX = 8;
    public static int hudY = 175;
    public static final int WIDTH = 64;
    public static final int HEIGHT = 34;

    public static void render(DrawContext context, boolean enabled, boolean previewMode) {
        if (!enabled && !previewMode) return;

        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null) return;

        String name;
        int hp;

        LivingEntity target = findNearestTarget(client);
        if (target != null) {
            name = target.getName().getString();
            hp = Math.max(0, Math.round(target.getHealth()));
        } else if (previewMode) {
            name = "Target";
            hp = 20;
        } else {
            return;
        }

        context.fill(hudX, hudY, hudX + WIDTH, hudY + HEIGHT, 0xCC14101F);
        context.fill(hudX, hudY, hudX + 2, hudY + HEIGHT, 0xFF7C4DFF);

        context.drawTextWithShadow(client.textRenderer, name, hudX + 8, hudY + 6, 0xFFF5F2FF);
        context.drawTextWithShadow(client.textRenderer, hp + "hp", hudX + 8, hudY + 19, 0xFF8B6CFF);
    }

    private static LivingEntity findNearestTarget(MinecraftClient client) {
        PlayerEntity nearest = null;
        double bestDistSq = 36.0;

        for (PlayerEntity player : client.world.getPlayers()) {
            if (player == client.player || !player.isAlive()) continue;
            double d = client.player.squaredDistanceTo(player);
            if (d < bestDistSq) {
                bestDistSq = d;
                nearest = player;
            }
        }
        return nearest;
    }
}
