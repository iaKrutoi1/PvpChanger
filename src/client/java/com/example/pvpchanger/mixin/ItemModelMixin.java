package com.example.pvpchanger.mixin;

import com.example.pvpchanger.TextureConfig;
import net.minecraft.client.renderer.entity.ItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemRenderer.class)
public class ItemModelMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void onRenderItem(CallbackInfo ci) {
        // Привязка выбранного скина из TextureConfig.SELECTED_SKINS
    }
}
