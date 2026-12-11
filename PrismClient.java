package com.abdel.prism;

import com.abdel.prism.config.ModuleManager;
import com.abdel.prism.gui.PrismMenuScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class PrismClient implements ClientModInitializer {
    private static ModuleManager moduleManager;
    private static KeyBinding openMenuKey;

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();

        openMenuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.prismvisuals.menu",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                "category.prismvisuals.main"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openMenuKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new PrismMenuScreen());
                }
            }
        });
    }

    public static ModuleManager getModules() {
        return moduleManager;
    }
}
