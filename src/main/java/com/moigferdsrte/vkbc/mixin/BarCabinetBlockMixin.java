package com.moigferdsrte.vkbc.mixin;

import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.BarCabinetBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.block.brew.BottleBlock;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModBlocks;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.satisfy.vinery.core.item.DrinkBlockItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.lang.reflect.Field;

@Mixin(value = BarCabinetBlock.class, remap = false)
public abstract class BarCabinetBlockMixin {
    @Unique
    private static final TagKey<Item> VKBC$BOTTLES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("kaleidoscope_tavern", "bottles"));

    @Inject(method = "getBottleBlock", at = @At("HEAD"), cancellable = true)
    private void vkbc$getVineryBottleBlock(ItemStack stack, CallbackInfoReturnable<BottleBlock> cir) {
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(stack.getItem());
        if (!"vinery".equals(itemId.getNamespace())) {
            return;
        }

        boolean isDrinkItem = stack.getItem() instanceof DrinkBlockItem;
        if (!isDrinkItem) {
            String className = stack.getItem().getClass().getName();
            isDrinkItem = className.contains("DrinkBlockItem") || className.contains("WineBottleItem");
        }
        if (!isDrinkItem && !stack.is(VKBC$BOTTLES)) {
            return;
        }

        try {
            DrinkBlockItem.BottleSize size = null;
            if (stack.getItem() instanceof DrinkBlockItem drinkItem) {
                size = ((DrinkBlockItemAccessor) drinkItem).vkbc$getBottleSize();
            } else {
                try {
                    Field field = stack.getItem().getClass().getDeclaredField("bottleSize");
                    field.setAccessible(true);
                    size = (DrinkBlockItem.BottleSize) field.get(stack.getItem());
                } catch (ReflectiveOperationException ignored) {
                }
            }

            if (size == DrinkBlockItem.BottleSize.BIG) {
                cir.setReturnValue((BottleBlock) ModBlocks.BRANDY);
                return;
            }
        } catch (Exception ignored) {
        }

        cir.setReturnValue((BottleBlock) ModBlocks.EMPTY_BOTTLE);
    }
}
