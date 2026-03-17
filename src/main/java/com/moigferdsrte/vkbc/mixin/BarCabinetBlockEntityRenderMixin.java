package com.moigferdsrte.vkbc.mixin;

import com.github.ysbbbbbb.kaleidoscopetavern.client.render.block.BarCabinetBlockEntityRender;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = BarCabinetBlockEntityRender.class, remap = false)
public abstract class BarCabinetBlockEntityRenderMixin {
    @Redirect(method = "render*", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;defaultBlockState()Lnet/minecraft/world/level/block/state/BlockState;"))
    private BlockState vkbc$modifyVineryBlockState(Block block) {
        BlockState state = block.defaultBlockState();
        ResourceLocation blockId = BuiltInRegistries.BLOCK.getKey(block);
        if (!"vinery".equals(blockId.getNamespace())) {
            return state;
        }
        for (Property<?> property : state.getProperties()) {
            if ("fake_model".equals(property.getName())) {
                return vkbc$setFakeModelToFalse(state, property);
            }
        }
        return state;
    }

    @Unique
    @SuppressWarnings("unchecked")
    private <T extends Comparable<T>> BlockState vkbc$setFakeModelToFalse(BlockState state, Property<T> property) {
        if (property.getValueClass() == Boolean.class) {
            return state.setValue((Property<Boolean>) property, false);
        }
        return state;
    }
}
