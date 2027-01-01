package com.example.pvpchanger;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Map;

public class PvpChangerScreen extends Screen {
    private TextureConfig.Category currentCategory = TextureConfig.Category.SWORD;

    private static final Map<TextureConfig.Category, List<String>> SKINS_BY_CATEGORY = Map.of(
            TextureConfig.Category.SWORD, List.of("Default", "Sekai Katana", "Cyber Blade", "Ruby Sword", "Short PvP Sword"),
            TextureConfig.Category.MACE, List.of("Default", "Heavy Hammer", "Sekai Mace", "Thunder Core", "Crimson Crusher"),
            TextureConfig.Category.AXE, List.of("Default", "Battle Cleaver", "Sekai Axe", "Obsidian Edge"),
            TextureConfig.Category.TRIDENT, List.of("Default", "Poseidon Spear", "Plasma Lance"),
            TextureConfig.Category.BOW, List.of("Default", "Short Bow", "Neon Crossbow"),
            TextureConfig.Category.SHIELD, List.of("Default", "Low Shield", "Sekai Totem", "Mini Totem"),
            TextureConfig.Category.CRYSTAL, List.of("Default", "Star Crystal", "Clean Potions")
    );

    public PvpChangerScreen() {
        super(Component.literal("PvpChanger — Выбор текстур"));
    }

    @Override
    protected void init() {
        this.clearWidgets();

        int tabWidth = 95;
        int startX = (this.width - (TextureConfig.Category.values().length * (tabWidth + 4))) / 2;
        int tabY = 35;

        int index = 0;
        for (TextureConfig.Category cat : TextureConfig.Category.values()) {
            int x = startX + index * (tabWidth + 4);
            this.addRenderableWidget(Button.builder(
                    Component.literal(cat.title),
                    btn -> {
                        this.currentCategory = cat;
                        this.init();
                    }
            ).bounds(x, tabY, tabWidth, 20).build());
            index++;
        }

        List<String> skins = SKINS_BY_CATEGORY.getOrDefault(currentCategory, List.of("Default"));
        int listY = 75;
        String activeSkin = TextureConfig.getSkin(currentCategory);

        for (String skin : skins) {
            String label = skin.equals(activeSkin) ? "✔ " + skin : skin;
            this.addRenderableWidget(Button.builder(
                    Component.literal(label),
                    btn -> {
                        TextureConfig.setSkin(currentCategory, skin);
                        this.init();
                    }
            ).bounds(this.width / 2 - 100, listY, 200, 20).build());
            listY += 24;
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        this.renderBackground(graphics, mouseX, mouseY, delta);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 12, 0xFFFFFF);
        graphics.drawCenteredString(this.font, "Раздел: " + currentCategory.title, this.width / 2, 60, 0xAAAAAA);
        super.render(graphics, mouseX, mouseY, delta);
    }
}
