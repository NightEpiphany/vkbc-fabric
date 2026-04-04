package com.moigferdsrte.vkbc.init;

import com.moigferdsrte.vkbc.VkbcFabric;
import com.moigferdsrte.vkbc.fluid.VkbcFlowingFluid;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;

public final class VkbcFluids {
    public static Fluid RED_GRAPE_JUICE ;
    public static Fluid FLOWING_RED_GRAPE_JUICE;
    public static Fluid WHITE_GRAPE_JUICE;
    public static Fluid FLOWING_WHITE_GRAPE_JUICE;
    public static Fluid SAVANNA_RED_GRAPE_JUICE;
    public static Fluid FLOWING_SAVANNA_RED_GRAPE_JUICE;
    public static Fluid SAVANNA_WHITE_GRAPE_JUICE;
    public static Fluid FLOWING_SAVANNA_WHITE_GRAPE_JUICE;
    public static Fluid TAIGA_RED_GRAPE_JUICE;
    public static Fluid FLOWING_TAIGA_RED_GRAPE_JUICE;
    public static Fluid TAIGA_WHITE_GRAPE_JUICE;
    public static Fluid FLOWING_TAIGA_WHITE_GRAPE_JUICE;
    public static Fluid JUNGLE_RED_GRAPE_JUICE;
    public static Fluid FLOWING_JUNGLE_RED_GRAPE_JUICE;
    public static Fluid JUNGLE_WHITE_GRAPE_JUICE;
    public static Fluid FLOWING_JUNGLE_WHITE_GRAPE_JUICE;
    public static Fluid APPLE_JUICE;
    public static Fluid FLOWING_APPLE_JUICE;
    public static Fluid SUGAR_CANE_JUICE;
    public static Fluid FLOWING_SUGAR_CANE_JUICE;
    public static Fluid CORN_JUICE;
    public static Fluid FLOWING_CORN_JUICE;

    private VkbcFluids() {
    }

    public static void register() {

    }

