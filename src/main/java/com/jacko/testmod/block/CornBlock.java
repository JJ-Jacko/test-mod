package com.jacko.testmod.block;

import com.jacko.testmod.TMCommon;
import com.jacko.testmod.block.state.properties.TMBlockStateProperties;
import com.jacko.testmod.item.TMItems;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class CornBlock extends CropBlock {
    public static final int FIRST_STAGE_AGE = 7;
    public static final int SECOND_STAGE_AGE = 1;
    public static final int MAX_AGE = FIRST_STAGE_AGE + SECOND_STAGE_AGE;
    public static final IntegerProperty AGE = TMBlockStateProperties.AGE_8;
    private static final VoxelShape[] SHAPES = new VoxelShape[]{
            Block.box(0.0, 0.0, 0.0, 16.0, 2.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 6.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 10.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 12.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 14.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0),
            Block.box(0.0, 0.0, 0.0, 16.0, 8.0, 16.0)
    };
    public static final ResourceKey<LootTable> CORN_LOOT_TABLE = ResourceKey.create(Registries.LOOT_TABLE, TMCommon.id("blocks/corns"));

    public CornBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES[state.getValue(AGE)];
    }

    @Override
    protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
        builder.add(AGE);
    }

    @Override
    public int getMaxAge() {
        return MAX_AGE;
    }

    @Override
    protected IntegerProperty getAgeProperty() {
        return AGE;
    }

    @Override
    protected ItemLike getBaseSeedId() {
        return TMItems.CORN_SEEDS;
    }

    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockState below = level.getBlockState(pos.below());
        return super.canSurvive(state, level, pos) ||
                below.is(this) && below.getValue(AGE) == FIRST_STAGE_AGE;
    }


    @Override
    public void growCrops(Level level, BlockPos pos, BlockState state) {
        int nextAge = this.getAge(state) + this.getBonemealAgeIncrease(level);
        int maxAge = this.getMaxAge();
        if (nextAge > maxAge) {
            nextAge = maxAge;
        }

        BlockState above = level.getBlockState(pos.above());
        if (this.getAge(state) == FIRST_STAGE_AGE && above.isAir()) {
            level.setBlock(pos.above(), this.getStateForAge(maxAge), Block.UPDATE_CLIENTS);
        } else {
            level.setBlock(pos, this.getStateForAge(nextAge - 1), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (level.getRawBrightness(pos, 0) >= 9) {
            int age = this.getAge(state);
            if (age < this.getMaxAge()) {
                float f = getGrowthSpeed(this, level, pos);
                if (random.nextInt((int) (25.0F / f) + 1) == 0) {
                    if (age == FIRST_STAGE_AGE) {
                        BlockState above = level.getBlockState(pos.above());
                        if (above.isAir()) {
                            level.setBlock(pos.above(), this.getStateForAge(age + 1), Block.UPDATE_CLIENTS);
                        }
                    } else {
                        level.setBlock(pos, this.getStateForAge(age + 1), Block.UPDATE_CLIENTS);
                    }
                }
            }
        }
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult
    ) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.PASS;
        }
        
        if (this.getAge(state) == this.getMaxAge()) {
            serverLevel.removeBlock(pos, false);
            Block.dropFromBlockInteractLootTable(
                serverLevel,
                CORN_LOOT_TABLE,
                pos, state, serverLevel.getBlockEntity(pos), null, player,
                (lootLevel, itemStack) -> Block.popResource(lootLevel, pos, itemStack)
            );
            return InteractionResult.SUCCESS;
        }
        
        return InteractionResult.PASS;
    }
}
