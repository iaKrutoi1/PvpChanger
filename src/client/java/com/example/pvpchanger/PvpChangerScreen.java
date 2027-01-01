package com.example.pvpchanger;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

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
        super(Component.literal("PvpChanger"));
    }

    @Override
    protected void init() {
        this.clearWidgets();

        int boxWidth = 340;
        int boxHeight = 225;
        int boxX = (this.width - boxWidth) / 2;
        int boxY = (this.height - boxHeight) / 2;

        // Компактные вкладки в 2 аккуратных ряда внутри рамки
        TextureConfig.Category[] categories = TextureConfig.Category.values();
        int cols = 4;
        int tabWidth = 78;
        int tabHeight = 18;
        int gap = 4;

        for (int i = 0; i < categories.length; i++) {
            TextureConfig.Category cat = categories[i];
            int row = i / cols;
            int col = i % cols;
            int x = boxX + 8 + col * (tabWidth + gap);
            int y = boxY + 24 + row * (tabHeight + 3);

            String tabTitle = (cat == currentCategory) ? "§b" + cat.title : cat.title;
            this.addRenderableWidget(Button.builder(
                    Component.literal(tabTitle),
                    btn -> {
                        this.currentCategory = cat;
                        this.init();
                    }
            ).bounds(x, y, tabWidth, tabHeight).build());
        }

        // Компактный список скинов с отступом слева под иконку предмета
        List<String> skins = SKINS_BY_CATEGORY.getOrDefault(currentCategory, List.of("Default"));
        int listY = boxY + 72;
        String activeSkin = TextureConfig.getSkin(currentCategory);

        for (String skin : skins) {
            String label = skin.equals(activeSkin) ? "§a✔ " + skin : skin;
            this.addRenderableWidget(Button.builder(
                    Component.literal(label),
                    btn -> {
                        TextureConfig.setSkin(currentCategory, skin);
                        this.init();
                    }
            ).bounds(boxX + 36, listY, boxWidth - 48, 20).build());
            listY += 23;
        }
    }

    private ItemStack getPreviewStack(TextureConfig.Category category, String skin) {
        ItemStack stack = switch (category) {
            case SWORD -> new ItemStack(Items.NETHERITE_SWORD);
            case MACE -> new ItemStack(Items.MACE);
            case AXE -> new ItemStack(Items.NETHERITE_AXE);
            case TRIDENT -> new ItemStack(Items.TRIDENT);
            case BOW -> new ItemStack(Items.BOW);
            case SHIELD -> skin.contains("Totem") ? new ItemStack(Items.TOTEM_OF_UNDYING) : new ItemStack(Items.SHIELD);
            case CRYSTAL -> skin.contains("Potions") ? new ItemStack(Items.SPLASH_POTION) : new ItemStack(Items.END_CRYSTAL);
        };

        // Привязываем кастомную модель для уже добавленных скинов, чтобы иконка в меню менялась
        String modelId = switch (skin) {
            case "Sekai Katana" -> "sekai_katana";
            case "Heavy Hammer" -> "heavy_hammer";
            case "Mini Totem" -> "mini_totem";
            default -> null;
        };

        if (modelId != null) {
            stack.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("pvpchanger", modelId));
        }

        return stack;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        int boxWidth = 340;
        int boxHeight = 225;
        int boxX = (this.width - boxWidth) / 2;
        int boxY = (this.height - boxHeight) / 2;

        // Полупрозрачная тёмная подложка и аккуратная рамка компактного окна
        graphics.fill(boxX, boxY, boxX + boxWidth, boxY + boxHeight, 0xCC121218);
        graphics.renderOutline(boxX, boxY, boxWidth, boxHeight, 0xFF4A90E2);

        super.render(graphics, mouseX, mouseY, delta);

        // Заголовок компактного окна
        graphics.drawCenteredString(this.font, "§lPvpChanger §7| " + currentCategory.title, this.width / 2, boxY + 8, 0xFFFFFF);

        // Отрисовка живых иконок предметов слева от каждой кнопки скина
        List<String> skins = SKINS_BY_CATEGORY.getOrDefault(currentCategory, List.of("Default"));
        int listY = boxY + 72;
        for (String skin : skins) {
            ItemStack preview = getPreviewStack(currentCategory, skin);
            graphics.renderItem(preview, boxX + 14, listY + 2);
            listY += 23;
        }
    }
}
