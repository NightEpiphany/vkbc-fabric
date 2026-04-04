package com.moigferdsrte.vkbc.init;

import com.moigferdsrte.vkbc.VkbcFabric;
import com.moigferdsrte.vkbc.item.JuiceBucketItem;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.material.Fluid;

import java.util.function.Supplier;

public final class VkbcItems {
    public static Item RED_GRAPE_JUICE_BUCKET;
    public static Item WHITE_GRAPE_JUICE_BUCKET;
    public static Item SAVANNA_RED_GRAPE_JUICE_BUCKET;
    public static Item SAVANNA_WHITE_GRAPE_JUICE_BUCKET;
    public static Item TAIGA_RED_GRAPE_JUICE_BUCKET;
    public static Item TAIGA_WHITE_GRAPE_JUICE_BUCKET;
    public static Item JUNGLE_RED_GRAPE_JUICE_BUCKET;
    public static Item JUNGLE_WHITE_GRAPE_JUICE_BUCKET;
    public static Item APPLE_JUICE_BUCKET;
    public static Item SUGAR_CANE_JUICE_BUCKET;
    public static Item CORN_JUICE_BUCKET;

    private VkbcItems() {
    }

    public static void register() {
        RED_GRAPE_JUICE_BUCKET = register("red_grape_juice_bucket", VkbcItems::kaleidoscopeGrapeJuice);
        WHITE_GRAPE_JUICE_BUCKET = register("white_grape_juice_bucket", () -> VkbcFluids.WHITE_GRAPE_JUICE);
        SAVANNA_RED_GRAPE_JUICE_BUCKET = register("savanna_red_grape_juice_bucket", () -> VkbcFluids.SAVANNA_RED_GRAPE_JUICE);
        SAVANNA_WHITE_GRAPE_JUICE_BUCKET = register("savanna_white_grape_juice_bucket", () -> VkbcFluids.SAVANNA_WHITE_GRAPE_JUICE);
        TAIGA_RED_GRAPE_JUICE_BUCKET = register("taiga_red_grape_juice_bucket", () -> VkbcFluids.TAIGA_RED_GRAPE_JUICE);
        TAIGA_WHITE_GRAPE_JUICE_BUCKET = register("taiga_white_grape_juice_bucket", () -> VkbcFluids.TAIGA_WHITE_GRAPE_JUICE);
        JUNGLE_RED_GRAPE_JUICE_BUCKET = register("jungle_red_grape_juice_bucket", () -> VkbcFluids.JUNGLE_RED_GRAPE_JUICE);
        JUNGLE_WHITE_GRAPE_JUICE_BUCKET = register("jungle_white_grape_juice_bucket", () -> VkbcFluids.JUNGLE_WHITE_GRAPE_JUICE);
        APPLE_JUICE_BUCKET = register("apple_juice_bucket", () -> VkbcFluids.APPLE_JUICE);
        SUGAR_CANE_JUICE_BUCKET = register("sugar_cane_bucket", () -> VkbcFluids.SUGAR_CANE_JUICE);
        CORN_JUICE_BUCKET = register("corn_bucket", () -> VkbcFluids.CORN_JUICE);
    }

    private static Item register(String id, Supplier<Fluid> fluid) {
        var register = Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(VkbcFabric.MOD_ID, id), new JuiceBucketItem(fluid));
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.FOOD_AND_DRINKS).register(entries -> entries.accept(register));
        return register;
    }

    private static Fluid kaleidoscopeGrapeJuice() {
        return BuiltInRegistries.FLUID.get(ResourceLocation.fromNamespaceAndPath("kaleidoscope_tavern", "grape_juice"));
    }
}
