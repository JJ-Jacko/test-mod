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
import net.minecraft.world.level.block.Blocks;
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

        BlockPos posHit = hitResult.getBlockPos();

        // Explode TNT immediately when hit.
        if (level.getBlockState(posHit).is(Blocks.TNT)) {
            level.removeBlock(posHit, false);
            level.explode(
                this,
                posHit.getX() + 0.5,
                posHit.getY() + 0.5,
                posHit.getZ() + 0.5,
                4.0F,
                Level.ExplosionInteraction.TNT
            );
            return;
        }

        BlockPos posHitRelative = posHit.relative(hitResult.getDirection());

        // Set fire if the adjacent block is empty.
        if (level.isEmptyBlock(posHitRelative)) {
            level.setBlockAndUpdate(posHitRelative, BaseFireBlock.getState((level), posHitRelative));
        }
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
