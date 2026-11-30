package com.devdyna.cakesticklib.api.attachments.blockentity;

import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.BlockCapabilityCache;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

public interface EnergyProvider extends EnergyBlock {

    default void providePowerAdjacent(Level level, BlockPos pos,
            Map<Direction, BlockCapabilityCache<EnergyHandler, Direction>> cache, int feRate) {
        providePowerAdjacent(level, pos, cache, feRate, (a,b)->false);
    }

    
    default void providePowerAdjacent(Level level, BlockPos pos,
            Map<Direction, BlockCapabilityCache<EnergyHandler, Direction>> cache, int feRate,
            BiFunction<Optional<BlockEntity>, Direction, Boolean> exclude) {

        var be = (EnergyBlock) level.getBlockEntity(pos);

        if (be == null)
            return;

        if (be.canExtract())
            for (Direction dir : Direction.values()) {
                if (exclude.apply(Optional.ofNullable(level.getBlockEntity(pos.relative(dir))), dir))
                    continue;

                    

                var cachedData = cache.get(dir);
                if (cachedData == null)
                    cachedData = BlockCapabilityCache.create(
                            Capabilities.Energy.BLOCK,
                            (ServerLevel) level,
                            pos.relative(dir),
                            dir.getOpposite());
                cache.put(dir, cachedData);

                var cap = cachedData.getCapability();

                try (var tx = Transaction.openRoot()) {

                    if (cap == null || level.getBlockState(pos.relative(dir)).is(level.getBlockState(pos).getBlock()))
                        continue;
                    var simOn = cap.insert(feRate * 10, tx);
                    if (simOn <= 0)
                        continue;
                    be.getEnergyStorage().extract(feRate, tx);
                    tx.commit();
                }

            }
    }

    /**
     * Fe rate when ready to produce
     * <br/>
     * <br/>
     * Set to -1 to ignore
     */
    int getFERate();
}
