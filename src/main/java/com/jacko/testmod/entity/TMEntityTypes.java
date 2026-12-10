package com.jacko.testmod.entity;

import com.jacko.testmod.TMCommon;
import com.jacko.testmod.entity.minigolem.MiniGolem;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;

public class TMEntityTypes {
    public static final EntityType<MiniGolem> MINI_GOLEM = register(
        TMEntityTypeIds.MINI_GOLEM,
        EntityType.Builder.<MiniGolem>of(MiniGolem::new, MobCategory.MISC)
            .sized(0.6F, 1.95F),
        MiniGolem.createMiniGolemAttributes()
    );
    
    private static <T extends Entity> EntityType<T> register(
            final ResourceKey<EntityType<?>> id,
            final EntityType.Builder<T> builder
    ) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id, builder.build(id));
    }

    private static <T extends LivingEntity> EntityType<T> register(
            ResourceKey<EntityType<?>> key,
            EntityType.Builder<T> builder,
            AttributeSupplier.Builder attributes
    ) {
        EntityType<T> type = register(key, builder);
        FabricDefaultAttributeRegistry.register(type, attributes);
        return type;
    }

    public static void init() {
        TMCommon.LOGGER.info("Initializing entities...");
    }
}
