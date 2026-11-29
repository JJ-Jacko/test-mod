package com.jacko.testmod.item.alchemy;

import com.jacko.testmod.TMCommon;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.alchemy.Potion;

public class TMPotionIds {
    public static final ResourceKey<Potion> TATER = register("tater");
    
    private static ResourceKey<Potion> register(final String name) {
        return ResourceKey.create(Registries.POTION, TMCommon.id(name));
    }
}
