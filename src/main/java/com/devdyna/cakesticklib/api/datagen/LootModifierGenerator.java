package com.devdyna.cakesticklib.api.datagen;

import java.util.Arrays;
import java.util.List;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;

public interface LootModifierGenerator {

    <T extends IGlobalLootModifier> void add(String modifier, T instance, List<ICondition> conditions);

    <T extends IGlobalLootModifier> void add(String modifier, T instance, ICondition... conditions);

    default void addLootModifier(String id, ResourceKey<LootTable> loot, ResourceKey<LootTable>... targets) {
        addLootModifier(id, loot,
                Arrays.asList(targets).stream().map(ResourceKey::identifier).toArray(Identifier[]::new));
    }

    @SuppressWarnings("null")
    default void addLootModifier(String id, ResourceKey<LootTable> loot, Identifier... targets) {
        LootItemCondition.Builder builder = null;

        for (var identifier : targets)
            if (builder == null)
                builder = LootTableIdCondition.builder(identifier);
            else
                builder = builder.or(LootTableIdCondition.builder(identifier));

        add(id, new AddTableLootModifier(new LootItemCondition[] { builder.build() },
                IGlobalLootModifier.DEFAULT_PRIORITY, loot), List.of());
    }
}
