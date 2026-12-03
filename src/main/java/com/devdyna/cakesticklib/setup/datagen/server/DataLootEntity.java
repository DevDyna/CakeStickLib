package com.devdyna.cakesticklib.setup.datagen.server;

import java.util.stream.Stream;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;

public class DataLootEntity extends EntityLootSubProvider {

    public DataLootEntity(HolderLookup.Provider l) {
        super(FeatureFlags.DEFAULT_FLAGS, l);
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return Stream.of();
    }

    @Override
    public void generate() {

    }

}
