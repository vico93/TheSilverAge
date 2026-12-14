package com.phantomwing.thesilverage.neoforge.mixin;

import com.phantomwing.thesilverage.block.SilverOxidation;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior.DispenseResult;
import net.minecraft.core.dispenser.TransformBlockDispenseBehavior;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Transformer data cannot stop the dispenser's drop fallback based on the live oxidation setting. */
@Mixin(TransformBlockDispenseBehavior.class)
public abstract class TransformBlockDispenseBehaviorMixin {
    @Inject(method = "execute(Lnet/minecraft/core/dispenser/BlockSource;Lnet/minecraft/world/item/ItemStack;)Lnet/minecraft/core/dispenser/DispenseBehavior$DispenseResult;",
            at = @At("HEAD"), cancellable = true)
    private void thesilverage$waxSilver(BlockSource source, ItemStack stack, CallbackInfoReturnable<DispenseResult> cir) {
        DispenseResult result = SilverOxidation.dispenseHoneycomb((TransformBlockDispenseBehavior) (Object) this, source, stack);
        if (result != null) {
            cir.setReturnValue(result);
        }
    }
}
