package com.devdyna.cakesticklib.api.datagen;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.NumberProvider;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface LootGenerator {
    /**
     * mainly useful to define valid blocks on Datagen SubLootBlocksProvider
     */
    default List<Block> getAllBlocks(DeferredRegister.Blocks... blocks) {
        List<Block> result = new ArrayList<>();
        List.of(blocks).forEach(t -> result.addAll(t.getEntries()
                .stream()
                .map(DeferredHolder::get)
                .toList()));
        return result;
    }

    default LootTable.Builder createSimpleItemTable(HolderLookup.Provider r, ItemLike item, int rools,
            NumberProvider base, NumberProvider enchant) {
        return LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(rools))
                        .add(LootItem.lootTableItem(item).apply(SetItemCountFunction.setCount(base))
                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(r, enchant))));
    }

    default LootTable.Builder createSimpleItemTable(HolderLookup.Provider r, ItemLike item,
            NumberProvider base, NumberProvider enchant) {
        return createSimpleItemTable(r, item, 1, base, enchant);
    }

    default LootTable.Builder createSimpleItemTable(HolderLookup.Provider r, ItemLike item, int rools,
            int base, int enchant) {
        return createSimpleItemTable(r, item, rools, UniformGenerator.between(0.0F, base),
                UniformGenerator.between(0.0F, enchant));
    }

    default LootTable.Builder createSimpleItemTable(HolderLookup.Provider r, ItemLike item,
            int base, int enchant) {
        return createSimpleItemTable(r, item, 1, UniformGenerator.between(0.0F, base),
                UniformGenerator.between(0.0F, enchant));
    }
}
