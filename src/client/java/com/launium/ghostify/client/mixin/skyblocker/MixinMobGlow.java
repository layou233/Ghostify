package com.launium.ghostify.client.mixin.skyblocker;

import com.launium.ghostify.client.compat.SkyblockerCompat;
import com.launium.ghostify.client.config.ConfigManager;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import de.hysky.skyblocker.skyblock.entity.MobGlow;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(MobGlow.class)
public class MixinMobGlow {
    @ModifyReturnValue(method = "applyCustomGlow", at = @At("RETURN"))
    private static int ghostify$useVanillaOutline(int color, Entity entity, EntityRenderState state) {
        // Only opaque Skyblocker colors are negative. Leave vanilla glow and both control values alone.
        if (ConfigManager.PATCHES.OVERRULE_SKYBLOCKER_GLOW_DEPTH_TEST && color < 0 && !entity.isCurrentlyGlowing()) {
            state.outlineColor = color;
            if (state instanceof ArmorStandRenderState && state.isInvisible) {
                state.setData(SkyblockerCompat.HIDE_STAND_OUTLINE, true);
            }
            // Render Chest's REMOVE_GLOW stops later callbacks without submitting a second, depth-tested outline.
            return Integer.MAX_VALUE;
        }
        return color;
    }
}
