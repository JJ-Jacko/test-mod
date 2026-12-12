package com.jacko.testmod;

import com.jacko.testmod.item.TMItems;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;

public class TMCreativeModeTabs {
    public static final ResourceKey<CreativeModeTab> TEST_MOD_ITEMS_TAB_KEY = ResourceKey.create(
        BuiltInRegistries.CREATIVE_MODE_TAB.key(),
        TMCommon.id("test_mod_items")
    );

    public static final CreativeModeTab TEST_MOD_ITEMS_TAB  = FabricCreativeModeTab.builder()
        .icon(() -> new ItemStack(TMItems.POISONOUS_APPLE))
        .title(Component.translatable("test_mod_items.test-mod"))
        .displayItems(((parameters, output) -> {
            output.accept(TMItems.CHEESE);
            output.accept(TMItems.CORN);
            output.accept(TMItems.CORN_SEEDS);
            output.accept(TMItems.POISONOUS_APPLE);
            output.accept(TMItems.HOT_TATER);
            output.accept(TMItems.STRAWBERRY);
            output.accept(TMItems.STRAWBERRY_SEEDS);
            output.accept(TMItems.ICE_ETHERROT);
            output.accept(TMItems.QUARK_GLUON_PLASMA);
            output.accept(TMItems.SUSPICIOUS_SUBSTANCE);
            output.accept(TMItems.ANTHRACITE);
            output.accept(TMItems.PROSPECTOR);
            output.accept(TMItems.COUNTER);
            
            output.accept(TMItems.CONDENSED_DIRT);
            output.accept(TMItems.ICE_ETHER);
            output.accept(TMItems.RAW_ICE_ETHER);
            output.accept(TMItems.ICE_ETHER_SWORD);
            output.accept(TMItems.ICE_ETHER_SHOVEL);
            output.accept(TMItems.ICE_ETHER_PICKAXE);
            output.accept(TMItems.ICE_ETHER_AXE);
            output.accept(TMItems.ICE_ETHER_HOE);
            output.accept(TMItems.ICE_ETHER_SPEAR);
            output.accept(TMItems.ICE_ETHER_PICKAXE_SHOVEL);
            output.accept(TMItems.ICE_ETHER_HELMET);
            output.accept(TMItems.ICE_ETHER_CHESTPLATE);
            output.accept(TMItems.ICE_ETHER_LEGGINGS);
            output.accept(TMItems.ICE_ETHER_BOOTS);
            output.accept(TMItems.ICE_ETHER_ORE);
            output.accept(TMItems.DEEPSLATE_ICE_ETHER_ORE);
            output.accept(TMItems.RAW_ICE_ETHER_BLOCK);
            output.accept(TMItems.ICE_ETHER_BLOCK);
            output.accept(TMItems.ICE_ETHER_STAIRS);
            output.accept(TMItems.ICE_ETHER_SLAB);
            output.accept(TMItems.ICE_ETHER_BUTTON);
            output.accept(TMItems.ICE_ETHER_PRESSURE_PLATE);
            output.accept(TMItems.ICE_ETHER_FENCE);
            output.accept(TMItems.ICE_ETHER_FENCE_GATE);
            output.accept(TMItems.ICE_ETHER_WALL);
            output.accept(TMItems.ICE_ETHER_DOOR);
            output.accept(TMItems.ICE_ETHER_TRAPDOOR);
            output.accept(TMItems.SUGAR_CANE_BLOCK);
            output.accept(TMItems.GREEN_LAMP);
            output.accept(TMItems.MINI_GOLEM_SPAWN_EGG);
            output.accept(TMItems.GOLD_GOLEM_SPAWN_EGG);
        }))
        .build();
    
    public static void init() {
        TMCommon.LOGGER.info("Initializing creative tabs...");
        
        // Vanilla
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS)
            .register((creativeTab) -> creativeTab.accept(TMItems.SUSPICIOUS_SUBSTANCE));
        
        // Mod
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TEST_MOD_ITEMS_TAB_KEY, TEST_MOD_ITEMS_TAB);
    }
}
