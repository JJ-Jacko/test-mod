package com.jacko.testmod.entity;

import com.jacko.testmod.TMCommon;
import com.jacko.testmod.entity.gold_golem.GoldGolem;
import com.jacko.testmod.entity.minigolem.MiniGolem;
import com.jacko.testmod.entity.projectile.HotTater;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

public class TMEntities {
    public static final EntityType<MiniGolem> MINI_GOLEM = register(
        TMEntityIds.MINI_GOLEM,
        EntityType.Builder.<MiniGolem>of(MiniGolem::new, MobCategory.MISC)
            .sized(0.6F, 1.95F)
    );
    public static final EntityType<GoldGolem> GOLD_GOLEM = register(
		TMEntityIds.GOLD_GOLEM,
        EntityType.Builder.of(GoldGolem::new, MobCategory.MISC)
            .sized(1.4F, 2.7F)
            .clientTrackingRange(10)
	);
    public static final EntityType<HotTater> HOT_TATER = register(
        TMEntityIds.HOT_TATER,
        EntityType.Builder.<HotTater>of(HotTater::new, MobCategory.MISC)
            .noLootTable()
            .sized(0.25F, 0.25F)
            .clientTrackingRange(4)
            .updateInterval(10)
    );
    
    private static <T extends Entity> EntityType<T> register(
            final ResourceKey<EntityType<?>> id,
            final EntityType.Builder<T> builder
    ) {
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, id, builder.build(id));
    }

    public static void init() {
        TMCommon.LOGGER.info("Initializing entities...");
        FabricDefaultAttributeRegistry.register(MINI_GOLEM, MiniGolem.createAttributes());
        FabricDefaultAttributeRegistry.register(GOLD_GOLEM, GoldGolem.createAttributes());
    }
}
