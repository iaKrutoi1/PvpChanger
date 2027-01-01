package com.example.pvpchanger.mixin;

import com.example.pvpchanger.TextureConfig;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemModelResolver.class)
public class ItemModelMixin {

    @ModifyVariable(
            method = "updateForTopItem",
            at = @At("HEAD"),
            argsOnly = true
    )
    private ItemStack replaceItemModel(ItemStack stack) {
        if (stack.isEmpty()) return stack;

        if (stack.is(Items.TOTEM_OF_UNDYING)) {
            String selected = TextureConfig.getSkin(TextureConfig.Category.SHIELD);
            if ("Mini Totem".equals(selected)) {
                ItemStack copy = stack.copy();
                copy.set(DataComponents.ITEM_MODEL, Identifier.fromNamespaceAndPath("pvpchanger", "mini_totem"));
                return copy;
            }
        }

        return stack;
    }
}
