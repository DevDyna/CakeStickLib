package com.devdyna.cakesticklib.setup.compat.jei.recipes;

import java.util.List;
import java.util.Optional;

import com.devdyna.cakesticklib.api.utils.x;

import net.minecraft.core.Holder.Reference;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

public record Strippable(Block input, Block output) {

        @SuppressWarnings("deprecation")
        public static final List<Strippable> all() {
                return x.getBlocks(NeoForgeDataMaps.STRIPPABLES)
                                .stream()
                                .filter(Optional::isPresent)
                                .map(Optional::get)
                                .map(Reference::value)
                                .map(i -> new Strippable(i,
                                                i.builtInRegistryHolder().getData(NeoForgeDataMaps.STRIPPABLES)
                                                                .strippedBlock()))
                                .toList();
        }
}