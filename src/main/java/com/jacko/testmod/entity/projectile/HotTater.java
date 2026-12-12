package com.jacko.testmod.entity.projectile;

import com.jacko.testmod.entity.TMEntities;
import com.jacko.testmod.item.TMItems;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class HotTater extends ThrowableItemProjectile {
    public HotTater(EntityType<? extends ThrowableItemProjectile> type, Level level) {
        super(type, level);
    }
    
    public HotTater(
            Level level,
            LivingEntity owner,
            ItemStack itemStack
    ) {
        super(TMEntities.HOT_TATER, owner, level, itemStack);
    }

    public HotTater(
            Level level,
            double x, double y, double z,
            ItemStack itemStack
    ) {
        super(TMEntities.HOT_TATER, x, y, z, level, itemStack);
    }

    @Override
    protected Item getDefaultItem() {
        return TMItems.HOT_TATER;
    }
}
