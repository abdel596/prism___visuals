package com.abdel.prism.config;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private final List<Module> modules = new ArrayList<>();

    public ModuleManager() {
        // Visuals (сохранённое + новое со скриншота)
        add(new Module("Aspect Ratio", Category.VISUALS, false));
        add(new Module("China Hit", Category.VISUALS, true));
        add(new Module("Crosshair", Category.VISUALS, true));
        add(new Module("Custom Hand", Category.VISUALS, true));
        add(new Module("Full Bright", Category.VISUALS, false));
        add(new Module("Hit Color", Category.VISUALS, false));
        add(new Module("Hitbox Customizer", Category.VISUALS, false));
        add(new Module("Jump Circles", Category.VISUALS, false));
        add(new Module("Particles", Category.VISUALS, false));
        add(new Module("Render Tweaks", Category.VISUALS, false));
        add(new Module("Custom Sky", Category.VISUALS, false));
        add(new Module("Target ESP", Category.VISUALS, true));
        add(new Module("World FX", Category.VISUALS, false));
        add(new Module("Cosmetics", Category.VISUALS, false));

        // HUD
        add(new Module("TargetHUD", Category.HUD, true));
        add(new Module("Stats HUD", Category.HUD, true));
        add(new Module("Keystrokes", Category.HUD, false));
        add(new Module("ArrayList", Category.HUD, true));
        add(new Module("Notifications", Category.HUD, true));

        // Utilities (старые фичи + новые полезные утилиты)
        add(new Module("Zoom", Category.UTILITIES, true));
        add(new Module("HitSounds", Category.UTILITIES, true));
        add(new Module("Booster", Category.UTILITIES, false));
        add(new Module("TargetTracker", Category.UTILITIES, true));
        add(new Module("TpsMeter", Category.UTILITIES, true));
        add(new Module("Binds", Category.UTILITIES, true));
        add(new Module("AutoSprint", Category.UTILITIES, false));
        add(new Module("Freelook", Category.UTILITIES, false));
    }

    private void add(Module module) {
        modules.add(module);
    }

    public List<Module> getModules() {
        return modules;
    }

    public List<Module> getByCategory(Category category) {
        return modules.stream()
                .filter(m -> m.getCategory() == category)
                .toList();
    }

    public boolean isEnabled(String name) {
        return modules.stream()
                .filter(m -> m.getName().equalsIgnoreCase(name))
                .findFirst()
                .map(Module::isEnabled)
                .orElse(false);
    }
}
