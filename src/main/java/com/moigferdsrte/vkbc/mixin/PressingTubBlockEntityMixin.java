package com.moigferdsrte.vkbc.mixin;

import com.github.ysbbbbbb.kaleidoscopetavern.blockentity.brew.PressingTubBlockEntity;
import com.github.ysbbbbbb.kaleidoscopetavern.util.fluids.CustomFluidTank;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.material.Fluid;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

@Mixin(value = PressingTubBlockEntity.class, remap = false)
public abstract class PressingTubBlockEntityMixin {
    @Shadow
    @Final
    private CustomFluidTank fluid;

    @Unique
    private static final Map<ResourceLocation, ResourceLocation> VKBC$FLUID_TO_JUICE = new HashMap<>();

    static {
        VKBC$FLUID_TO_JUICE.put(ResourceLocation.fromNamespaceAndPath("kaleidoscope_tavern", "grape_juice"), ResourceLocation.fromNamespaceAndPath("vinery", "red_grapejuice"));
        VKBC$FLUID_TO_JUICE.put(ResourceLocation.fromNamespaceAndPath("vkbc", "white_grape_juice"), ResourceLocation.fromNamespaceAndPath("vinery", "white_grapejuice"));
        VKBC$FLUID_TO_JUICE.put(ResourceLocation.fromNamespaceAndPath("vkbc", "savanna_red_grape_juice"), ResourceLocation.fromNamespaceAndPath("vinery", "red_savanna_grapejuice"));
        VKBC$FLUID_TO_JUICE.put(ResourceLocation.fromNamespaceAndPath("vkbc", "savanna_white_grape_juice"), ResourceLocation.fromNamespaceAndPath("vinery", "white_savanna_grapejuice"));
        VKBC$FLUID_TO_JUICE.put(ResourceLocation.fromNamespaceAndPath("vkbc", "taiga_red_grape_juice"), ResourceLocation.fromNamespaceAndPath("vinery", "red_taiga_grapejuice"));
        VKBC$FLUID_TO_JUICE.put(ResourceLocation.fromNamespaceAndPath("vkbc", "taiga_white_grape_juice"), ResourceLocation.fromNamespaceAndPath("vinery", "white_taiga_grapejuice"));
        VKBC$FLUID_TO_JUICE.put(ResourceLocation.fromNamespaceAndPath("vkbc", "jungle_red_grape_juice"), ResourceLocation.fromNamespaceAndPath("vinery", "red_jungle_grapejuice"));
        VKBC$FLUID_TO_JUICE.put(ResourceLocation.fromNamespaceAndPath("vkbc", "jungle_white_grape_juice"), ResourceLocation.fromNamespaceAndPath("vinery", "white_jungle_grapejuice"));
    }

    @Inject(method = "getResult", at = @At("HEAD"), cancellable = true)
    private void vkbc$handleVineryBottle(LivingEntity target, ItemStack carriedStack, CallbackInfoReturnable<Boolean> cir) {
        if (carriedStack.isEmpty()) {
            return;
        }

        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(carriedStack.getItem());
        if (!"vinery".equals(itemId.getNamespace()) || !"wine_bottle".equals(itemId.getPath())) {
            return;
        }
        if (this.fluid.getFluidAmountMb() < 250) {
            return;
        }

        Fluid currentFluid = this.fluid.getFluid();
        ResourceLocation fluidId = BuiltInRegistries.FLUID.getKey(currentFluid);
        ResourceLocation juiceId = VKBC$FLUID_TO_JUICE.get(fluidId);
        if (juiceId == null) {
            return;
        }

        Item juiceItem = BuiltInRegistries.ITEM.get(juiceId);
        if (juiceItem == BuiltInRegistries.ITEM.get(BuiltInRegistries.ITEM.getDefaultKey())) {
            return;
        }

        if (!target.level().isClientSide) {
            this.fluid.drain(250, CustomFluidTank.FluidAction.EXECUTE);
            ItemStack resultStack = new ItemStack(juiceItem);
            if (target instanceof Player player) {
                if (!player.getAbilities().instabuild) {
                    carriedStack.shrink(1);
                }
                if (!player.getInventory().add(resultStack)) {
                    player.drop(resultStack, false);
                }
            } else {
                carriedStack.shrink(1);
            }
            target.level().playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 1.0F, 1.0F);
        }
        cir.setReturnValue(true);
    }
}
