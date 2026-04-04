package com.moigferdsrte.vkbc;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.transfer.v1.client.fluid.FluidVariantRenderHandler;
import net.fabricmc.fabric.api.transfer.v1.client.fluid.FluidVariantRendering;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.material.Fluid;

import static com.moigferdsrte.vkbc.init.VkbcFluids.*;
import static com.moigferdsrte.vkbc.wine.ExtraWineBlocksRegistry.*;

@Environment(EnvType.CLIENT)
public class VkbcFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        registerGrapeJuiceRender(RED_GRAPE_JUICE, FLOWING_RED_GRAPE_JUICE, false);
        registerGrapeJuiceRender(WHITE_GRAPE_JUICE, FLOWING_WHITE_GRAPE_JUICE, true);
        registerGrapeJuiceRender(SAVANNA_RED_GRAPE_JUICE, FLOWING_SAVANNA_RED_GRAPE_JUICE, false);
        registerGrapeJuiceRender(SAVANNA_WHITE_GRAPE_JUICE, FLOWING_SAVANNA_WHITE_GRAPE_JUICE, true);
        registerGrapeJuiceRender(TAIGA_RED_GRAPE_JUICE, FLOWING_TAIGA_RED_GRAPE_JUICE, false);
        registerGrapeJuiceRender(TAIGA_WHITE_GRAPE_JUICE, FLOWING_TAIGA_WHITE_GRAPE_JUICE, true);
        registerGrapeJuiceRender(JUNGLE_RED_GRAPE_JUICE, FLOWING_JUNGLE_RED_GRAPE_JUICE, false);
        registerGrapeJuiceRender(JUNGLE_WHITE_GRAPE_JUICE, FLOWING_JUNGLE_WHITE_GRAPE_JUICE, true);
        registerAppleJuiceRender(APPLE_JUICE, FLOWING_APPLE_JUICE);
        registerCornJuiceRender(CORN_JUICE, FLOWING_CORN_JUICE);
        registerSugarCaneJuiceRender(SUGAR_CANE_JUICE, FLOWING_SUGAR_CANE_JUICE);

        BlockRenderLayerMap.INSTANCE.putBlocks(RenderType.cutout(),
                BACARDI_CARTA_BLANCA,
                BOMBAY_SAPPHIRE_GIN,
                JACK_DANIEL,
                SMIRNOFF_RED_VODKA,
                ABSOLUT_VODKA,
                PINA_COLADA,
                MAOTAI,
                SPIRYT_VODKA,
                SKYY_VODKA,
                JOHNNIE_WALKER,
                LAFITE_1982,
                ICE_TEA,
                STRONGBOW,
                KWAS_CHLEBOWY,
                DASSAI,
                BAMBOO_LEAF_GREEN_LIQUOR
        );
    }

    private static void registerAppleJuiceRender(Fluid still, Fluid flowing) {
        ResourceLocation stillId = ResourceLocation.fromNamespaceAndPath("vkbc", "block/apple_juice_still");
        ResourceLocation flowId =  ResourceLocation.fromNamespaceAndPath("vkbc", "block/apple_juice_flow");
        FluidRenderHandlerRegistry.INSTANCE.register(still, flowing, new SimpleFluidRenderHandler(stillId, flowId, stillId, -1));
        registration(still, stillId, flowId);
        registration(flowing, stillId, flowId);
    }

    private static void registerCornJuiceRender(Fluid still, Fluid flowing) {
        ResourceLocation stillId = ResourceLocation.fromNamespaceAndPath("vkbc", "block/corn_juice_still");
        ResourceLocation flowId =  ResourceLocation.fromNamespaceAndPath("vkbc", "block/corn_juice_flow");
        FluidRenderHandlerRegistry.INSTANCE.register(still, flowing, new SimpleFluidRenderHandler(stillId, flowId, stillId, -1));
        registration(still, stillId, flowId);
        registration(flowing, stillId, flowId);
    }

    private static void registerSugarCaneJuiceRender(Fluid still, Fluid flowing) {
        ResourceLocation stillId = ResourceLocation.fromNamespaceAndPath("vkbc", "block/sugar_cane_juice_still");
        ResourceLocation flowId =  ResourceLocation.fromNamespaceAndPath("vkbc", "block/sugar_cane_juice_flow");
        FluidRenderHandlerRegistry.INSTANCE.register(still, flowing, new SimpleFluidRenderHandler(stillId, flowId, stillId, -1));
        registration(still, stillId, flowId);
        registration(flowing, stillId, flowId);
    }

    private static void registerGrapeJuiceRender(Fluid still, Fluid flowing, boolean white) {
        ResourceLocation stillTexture = white ? ResourceLocation.fromNamespaceAndPath("vkbc", "block/white_grape_juice_still") : ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "block/grape_juice_still");
        ResourceLocation flowTexture = white ? ResourceLocation.fromNamespaceAndPath("vkbc", "block/white_grape_juice_flow") : ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "block/grape_juice_flow");
        FluidRenderHandlerRegistry.INSTANCE.register(still, flowing, new SimpleFluidRenderHandler(stillTexture, flowTexture, stillTexture, -1));
        registration(still, stillTexture, flowTexture);
        registration(flowing, stillTexture, flowTexture);
    }

    private static void registration(Fluid fluid, final ResourceLocation stillId, final ResourceLocation flowId) {
        FluidVariantRendering.register(fluid, new FluidVariantRenderHandler() {
            public TextureAtlasSprite[] getSprites(FluidVariant fluidVariant) {
                TextureAtlasSprite stillSprite = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(stillId);
                TextureAtlasSprite flowSprite = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(flowId);
                return new TextureAtlasSprite[]{stillSprite, flowSprite};
            }

            public int getColor(FluidVariant fluidVariant, BlockAndTintGetter view, BlockPos pos) {
                return -1;
            }
        });
    }
}
