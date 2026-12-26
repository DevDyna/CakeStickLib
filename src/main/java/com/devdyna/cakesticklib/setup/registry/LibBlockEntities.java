package com.devdyna.cakesticklib.setup.registry;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class LibBlockEntities {
        public static void register(IEventBus bus) {
                zTiles.register(bus);
        }

        public static final DeferredRegister<BlockEntityType<?>> zTiles = DeferredRegister
                        .create(BuiltInRegistries.BLOCK_ENTITY_TYPE, MODULE_ID);

}