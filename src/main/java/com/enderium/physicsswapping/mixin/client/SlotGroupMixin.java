package com.enderium.physicsswapping.mixin.client;

import com.enderium.physicsswapping.client.SavedInventory;
import com.enderium.physicsswapping.client.render.GuiRenderProcessor;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
//? if >=26.4 {
/*import net.minecraft.client.gui.GuiGraphicsExtractor;

import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import org.spongepowered.asm.mixin.Final;
import net.minecraft.client.gui.components.inventory.SlotGroup;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Mixin(SlotGroup.class)
public class SlotGroupMixin {

    @Shadow
    @Final
    private List<SlotWidget> slots;

    @Unique
    private final List<SlotWidget> sortedYSlots=new ArrayList<>();



    @WrapOperation(method = "extractWidgetRenderState", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/components/inventory/SlotWidget;extractRenderState(Lnet/minecraft/client/gui/GuiGraphicsExtractor;)V"))
    public void render(SlotWidget instance, GuiGraphicsExtractor extractor, Operation<Void> original){
        if (physicsSwapping$existAnimation(instance.slot())) {
            sortedYSlots.add(instance);
        }
        else original.call(instance,extractor);
    }

    @Inject(method = "extractWidgetRenderState", at = @At(value = "TAIL"))
    public void renderTop(GuiGraphicsExtractor graphics, CallbackInfo ci){
        sortAndRenderSlots(graphics);
    }

    @Unique
    private void sortAndRenderSlots(GuiGraphicsExtractor graphics){
        if (sortedYSlots.isEmpty()) return;
        sortedYSlots.sort(Comparator.comparingInt(AbstractWidget::getY));
        graphics.nextStratum();
        for (SlotWidget slot : sortedYSlots) {
            slot.extractRenderState(graphics);
        }
        sortedYSlots.clear();

    }

    @Unique
    private boolean physicsSwapping$existAnimation(Slot slot) {
        if (slot.getItem().isEmpty())return false;
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui.screen() instanceof CreativeModeInventoryScreen cScreen){
            if (cScreen.isInventoryOpen()){
                return GuiRenderProcessor.containSlot(slot.getContainerSlot());
            }
            LocalPlayer player = mc.player;
            if (player==null||slot.container!= player.getInventory())return false;
            int index = SavedInventory.findIndexPlayerInventory(slot);
            if (index==-1)return false;
            return GuiRenderProcessor.containSlot(index);
        }
        return GuiRenderProcessor.containSlot(slot.index);
    }

}
*///?} else {

@Mixin(net.minecraft.client.Minecraft.class)
public class SlotGroupMixin {

}
//?}

