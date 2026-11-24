package com.jacko.testmod;

import com.jacko.testmod.item.TMItems;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.TradeCost;
import net.minecraft.world.item.trading.VillagerTrade;

public class TMVillagerTrades {
    public static final ResourceKey<VillagerTrade> FARMER_1_EMERALD_STRAWBERRY = resourceKey("farmer/1/emerald_strawberry");
    public static final ResourceKey<VillagerTrade> FARMER_1_EMERALD_STRAWBERRY_SEEDS = resourceKey("farmer/1/emerald_strawberry_seeds");
    public static final ResourceKey<VillagerTrade> FARMER_2_EMERALD_ICE_ETHERROT = resourceKey("farmer/1/emerald_ice_etherrot");
    
    private static ResourceKey<VillagerTrade> resourceKey(final String name) {
        return ResourceKey.create(Registries.VILLAGER_TRADE, TMCommon.id(name));
    }

    public static void bootstrap(final BootstrapContext<VillagerTrade> context) {
        context.register(FARMER_1_EMERALD_STRAWBERRY, VillagerTrade.builder(
            new TradeCost(Items.EMERALD, 1),
            new ItemStackTemplate(TMItems.STRAWBERRY, 16),
            16, 2, 0.05F
        ).build());
        context.register(FARMER_1_EMERALD_STRAWBERRY_SEEDS, VillagerTrade.builder(
            new TradeCost(Items.EMERALD, 1),
            new ItemStackTemplate(TMItems.STRAWBERRY_SEEDS, 32),
            16, 2, 0.05F
        ).build());
        context.register(FARMER_2_EMERALD_ICE_ETHERROT, VillagerTrade.builder(
            new TradeCost(Items.EMERALD, 1),
            new ItemStackTemplate(TMItems.ICE_ETHERROT, 8),
            16, 4, 0.05F
        ).build());
    }
}
