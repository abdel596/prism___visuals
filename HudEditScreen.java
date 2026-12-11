package com.abdel.prism.gui;

import com.abdel.prism.hud.StatsHudRenderer;
import com.abdel.prism.hud.TargetHudRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class HudEditScreen extends Screen {
    private boolean draggingTarget = false;
    private boolean draggingStats = false;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;

    public HudEditScreen() {
        super(Text.literal("HUD Editor"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x800B0812);
        context.drawCenteredTextWithShadow(
                this.textRenderer,
                "Перетаскивай элементы HUD мышкой (ESC — сохранить и выйти)",
                this.width / 2,
                14,
                0xFFEAE4FF
        );

        TargetHudRenderer.render(context, true, true);
        StatsHudRenderer.render(context, true);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            if (mouseX >= TargetHudRenderer.hudX && mouseX <= TargetHudRenderer.hudX + TargetHudRenderer.WIDTH
                    && mouseY >= TargetHudRenderer.hudY && mouseY <= TargetHudRenderer.hudY + TargetHudRenderer.HEIGHT) {
                draggingTarget = true;
                dragOffsetX = (int) mouseX - TargetHudRenderer.hudX;
                dragOffsetY = (int) mouseY - TargetHudRenderer.hudY;
                return true;
            }

            if (mouseX >= StatsHudRenderer.hudX && mouseX <= StatsHudRenderer.hudX + 110
                    && mouseY >= StatsHudRenderer.hudY && mouseY <= StatsHudRenderer.hudY + 18) {
                draggingStats = true;
                dragOffsetX = (int) mouseX - StatsHudRenderer.hudX;
                dragOffsetY = (int) mouseY - StatsHudRenderer.hudY;
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (draggingTarget) {
            TargetHudRenderer.hudX = (int) mouseX - dragOffsetX;
            TargetHudRenderer.hudY = (int) mouseY - dragOffsetY;
            return true;
        }
        if (draggingStats) {
            StatsHudRenderer.hudX = (int) mouseX - dragOffsetX;
            StatsHudRenderer.hudY = (int) mouseY - dragOffsetY;
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        draggingTarget = false;
        draggingStats = false;
        return super.mouseReleased(mouseX, mouseY, button);
    }
}
