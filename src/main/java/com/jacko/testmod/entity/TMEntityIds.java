package com.jacko.testmod.entity;

import com.jacko.testmod.TMCommon;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class TMEntityIds {
    public static final ResourceKey<EntityType<?>> MINI_GOLEM = create("mini_golem");
	public static final ResourceKey<EntityType<?>> GOLD_GOLEM = create("gold_golem");
	public static final ResourceKey<EntityType<?>> HOT_TATER = create("hot_tater");

    private static ResourceKey<EntityType<?>> create(final String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, TMCommon.id(name));
    }
}
