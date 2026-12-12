package com.jacko.testmod.datagen;

import com.jacko.testmod.TMVillagerTrades;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator.Pack;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;

public class TMData implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(TMLangENProvider::new);
		pack.addProvider(TMModelProvider::new);
		pack.addProvider(TMBlockLoot::new);
		pack.addProvider(TMBlockItemTagsProvider::new);
		pack.addProvider(TMVillagerTradesTagsProvider::new);
		pack.addProvider(TMItemTagsProvider::new);
		pack.addProvider(TMRecipeProvider::new);
		pack.addProvider(TMVillagerTradesProvider::new);
	}

	@Override
	public void buildRegistry(RegistrySetBuilder registryBuilder) {
		registryBuilder.add(Registries.VILLAGER_TRADE, TMVillagerTrades::bootstrap);
	}
}
