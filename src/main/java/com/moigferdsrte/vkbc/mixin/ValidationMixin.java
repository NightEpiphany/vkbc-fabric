package com.moigferdsrte.vkbc.mixin;

import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.DrinkBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntity.class)
public abstract class ValidationMixin {
    @Inject(method = "isValidBlockState", at = @At("HEAD"), cancellable = true)
    public void isValidBlockState(BlockState blockState, CallbackInfoReturnable<Boolean> cir) {
        if (blockState.getBlock() instanceof DrinkBlock && BuiltInRegistries.BLOCK.getKey(blockState.getBlock()).getNamespace().equals("vkbc"))
            cir.setReturnValue(true);
    }
}
