package com.jacko.testmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jacko.testmod.block.TMBlocks;
import com.jacko.testmod.entity.TMEntities;
import com.jacko.testmod.item.TMItems;
import com.jacko.testmod.item.alchemy.TMPotions;
import com.jacko.testmod.sound.TMSounds;
import com.jacko.testmod.util.TMArmorEffects;

public class TMCommon implements ModInitializer {
	public static final String MOD_ID = "test-mod";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final String MODEL_DIR = "textures/entity/";

	@Override
	public void onInitialize() {
		TMItems.init();
		TMPotions.init();
		TMBlocks.init();
		TMCreativeModeTabs.init();
		TMComponents.init();
		TMArmorEffects.init();
		TMEntities.init();
		TMSounds.init();
		ItemComponentTooltipProviderRegistry.addAfter(DataComponents.DAMAGE, TMComponents.COUNT_CLICK);
		registerFlammableBlocks();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}

	public static Identifier getModelTexture(String name) {
		return id(MODEL_DIR + name);
	}

	private static void registerFlammableBlocks() {
		FlammableBlockRegistry.getDefaultInstance()
			.add(TMBlocks.SUGAR_CANE_BLOCK, 5, 5);
	}
}
