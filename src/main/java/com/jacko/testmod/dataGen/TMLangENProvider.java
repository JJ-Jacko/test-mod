package com.jacko.testmod.datagen;

import java.util.concurrent.CompletableFuture;

import com.jacko.testmod.block.TMBlocks;
import com.jacko.testmod.entity.TMEntities;
import com.jacko.testmod.item.TMItems;
import com.jacko.testmod.item.component.ComponentWithTooltip;
import com.jacko.testmod.sound.TMSounds;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup.Provider;

public class TMLangENProvider extends FabricLanguageProvider {
    public TMLangENProvider(FabricPackOutput packOutput, CompletableFuture<Provider> registryLookup) {
        super(packOutput, "en_us", registryLookup);
    }

    @Override
    public void generateTranslations(Provider registryLookup, TranslationBuilder builder) {
        builder.add(TMBlocks.CONDENSED_DIRT, "Condensed Dirt");
        builder.add(TMBlocks.ICE_ETHER_ORE, "Ice Ether Ore");
        builder.add(TMBlocks.DEEPSLATE_ICE_ETHER_ORE, "Deepslate Ice Ether Ore");
        builder.add(TMBlocks.RAW_ICE_ETHER_BLOCK, "Block of Raw Ice Ether");
        builder.add(TMBlocks.ICE_ETHER_BLOCK, "Block of Ice Ether");
        builder.add(TMBlocks.ICE_ETHER_STAIRS, "Ice Ether Stairs");
        builder.add(TMBlocks.ICE_ETHER_SLAB, "Ice Ether Slab");
        builder.add(TMBlocks.ICE_ETHER_BUTTON, "Ice Ether Button");
        builder.add(TMBlocks.ICE_ETHER_PRESSURE_PLATE, "Ice Ether Pressure Plate");
        builder.add(TMBlocks.ICE_ETHER_FENCE, "Ice Ether Fence");
        builder.add(TMBlocks.ICE_ETHER_FENCE_GATE, "Ice Ether Fence Gate");
        builder.add(TMBlocks.ICE_ETHER_WALL, "Ice Ether Wall");
        builder.add(TMBlocks.ICE_ETHER_DOOR, "Ice Ether Door");
        builder.add(TMBlocks.ICE_ETHER_TRAPDOOR, "Ice Ether Trapdoor");
        builder.add(TMBlocks.ICE_ETHERROTS, "Ice Etherrots");
        builder.add(TMBlocks.SUGAR_CANE_BLOCK, "Sugar Cane Bale");
        builder.add(TMBlocks.GREEN_LAMP, "Green Lamp");
        
        builder.add(TMItems.CHEESE, "Cheese");
        builder.add(TMItems.CORN, "Corn");
        builder.add(TMItems.CORN_SEEDS, "Corn Seeds");
        builder.add(TMItems.POISONOUS_APPLE, "Poisonous Apple");
        builder.add(TMItems.HOT_TATER, "Hot Tater");
        builder.add(TMItems.STRAWBERRY, "Strawberry");
        builder.add(TMItems.STRAWBERRY_SEEDS, "Strawberry Seeds");
        builder.add(TMItems.ICE_ETHERROT, "Ice Etherrot");
        builder.add(TMItems.QUARK_GLUON_PLASMA, "Quark Gluon Plasma");
        builder.add(TMItems.SUSPICIOUS_SUBSTANCE, "Suspicious Substance");
        builder.add(TMItems.ICE_ETHER, "Ice Ether");
        builder.add(TMItems.RAW_ICE_ETHER, "Raw Ice Ether");
        builder.add(TMItems.ICE_ETHER_SWORD, "Ice Ether Sword");
        builder.add(TMItems.ICE_ETHER_SHOVEL, "Ice Ether Shovel");
        builder.add(TMItems.ICE_ETHER_PICKAXE, "Ice Ether Pickaxe");
        builder.add(TMItems.ICE_ETHER_AXE, "Ice Ether Axe");
        builder.add(TMItems.ICE_ETHER_HOE, "Ice Ether Hoe");
        builder.add(TMItems.ICE_ETHER_SPEAR, "Ice Ether Spear");
        builder.add(TMItems.ICE_ETHER_PICKAXE_SHOVEL, "Ice Ether Pickaxe Shovel");
        builder.add(TMItems.ICE_ETHER_HELMET, "Ice Ether Helmet");
        builder.add(TMItems.ICE_ETHER_CHESTPLATE, "Ice Ether Chestplate");
        builder.add(TMItems.ICE_ETHER_LEGGINGS, "Ice Ether Leggings");
        builder.add(TMItems.ICE_ETHER_BOOTS, "Ice Ether Boots");
        builder.add(TMItems.ANTHRACITE, "Anthracite");
        builder.add(TMItems.PROSPECTOR, "Prospector");
        builder.add(TMItems.COUNTER, "Counter");
        builder.add(TMItems.MINI_GOLEM_SPAWN_EGG, "Mini Golem Spawn Egg");
        builder.add(TMItems.GOLD_GOLEM_SPAWN_EGG, "Gold Golem Spawn Egg");

        // Entity
        builder.add(TMEntities.MINI_GOLEM, "Mini Golem");
        builder.add(TMEntities.GOLD_GOLEM, "Gold Golem");
        builder.add(TMEntities.HOT_TATER, "Hot Tater");

        // Sound
        builder.add(TMSounds.HOT_TATER_THROW, "Hot Tater flies");

        builder.add("item.minecraft.potion.effect.tater", "Potion of Tater");
        builder.add("item.minecraft.splash_potion.effect.tater", "Splash Potion of Tater");
        builder.add("item.minecraft.lingering_potion.effect.tater", "Lingering Potion of Tater");
        builder.add("test_mod_items.test-mod", "Test Mod Items");
        builder.add(ComponentWithTooltip.TRANSLATION_INFO, "Used %1$s times");
    }
}
