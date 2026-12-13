package com.jacko.testmod.entity.projectile;

import com.jacko.testmod.entity.TMEntities;
import com.jacko.testmod.item.TMItems;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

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

    @Override
    protected void onHitBlock(BlockHitResult hitResult) {
        super.onHitBlock(hitResult);
        Level level = level();

        if (level.isClientSide()) {
            return;
        }

        BlockPos pos = hitResult.getBlockPos().relative(hitResult.getDirection());

        if (!level.isEmptyBlock(pos)) {
            return;
        }

        level.setBlockAndUpdate(pos, BaseFireBlock.getState((level), pos));

    }

    @Override
    protected void onHitEntity(EntityHitResult hitResult) {
        super.onHitEntity(hitResult);
        
        if (level().isClientSide()) {
            return;
        }

        hitResult.getEntity().igniteForSeconds(5);
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        
        if (!level().isClientSide()) {
            this.discard();
        }
    }
}
