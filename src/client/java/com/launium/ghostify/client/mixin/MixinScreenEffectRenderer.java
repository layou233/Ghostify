package com.launium.ghostify.client.mixin;

import com.launium.ghostify.client.config.ConfigManager;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.ScreenEffectRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ScreenEffectRenderer.class)
public class MixinScreenEffectRenderer {
    @WrapWithCondition(
            method = "submit",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/renderer/ScreenEffectRenderer;submitBlockSprite(Lnet/minecraft/resources/Identifier;FFFFLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;I)V")
    )
    private static boolean ghostify$removeSuffocationScreen(Identifier texture, float u0, float u1, float v0, float v1, PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int color) {
        return !ConfigManager.PATCHES.REMOVE_SUFFOCATION_SCREEN;
    }
}
