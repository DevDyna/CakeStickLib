package com.devdyna.cakesticklib.setup.registry;

import java.util.function.Function;

import com.devdyna.cakesticklib.CakeStickLib;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class LibBlocks {
        public static void register(IEventBus bus) {
                zBlockItem.register(bus);
                zBlockFluids.register(bus);
        }

        public static final DeferredRegister.Blocks zBlockItem = DeferredRegister.createBlocks(CakeStickLib.MODULE_ID);
        public static final DeferredRegister.Blocks zBlockFluids = DeferredRegister
                        .createBlocks(CakeStickLib.MODULE_ID);

        public static final DeferredHolder<Block, Block> WROUGHT_IRON_BLOCK = registerSimpleItemBlock(
                        "wrought_iron_block",
                        p -> p.sound(SoundType.METAL)
                                        .strength(2.5f)
                                        .mapColor(MapColor.RAW_IRON));

        public static final DeferredHolder<Block, Block> ADVANCED_ALLOY_BLOCK = registerSimpleItemBlock(
                        "advanced_alloy_block",
                        p -> p.sound(SoundType.METAL)
                                        .strength(2f)
                                        .mapColor(MapColor.METAL));

        public static final DeferredHolder<Block, Block> STEEL_BLOCK = registerSimpleItemBlock(
                        "steel_block",
                        p -> p.sound(SoundType.METAL)
                                        .strength(2f)
                                        .mapColor(MapColor.METAL));

        private static DeferredHolder<Block, Block> registerSimpleItemBlock(String blockname,
                        Function<Properties, Properties> sup) {
                return registerItemBlock(blockname, p -> new Block(sup.apply(p)));
        }

        public static DeferredHolder<Block, Block> registerItemBlock(String blockname,
                        Function<BlockBehaviour.Properties, ? extends Block> sup) {
                DeferredHolder<Block, Block> block = zBlockItem.registerBlock(blockname, sup);
                LibItems.zBlockItem.registerSimpleBlockItem(block);
                return block;
        }

}