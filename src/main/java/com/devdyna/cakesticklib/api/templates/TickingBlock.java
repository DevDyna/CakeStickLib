package com.devdyna.cakesticklib.api.templates;

import javax.annotation.Nullable;

import com.devdyna.cakesticklib.api.attachments.blockentity.Tickable;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public abstract class TickingBlock extends Block implements EntityBlock {

    public TickingBlock(Properties p) {
        super(p);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level l, BlockState s,
            BlockEntityType<T> ty) {
        return Tickable::compute;
    }

}
