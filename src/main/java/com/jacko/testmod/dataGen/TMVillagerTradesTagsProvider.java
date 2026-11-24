package com.jacko.testmod.dataGen;

import java.util.concurrent.CompletableFuture;

import com.jacko.testmod.TMVillagerTrades;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.VillagerTradeTags;
import net.minecraft.world.item.trading.VillagerTrade;

public class TMVillagerTradesTagsProvider extends FabricTagsProvider<VillagerTrade> {
    public TMVillagerTradesTagsProvider(
            FabricPackOutput output,
            CompletableFuture<Provider> registryLookupFuture
    ) {
        super(output, Registries.VILLAGER_TRADE, registryLookupFuture);
    }

    @Override
    protected void addTags(Provider registries) {
        builder(VillagerTradeTags.FARMER_LEVEL_1)
            .add(TMVillagerTrades.FARMER_1_EMERALD_STRAWBERRY)
            .add(TMVillagerTrades.FARMER_1_EMERALD_STRAWBERRY_SEEDS);
        builder(VillagerTradeTags.FARMER_LEVEL_2)
            .add(TMVillagerTrades.FARMER_2_EMERALD_ICE_ETHERROT);
    }
}
