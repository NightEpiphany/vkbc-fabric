package com.moigferdsrte.vkbc;

import com.moigferdsrte.vkbc.init.VkbcFluids;
import com.moigferdsrte.vkbc.init.VkbcItems;
import com.moigferdsrte.vkbc.wine.ExtraWineBlocksRegistry;
import com.moigferdsrte.vkbc.wine.ExtraWineItemsRegistry;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VkbcFabric implements ModInitializer {
	public static final String MOD_ID = "vkbc";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializing Vkbc Fabric");
		VkbcFluids.register();
		VkbcItems.register();
		ExtraWineBlocksRegistry.init();
		ExtraWineItemsRegistry.init();
	}
}
