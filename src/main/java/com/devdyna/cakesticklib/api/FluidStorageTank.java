package com.devdyna.cakesticklib.api;

import com.devdyna.cakesticklib.api.attachments.blockentity.SimpleFluidStorage;
import com.devdyna.cakesticklib.api.attachments.blockentity.SynchedClient;

import net.minecraft.core.NonNullList;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.transfer.fluid.FluidStacksResourceHandler;

public class FluidStorageTank extends FluidStacksResourceHandler {

    public FluidStorageTank(SimpleFluidStorage be) {
        this((BlockEntity) be, be.getTanks(), be.getTankCapacity());
    }

    public FluidStorageTank(BlockEntity be, int size, int capacity) {
        super(size, capacity);
        this.be = be;
    }

    public FluidStorageTank(BlockEntity be, NonNullList<FluidStack> stacks, int capacity) {
        super(stacks, capacity);
        this.be = be;
    }

    private final BlockEntity be;

    @Override
    protected void onContentsChanged(int index, FluidStack previousContents) {
        super.onContentsChanged(index, previousContents);

        //maybe overkill
        if (be == null || be.getLevel() == null)
            return;

        be.setChanged();

        if (!be.getLevel().isClientSide()) 
            be.getLevel().sendBlockUpdated(
                    be.getBlockPos(),
                    be.getBlockState(),
                    be.getBlockState(),
                    3);
        

        if (be instanceof SynchedClient sync)
            sync.update();
    }

}
