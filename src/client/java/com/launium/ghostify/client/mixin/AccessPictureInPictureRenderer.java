package com.launium.ghostify.client.mixin;

import com.mojang.renderpearl.api.textures.GpuTextureView;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(PictureInPictureRenderer.class)
public interface AccessPictureInPictureRenderer {
    @Accessor("textureView")
    GpuTextureView getTextureView();

    @Accessor("depthTextureView")
    GpuTextureView getDepthTextureView();
}
