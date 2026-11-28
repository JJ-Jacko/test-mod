package com.jacko.testmod.block;

import com.jacko.testmod.TMCommon;

import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;

public class TMBlockItemIds {
    public static final BlockItemId CONDENSED_DIRT = create("condensed_dirt");
    public static final BlockItemId ICE_ETHER_ORE = create("ice_ether_ore");
    public static final BlockItemId DEEPSLATE_ICE_ETHER_ORE = create("deepslate_ice_ether_ore");
    public static final BlockItemId RAW_ICE_ETHER_BLOCK = create("raw_ice_ether_block");
    public static final BlockItemId ICE_ETHER_BLOCK = create("ice_ether_block");
    public static final BlockItemId ICE_ETHER_STAIRS = create("ice_ether_stairs");
    public static final BlockItemId ICE_ETHER_SLAB = create("ice_ether_slab");
    public static final BlockItemId ICE_ETHER_BUTTON = create("ice_ether_button");
    public static final BlockItemId ICE_ETHER_PRESSURE_PLATE = create("ice_ether_pressure_plate");
    public static final BlockItemId ICE_ETHER_FENCE = create("ice_ether_fence");
    public static final BlockItemId ICE_ETHER_FENCE_GATE = create("ice_ether_fence_gate");
    public static final BlockItemId ICE_ETHER_WALL = create("ice_ether_wall");
    public static final BlockItemId ICE_ETHER_DOOR = create("ice_ether_door");
    public static final BlockItemId ICE_ETHER_TRAPDOOR = create("ice_ether_trapdoor");
	public static final BlockItemId ICE_ETHERROT_CROP = create("ice_etherrots", "ice_etherrot");
	public static final BlockItemId STRAWBERRY_CROP = create("strawberries", "strawberry_seeds");
	public static final BlockItemId CORN_CROP = create("corns", "corn_seeds");
	public static final BlockItemId SUGAR_CANE_BLOCK = create("sugar_cane_block");
	public static final BlockItemId GREEN_LAMP = create("green_lamp");
    
    private static BlockItemId create(final String name) {
        Identifier id = TMCommon.id(name);
        return BlockItemId.create(id, id);
    }

    private static BlockItemId create(final String blockName, final String itemName) {
        return BlockItemId.create(TMCommon.id(blockName), TMCommon.id(itemName));
    }
}
