package com.launium.ghostify.client.mixin.skyblocker;

import com.launium.ghostify.client.compat.SkyblockerCompat;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ArmorStandRenderer.class)
public class MixinArmorStandRenderer {
    // Vanilla skips the invisible marker's body while still rendering its equipment layers.
    @ModifyExpressionValue(method = "getRenderType", at = @At(value = "FIELD",
            target = "Lnet/minecraft/client/renderer/entity/state/ArmorStandRenderState;isMarker:Z"))
    private boolean ghostify$hideStandOutline(boolean marker, ArmorStandRenderState state) {
        return marker || state.getDataOrDefault(SkyblockerCompat.HIDE_STAND_OUTLINE, false);
    }
}
