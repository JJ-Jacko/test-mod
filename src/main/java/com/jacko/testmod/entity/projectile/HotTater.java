package com.jacko.testmod.entity.projectile;

import com.jacko.testmod.entity.TMEntities;
import com.jacko.testmod.item.TMItems;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.EntityEvent.Value;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrowableItemProjectile;
import net.minecraft.world.entity.vehicle.minecart.MinecartTNT;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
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

    private ParticleOptions getParticle() {
        ItemStack item = this.getItem();
        return item.isEmpty() ? ParticleTypes.ITEM_SNOWBALL : new ItemParticleOption(ParticleTypes.ITEM, ItemStackTemplate.fromNonEmptyStack(item));
    }

    @Override
    public void handleEntityEvent(@Value byte id) {
        if (id == 3) {
            ParticleOptions particle = this.getParticle();

            for (int i = 0; i < 8; i++) {
                this.level().addParticle(particle, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
            }
        }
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
        Level level = level();
        
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        Entity entity = hitResult.getEntity();

        // Explode Creeper immediately when hit.
        if (entity instanceof Creeper creeper) {
            serverLevel.explode(
                creeper,
                creeper.getX(),
                creeper.getY(),
                creeper.getZ(),
                creeper.isPowered() ? 6.0F : 3.0F,
                Level.ExplosionInteraction.MOB
            );
            creeper.discard();
            return;
        }

        // Explode minecart with TNT immediately when hit.
        if (entity instanceof MinecartTNT minecartTNT) {
            serverLevel.explode(
                minecartTNT,
                minecartTNT.getX(),
                minecartTNT.getY(),
                minecartTNT.getZ(),
                4.0F,
                Level.ExplosionInteraction.MOB
            );
            minecartTNT.discard();
            return;
        }

        entity.igniteForSeconds(5);
    }

    @Override
    protected void onHit(HitResult hitResult) {
        super.onHit(hitResult);
        
        if (!level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte)3);
            this.discard();
        }
    }
}
