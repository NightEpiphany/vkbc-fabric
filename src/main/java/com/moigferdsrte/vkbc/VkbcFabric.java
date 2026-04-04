package com.moigferdsrte.vkbc;

import com.github.ysbbbbbb.kaleidoscopetavern.block.dispenser.BottleBlockDispenseBehavior;
import com.moigferdsrte.vkbc.init.VkbcFluids;
import com.moigferdsrte.vkbc.init.VkbcItems;
import com.moigferdsrte.vkbc.wine.ExtraWineBlocksRegistry;
import com.moigferdsrte.vkbc.wine.ExtraWineItemsRegistry;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.DispenserBlock;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.moigferdsrte.vkbc.wine.ExtraWineItemsRegistry.*;

public class VkbcFabric implements ModInitializer {
	public static final String MOD_ID = "vkbc";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static void dispenseRegister() {
		DispenserBlock.registerBehavior(BOMBAY_SAPPHIRE_GIN, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(JACK_DANIEL, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(SMIRNOFF_RED_VODKA, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(ABSOLUT_VODKA, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(PINA_COLADA, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(MAOTAI, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(BACARDI_CARTA_BLANCA, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(SPIRYT_VODKA, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(SKYY_VODKA, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(JOHNNIE_WALKER, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(LAFITE_1982, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(STRONGBOW, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(DASSAI, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(KWAS_CHLEBOWY, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(BAMBOO_LEAF_GREEN_LIQUOR, new BottleBlockDispenseBehavior());
		DispenserBlock.registerBehavior(ICE_TEA, new BottleBlockDispenseBehavior());
	}

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Vkbc Fabric");
		VkbcFluids.register();
		VkbcItems.register();
		ExtraWineBlocksRegistry.init();
		ExtraWineItemsRegistry.init();
		dispenseRegister();
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
				ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(MOD_ID, "liquor_main")),
				FabricItemGroup.builder()
				.title(Component.translatable("item_group.wines.name"))
				.icon(() -> BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(MOD_ID, "bombay_sapphire_gin")).getDefaultInstance())
				.displayItems((par, output) -> {
					output.accept(VkbcItems.RED_GRAPE_JUICE_BUCKET);
					output.accept(VkbcItems.WHITE_GRAPE_JUICE_BUCKET);
					output.accept(VkbcItems.SUGAR_CANE_JUICE_BUCKET);
					output.accept(VkbcItems.CORN_JUICE_BUCKET);
					output.accept(VkbcItems.APPLE_JUICE_BUCKET);
					output.accept(BOMBAY_SAPPHIRE_GIN);
					output.accept(JACK_DANIEL);
					output.accept(SMIRNOFF_RED_VODKA);
					output.accept(ABSOLUT_VODKA);
					output.accept(PINA_COLADA);
					output.accept(MAOTAI);
					output.accept(BACARDI_CARTA_BLANCA);
					output.accept(SPIRYT_VODKA);
					output.accept(SKYY_VODKA);
					output.accept(JOHNNIE_WALKER);
					output.accept(LAFITE_1982);
					output.accept(STRONGBOW);
					output.accept(DASSAI);
					output.accept(KWAS_CHLEBOWY);
					output.accept(BAMBOO_LEAF_GREEN_LIQUOR);
					output.accept(ICE_TEA);
				}).build());
	}
}
