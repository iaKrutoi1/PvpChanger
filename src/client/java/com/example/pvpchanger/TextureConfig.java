package com.example.pvpchanger;

import java.util.HashMap;
import java.util.Map;

public class TextureConfig {
    public enum Category {
        SWORD("Мечи"),
        MACE("Булава"),
        AXE("Топоры"),
        TRIDENT("Трезубец"),
        BOW("Лук / Арбалет"),
        SHIELD("Щит / Тотем"),
        CRYSTAL("Кристаллы / Зелья");

        public final String title;
        Category(String title) { this.title = title; }
    }

    public static final Map<Category, String> SELECTED_SKINS = new HashMap<>();

    public static void load() {
        for (Category cat : Category.values()) {
            SELECTED_SKINS.putIfAbsent(cat, "Default");
        }
    }

    public static void setSkin(Category category, String skinName) {
        SELECTED_SKINS.put(category, skinName);
    }

    public static String getSkin(Category category) {
        return SELECTED_SKINS.getOrDefault(category, "Default");
    }
}
