package com.jacko.testmod.block;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition.Builder;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

public class GreenLampBlock extends Block {
    public static final BooleanProperty ACTIVATED = BooleanProperty.create("activated");
    
    public GreenLampBlock(Properties properties) {
        super(properties);

        registerDefaultState(defaultBlockState().setValue(ACTIVATED, false));
    }

    @Override
    protected void createBlockStateDefinition(Builder<Block, BlockState> builder) {
        builder.add(ACTIVATED);
    }

    @Override
    protected InteractionResult useWithoutItem(
            BlockState state,
            Level level,
            BlockPos pos,
            Player player,
            BlockHitResult hitResult
    ) {
        if (!player.getAbilities().mayBuild) {
            return InteractionResult.PASS;
        } else {
            Boolean activated = state.getValue(ACTIVATED);
            level.setBlockAndUpdate(pos, state.setValue(ACTIVATED, !activated));
            level.playSound(player, pos, SoundEvents.COMPARATOR_CLICK, SoundSource.BLOCKS);

            return InteractionResult.SUCCESS;
        }
    }

    public static int getLuminance(BlockState blockState) {
        Boolean activated = blockState.getValue(ACTIVATED);

        return activated ? 15: 0;
    }
}