    static  {
        RED_GRAPE_JUICE = register("red_grape_juice", new VkbcFlowingFluid.Source(() -> RED_GRAPE_JUICE, () -> FLOWING_RED_GRAPE_JUICE, () -> VkbcItems.RED_GRAPE_JUICE_BUCKET));
        FLOWING_RED_GRAPE_JUICE = register("flowing_red_grape_juice", new VkbcFlowingFluid.Flowing(() -> RED_GRAPE_JUICE, () -> FLOWING_RED_GRAPE_JUICE, () -> VkbcItems.RED_GRAPE_JUICE_BUCKET));
        WHITE_GRAPE_JUICE = register("white_grape_juice", new VkbcFlowingFluid.Source(() -> WHITE_GRAPE_JUICE, () -> FLOWING_WHITE_GRAPE_JUICE, () -> VkbcItems.WHITE_GRAPE_JUICE_BUCKET));
        FLOWING_WHITE_GRAPE_JUICE = register("flowing_white_grape_juice", new VkbcFlowingFluid.Flowing(() -> WHITE_GRAPE_JUICE, () -> FLOWING_WHITE_GRAPE_JUICE, () -> VkbcItems.WHITE_GRAPE_JUICE_BUCKET));
        SAVANNA_RED_GRAPE_JUICE = register("savanna_red_grape_juice", new VkbcFlowingFluid.Source(() -> SAVANNA_RED_GRAPE_JUICE, () -> FLOWING_SAVANNA_RED_GRAPE_JUICE, () -> VkbcItems.SAVANNA_RED_GRAPE_JUICE_BUCKET));
        FLOWING_SAVANNA_RED_GRAPE_JUICE = register("flowing_savanna_red_grape_juice", new VkbcFlowingFluid.Flowing(() -> SAVANNA_RED_GRAPE_JUICE, () -> FLOWING_SAVANNA_RED_GRAPE_JUICE, () -> VkbcItems.SAVANNA_RED_GRAPE_JUICE_BUCKET));
        SAVANNA_WHITE_GRAPE_JUICE = register("savanna_white_grape_juice", new VkbcFlowingFluid.Source(() -> SAVANNA_WHITE_GRAPE_JUICE, () -> FLOWING_SAVANNA_WHITE_GRAPE_JUICE, () -> VkbcItems.SAVANNA_WHITE_GRAPE_JUICE_BUCKET));
        FLOWING_SAVANNA_WHITE_GRAPE_JUICE = register("flowing_savanna_white_grape_juice", new VkbcFlowingFluid.Flowing(() -> SAVANNA_WHITE_GRAPE_JUICE, () -> FLOWING_SAVANNA_WHITE_GRAPE_JUICE, () -> VkbcItems.SAVANNA_WHITE_GRAPE_JUICE_BUCKET));
        TAIGA_RED_GRAPE_JUICE = register("taiga_red_grape_juice", new VkbcFlowingFluid.Source(() -> TAIGA_RED_GRAPE_JUICE, () -> FLOWING_TAIGA_RED_GRAPE_JUICE, () -> VkbcItems.TAIGA_RED_GRAPE_JUICE_BUCKET));
        FLOWING_TAIGA_RED_GRAPE_JUICE = register("flowing_taiga_red_grape_juice", new VkbcFlowingFluid.Flowing(() -> TAIGA_RED_GRAPE_JUICE, () -> FLOWING_TAIGA_RED_GRAPE_JUICE, () -> VkbcItems.TAIGA_RED_GRAPE_JUICE_BUCKET));
        TAIGA_WHITE_GRAPE_JUICE = register("taiga_white_grape_juice", new VkbcFlowingFluid.Source(() -> TAIGA_WHITE_GRAPE_JUICE, () -> FLOWING_TAIGA_WHITE_GRAPE_JUICE, () -> VkbcItems.TAIGA_WHITE_GRAPE_JUICE_BUCKET));
        FLOWING_TAIGA_WHITE_GRAPE_JUICE = register("flowing_taiga_white_grape_juice", new VkbcFlowingFluid.Flowing(() -> TAIGA_WHITE_GRAPE_JUICE, () -> FLOWING_TAIGA_WHITE_GRAPE_JUICE, () -> VkbcItems.TAIGA_WHITE_GRAPE_JUICE_BUCKET));
        JUNGLE_RED_GRAPE_JUICE = register("jungle_red_grape_juice", new VkbcFlowingFluid.Source(() -> JUNGLE_RED_GRAPE_JUICE, () -> FLOWING_JUNGLE_RED_GRAPE_JUICE, () -> VkbcItems.JUNGLE_RED_GRAPE_JUICE_BUCKET));
        FLOWING_JUNGLE_RED_GRAPE_JUICE = register("flowing_jungle_red_grape_juice", new VkbcFlowingFluid.Flowing(() -> JUNGLE_RED_GRAPE_JUICE, () -> FLOWING_JUNGLE_RED_GRAPE_JUICE, () -> VkbcItems.JUNGLE_RED_GRAPE_JUICE_BUCKET));
        JUNGLE_WHITE_GRAPE_JUICE = register("jungle_white_grape_juice", new VkbcFlowingFluid.Source(() -> JUNGLE_WHITE_GRAPE_JUICE, () -> FLOWING_JUNGLE_WHITE_GRAPE_JUICE, () -> VkbcItems.JUNGLE_WHITE_GRAPE_JUICE_BUCKET));
        FLOWING_JUNGLE_WHITE_GRAPE_JUICE = register("flowing_jungle_white_grape_juice", new VkbcFlowingFluid.Flowing(() -> JUNGLE_WHITE_GRAPE_JUICE, () -> FLOWING_JUNGLE_WHITE_GRAPE_JUICE, () -> VkbcItems.JUNGLE_WHITE_GRAPE_JUICE_BUCKET));
        APPLE_JUICE = register("apple_juice", new VkbcFlowingFluid.Source(() -> APPLE_JUICE, () -> FLOWING_APPLE_JUICE, () -> VkbcItems.APPLE_JUICE_BUCKET));
        FLOWING_APPLE_JUICE = register("flowing_apple_juice", new VkbcFlowingFluid.Flowing(() -> APPLE_JUICE, () -> FLOWING_APPLE_JUICE, () -> VkbcItems.APPLE_JUICE_BUCKET));
        SUGAR_CANE_JUICE = register("sugar_cane_juice", new VkbcFlowingFluid.Source(() -> SUGAR_CANE_JUICE, () -> FLOWING_SUGAR_CANE_JUICE, () -> VkbcItems.SUGAR_CANE_JUICE_BUCKET));
        FLOWING_SUGAR_CANE_JUICE = register("flowing_sugar_cane_juice", new VkbcFlowingFluid.Flowing(() -> SUGAR_CANE_JUICE, () -> FLOWING_SUGAR_CANE_JUICE, () -> VkbcItems.SUGAR_CANE_JUICE_BUCKET));
        CORN_JUICE = register("corn_juice", new VkbcFlowingFluid.Source(() -> CORN_JUICE, () -> FLOWING_CORN_JUICE, () -> VkbcItems.CORN_JUICE_BUCKET));
        FLOWING_CORN_JUICE = register("flowing_corn_juice", new VkbcFlowingFluid.Flowing(() -> CORN_JUICE, () -> FLOWING_CORN_JUICE, () -> VkbcItems.CORN_JUICE_BUCKET));
    }

    private static Fluid register(String id, Fluid fluid) {
        return Registry.register(BuiltInRegistries.FLUID, ResourceLocation.fromNamespaceAndPath(VkbcFabric.MOD_ID, id), fluid);
    }
}
