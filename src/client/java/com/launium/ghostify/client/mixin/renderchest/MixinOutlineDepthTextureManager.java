package com.launium.ghostify.client.mixin.renderchest;

import com.launium.ghostify.client.compat.SkyblockerCompat;
import com.launium.ghostify.client.config.ConfigManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.GpuTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "net.azureaaron.renderchest.impl.OutlineDepthTextureManager", remap = false)
public class MixinOutlineDepthTextureManager {
    @Shadow private GpuTexture texture;

    @Inject(method = "update", at = @At(value = "INVOKE",
            target = "Lcom/mojang/renderpearl/api/commands/RenderPassDescriptor;builder(Ljava/util/function/Supplier;)Lcom/mojang/renderpearl/api/commands/RenderPassDescriptor$Builder;"),
            cancellable = true)
    private void ghostify$skipOutlineDepthBlit(CallbackInfo ci) {
        if (SkyblockerCompat.IS_EXISTS && ConfigManager.PATCHES.OVERRULE_SKYBLOCKER_GLOW_DEPTH_TEST) {
            // Keep Render Chest's resize logic, but start its outline pass at far depth (reversed Z).
            RenderSystem.getDevice().createCommandEncoder().clearDepthTexture(texture, 0.0);
            ci.cancel();
        }
    }
}
