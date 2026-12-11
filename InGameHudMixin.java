package com.abdel.prism.mixin;

import com.abdel.prism.PrismClient;
import com.abdel.prism.hud.StatsHudRenderer;
import com.abdel.prism.hud.TargetHudRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void prism$onRenderHud(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (PrismClient.getModules() == null) return;
        TargetHudRenderer.render(context, PrismClient.getModules().isEnabled("TargetHUD"), false);
        StatsHudRenderer.render(context, PrismClient.getModules().isEnabled("Stats HUD"));
    }
}
