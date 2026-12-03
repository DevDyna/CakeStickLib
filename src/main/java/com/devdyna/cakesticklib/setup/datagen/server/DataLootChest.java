package com.devdyna.cakesticklib.setup.datagen.server;

import java.util.function.BiConsumer;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.LootTable.Builder;

public class DataLootChest implements LootTableSubProvider {

    public DataLootChest(HolderLookup.Provider l) {

    }

    @Override
    public void generate(BiConsumer<ResourceKey<LootTable>, Builder> b) {

    }

}
