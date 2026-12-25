package com.launium.ghostify.client.mixin;

import com.launium.ghostify.client.feature.experimentation.AbstractExperimentSolver;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.util.Util;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;

@SuppressWarnings("unchecked")
@Mixin(AbstractContainerScreen.class)
public class MixinAbstractContainerScreen {
    @WrapMethod(method = "slotClicked(Lnet/minecraft/world/inventory/Slot;IILnet/minecraft/world/inventory/ContainerInput;)V")
    private void ghostify$hijackSlotClick(Slot slot, int slotId, int mouseButton, ContainerInput type, Operation<Void> original) {
        if (slot != null && slot.index == 49 && AbstractExperimentSolver.ACTIVE_SOLVER != null) {
            if (Util.getMillis() - AbstractExperimentSolver.ACTIVE_SOLVER.startSolvingTimestamp < 300L) return;
            if (AbstractExperimentSolver.ACTIVE_SOLVER.willRedirectClick()) {
                slotId = AbstractExperimentSolver.ACTIVE_SOLVER.redirectedSlot();
                slot = ((AbstractContainerScreen<ChestMenu>) (Object) this).getMenu().getSlot(slotId);
                // use middle-click
                mouseButton = InputConstants.MOUSE_BUTTON_MIDDLE;
                type = ContainerInput.CLONE;
            } else {
                return;
            }
        }
        original.call(slot, slotId, mouseButton, type);
    }
}
