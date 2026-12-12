package com.jacko.testmod.item;

import java.util.function.BiFunction;
import java.util.function.Function;

import com.jacko.testmod.TMCommon;
import com.jacko.testmod.TMComponents;
import com.jacko.testmod.block.TMBlockItemIds;
import com.jacko.testmod.block.TMBlocks;
import com.jacko.testmod.entity.TMEntities;
import com.jacko.testmod.item.component.ComponentWithTooltip;
import com.jacko.testmod.item.custom.CounterItem;
import com.jacko.testmod.item.custom.HotTaterItem;
import com.jacko.testmod.item.custom.ProspectorItem;
import com.jacko.testmod.item.equipment.TMArmorMaterials;
import com.jacko.testmod.tags.TMBlockTags;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class TMItems {
    // Items
    public static final Item CHEESE = registerItem(
        TMItemIds.CHEESE,
        new Item.Properties().food(TMFoods.CHEESE, TMConsumables.CHEESE)
    );
    public static final Item POISONOUS_APPLE = registerItem(
        TMItemIds.POISONOUS_APPLE,
        new Item.Properties().food(TMFoods.POISONOUS_APPLE, TMConsumables.POISONOUS_APPLE)
    );
    public static final Item HOT_TATER = registerItem(
        TMItemIds.HOT_TATER,
        HotTaterItem::new,
        new Item.Properties()
    );
    public static final Item QUARK_GLUON_PLASMA = registerItem(TMItemIds.QUARK_GLUON_PLASMA);
    public static final Item SUSPICIOUS_SUBSTANCE = registerItem(TMItemIds.SUSPICIOUS_SUBSTANCE);
    public static final Item ICE_ETHER = registerItem(TMItemIds.ICE_ETHER);
    public static final Item RAW_ICE_ETHER = registerItem(TMItemIds.RAW_ICE_ETHER);
    public static final Item ICE_ETHER_SWORD = registerItem(
        TMItemIds.ICE_ETHER_SWORD,
        new Item.Properties().sword(TMToolMaterial.ICE_ETHER, 3.0F, -2.4F)
    );
    public static final Item ICE_ETHER_SHOVEL = registerItem(
        TMItemIds.ICE_ETHER_SHOVEL,
        new Item.Properties().shovel(TMToolMaterial.ICE_ETHER, 1.5F, -3.0F)
    );
    public static final Item ICE_ETHER_PICKAXE = registerItem(
        TMItemIds.ICE_ETHER_PICKAXE,
        new Item.Properties().pickaxe(TMToolMaterial.ICE_ETHER, 1.0F, -2.8F)
    );
    public static final Item ICE_ETHER_AXE = registerItem(
        TMItemIds.ICE_ETHER_AXE,
        new Item.Properties().axe(TMToolMaterial.ICE_ETHER, 6.0F, -3.0F)
    );
    public static final Item ICE_ETHER_HOE = registerItem(
        TMItemIds.ICE_ETHER_HOE,
        new Item.Properties().hoe(TMToolMaterial.ICE_ETHER, 0.0F, -3.0F)
    );
    public static final Item ICE_ETHER_SPEAR = registerItem(
        TMItemIds.ICE_ETHER_SPEAR,
        new Item.Properties().spear(TMToolMaterial.ICE_ETHER, 0.95F, 0.7F, 0.7F, 3.5F, 13.0F, 8.5F, 5.1F, 13.75F, 4.6F)
    );
    public static final Item ICE_ETHER_PICKAXE_SHOVEL = registerItem(
        TMItemIds.ICE_ETHER_PICKAXE_SHOVEL,
        new Item.Properties()
            .tool(TMToolMaterial.ICE_ETHER, TMBlockTags.MINEABLE_WITH_PICKAXE_AND_SHOVEL, 1.0F, -2.8F, 0.0F)
    );
    public static final Item ICE_ETHER_HELMET = registerItem(
        TMItemIds.ICE_ETHER_HELMET,
        new Item.Properties()
            .humanoidArmor(TMArmorMaterials.ICE_ETHER, ArmorType.HELMET)
    );
    public static final Item ICE_ETHER_CHESTPLATE = registerItem(
        TMItemIds.ICE_ETHER_CHESTPLATE,
        new Item.Properties()
            .humanoidArmor(TMArmorMaterials.ICE_ETHER, ArmorType.CHESTPLATE)
    );
    public static final Item ICE_ETHER_LEGGINGS = registerItem(
        TMItemIds.ICE_ETHER_LEGGINGS,
        new Item.Properties()
            .humanoidArmor(TMArmorMaterials.ICE_ETHER, ArmorType.LEGGINGS)
    );
    public static final Item ICE_ETHER_BOOTS = registerItem(
        TMItemIds.ICE_ETHER_BOOTS,
        new Item.Properties()
            .humanoidArmor(TMArmorMaterials.ICE_ETHER, ArmorType.BOOTS)
    );
    public static final Item ANTHRACITE = registerItem(
        TMItemIds.ANTHRACITE,
        new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_COAL)
    );
    public static final Item PROSPECTOR = registerItem(
        TMItemIds.PROSPECTOR,
        ProspectorItem::new,
        new Item.Properties().durability(127)
    );
    public static final Item COUNTER = registerItem(
        TMItemIds.COUNTER,
        CounterItem::new,
        new Item.Properties()
            .component(TMComponents.COUNT_CLICK, new ComponentWithTooltip(0))
    );
    public static final Item ICE_ETHERROT = registerItem(
        TMBlockItemIds.ICE_ETHERROT_CROP,
        createBlockItemWithCustomItemName(TMBlocks.ICE_ETHERROTS),
        new Item.Properties()
            .food(TMFoods.ICE_ETHERROT, TMConsumables.ICE_ETHERROT)
            .villagerFood(1)
            .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
    );
    public static final Item STRAWBERRY_SEEDS = registerItem(
        TMBlockItemIds.STRAWBERRY_CROP,
        createBlockItemWithCustomItemName(TMBlocks.STRAWBERRIES),
        new Item.Properties()
            .compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final Item STRAWBERRY = registerItem(
        TMItemIds.STRAWBERRY,
        new Item.Properties()
            .food(TMFoods.STRAWBERRY)
            .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
    );
    public static final Item CORN_SEEDS = registerItem(
        TMBlockItemIds.CORN_CROP,
        createBlockItemWithCustomItemName(TMBlocks.CORNS),
        new Item.Properties()
            .compostable(ContextIntProviders.COMPOSTABLE_LOW)
    );
    public static final Item CORN = registerItem(
        TMItemIds.CORN,
        new Item.Properties()
            .food(TMFoods.CORN)
            .compostable(ContextIntProviders.COMPOSTABLE_MEDIUM)
    );
    public static final Item MINI_GOLEM_SPAWN_EGG = registerSpawnEgg(
        TMItemIds.MINI_GOLEM_SPAWN_EGG,
        TMEntities.MINI_GOLEM
    );
    public static final Item GOLD_GOLEM_SPAWN_EGG = registerSpawnEgg(
        TMItemIds.GOLD_GOLEM_SPAWN_EGG,
        TMEntities.GOLD_GOLEM
    );

    // Blocks
    public static final Item CONDENSED_DIRT = registerBlock(TMBlockItemIds.CONDENSED_DIRT, TMBlocks.CONDENSED_DIRT);
    public static final Item ICE_ETHER_ORE = registerBlock(TMBlockItemIds.ICE_ETHER_ORE, TMBlocks.ICE_ETHER_ORE);
    public static final Item DEEPSLATE_ICE_ETHER_ORE = registerBlock(TMBlockItemIds.DEEPSLATE_ICE_ETHER_ORE, TMBlocks.DEEPSLATE_ICE_ETHER_ORE);
    public static final Item RAW_ICE_ETHER_BLOCK = registerBlock(TMBlockItemIds.RAW_ICE_ETHER_BLOCK, TMBlocks.RAW_ICE_ETHER_BLOCK);
    public static final Item ICE_ETHER_BLOCK = registerBlock(TMBlockItemIds.ICE_ETHER_BLOCK, TMBlocks.ICE_ETHER_BLOCK);
    public static final Item ICE_ETHER_STAIRS = registerBlock(TMBlockItemIds.ICE_ETHER_STAIRS, TMBlocks.ICE_ETHER_STAIRS);
    public static final Item ICE_ETHER_SLAB = registerBlock(TMBlockItemIds.ICE_ETHER_SLAB, TMBlocks.ICE_ETHER_SLAB);
    public static final Item ICE_ETHER_BUTTON = registerBlock(TMBlockItemIds.ICE_ETHER_BUTTON, TMBlocks.ICE_ETHER_BUTTON);
    public static final Item ICE_ETHER_PRESSURE_PLATE = registerBlock(TMBlockItemIds.ICE_ETHER_PRESSURE_PLATE, TMBlocks.ICE_ETHER_PRESSURE_PLATE);
    public static final Item ICE_ETHER_FENCE = registerBlock(TMBlockItemIds.ICE_ETHER_FENCE, TMBlocks.ICE_ETHER_FENCE);
    public static final Item ICE_ETHER_FENCE_GATE = registerBlock(TMBlockItemIds.ICE_ETHER_FENCE_GATE, TMBlocks.ICE_ETHER_FENCE_GATE);
    public static final Item ICE_ETHER_WALL = registerBlock(TMBlockItemIds.ICE_ETHER_WALL, TMBlocks.ICE_ETHER_WALL);
    public static final Item ICE_ETHER_DOOR = registerBlock(TMBlockItemIds.ICE_ETHER_DOOR, TMBlocks.ICE_ETHER_DOOR);
    public static final Item ICE_ETHER_TRAPDOOR = registerBlock(TMBlockItemIds.ICE_ETHER_TRAPDOOR, TMBlocks.ICE_ETHER_TRAPDOOR);
    public static final Item SUGAR_CANE_BLOCK = registerBlock(TMBlockItemIds.SUGAR_CANE_BLOCK, TMBlocks.SUGAR_CANE_BLOCK);
    public static final Item GREEN_LAMP = registerBlock(TMBlockItemIds.GREEN_LAMP, TMBlocks.GREEN_LAMP);
    
    private static Item registerItem(
        final ResourceKey<Item> id,
        final Function<Item.Properties, Item> itemFactory,
        final Item.Properties properties
    ) {
        Item item = itemFactory.apply(properties.setId(id));
		if (item instanceof BlockItem blockItem) {
			blockItem.registerBlocks(Item.BY_BLOCK, item);
		}

        return Registry.register(BuiltInRegistries.ITEM, id, item);
    }

    private static Item registerItem(
            final ResourceKey<Item> id,
            final Item.Properties properties
    ) {
        return registerItem(id, Item::new, properties);
    }

    private static Item registerItem(final ResourceKey<Item> id) {
        return registerItem(id, Item::new, new Item.Properties());
    }

    private static Item registerItem(
            final BlockItemId id,
            final Function<Item.Properties, Item> itemFactory,
            final Item.Properties properties
    ) {
        return registerItem(id.item(), itemFactory, properties);
    }

    private static Item registerBlock(
            final BlockItemId id,
            final Block block,
            final BiFunction<Block, Item.Properties, Item> itemFactory,
            final Item.Properties properties
    ) {
        return registerItem(
            id.item(),
            p -> itemFactory.apply(block, p),
            properties.useBlockDescriptionPrefix().requiredFeatures(block.requiredFeatures())
        );
    }

    private static Item registerBlock(
            final BlockItemId id,
            final Block block,
            final BiFunction<Block, Item.Properties, Item> itemFactory
    ) {
        return registerBlock(id, block, itemFactory, new Item.Properties());
    }

    private static Item registerBlock(
            final BlockItemId id,
            final Block block
    ) {
        return registerBlock(id, block, BlockItem::new);
    }

    private static Function<Item.Properties, Item> createBlockItemWithCustomItemName(final Block block) {
        return p -> new BlockItem(block, p.useItemDescriptionPrefix());
    }

    private static Item registerSpawnEgg(
            final ResourceKey<Item> id,
            final EntityType<?> type
    ) {
        return registerItem(id, SpawnEggItem::new, new Item.Properties().spawnEgg(type));
    }

    public static void init() {
        TMCommon.LOGGER.info("Initializing items...");
        DispenserBlock.registerProjectileBehavior(HOT_TATER);
    }
}
