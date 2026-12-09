package com.jacko.testmod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public class MiniGolemEntity extends PathfinderMob {
    public MiniGolemEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
    }
    
    public MiniGolemEntity(Level level) {
        this(TMEntityTypes.MINI_GOLEM, level);
    }

    public static AttributeSupplier.Builder createMiniGolemAttributes() {
        return PathfinderMob.createMobAttributes()
            .add(Attributes.MAX_HEALTH, 5)
            .add(Attributes.TEMPT_RANGE, 10)
            .add(Attributes.MOVEMENT_SPEED, 0.3);
    }
}
