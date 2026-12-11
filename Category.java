package com.abdel.prism.config;

public enum Category {
    VISUALS("Visuals"),
    HUD("HUD"),
    UTILITIES("Utilities");

    private final String label;

    Category(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
