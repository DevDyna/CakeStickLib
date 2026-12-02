package com.devdyna.cakesticklib.setup.datagen.server;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

import com.devdyna.cakesticklib.api.datagen.LootGenerator;
import com.devdyna.cakesticklib.api.datagen.LootModifierGenerator;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.registry.LibItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.RegistryLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableProvider.SubProviderEntry;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.TagEntry;
import net.minecraft.world.level.storage.loot.functions.EnchantedCountIncreaseFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;

public class DataGlobalLootModifier extends GlobalLootModifierProvider implements LootModifierGenerator {

        public DataGlobalLootModifier(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
                super(output, registries, MODULE_ID);
        }

        /*
         * See {@code net.minecraft.world.level.storage.loot.BuiltInLootTables}
         * for chests!
         */

        public static final ResourceKey<LootTable> PATINA_AND_SLIME = x.key.loot(MODULE_ID, "inject/slime_and_patina");
        public static final ResourceKey<LootTable> SULFUR_DUST = x.key.loot(MODULE_ID, "inject/sulfur_dust");
        public static final ResourceKey<LootTable> SILICON_SHARD = x.key.loot(MODULE_ID, "inject/silicon_shard");

        public static final ResourceKey<LootTable> CREEPER_DROP = x.key.loot(x.mcLoc("entities/creeper"));
        public static final ResourceKey<LootTable> BLAZE_DROP = x.key.loot(x.mcLoc("entities/blaze"));
        public static final ResourceKey<LootTable> GHAST_DROP = x.key.loot(x.mcLoc("entities/ghast"));
        public static final ResourceKey<LootTable> MAGMACUBE_DROP = x.key.loot(x.mcLoc("entities/magma_cube"));
        public static final ResourceKey<LootTable> SILVERFISH_DROP = x.key.loot(x.mcLoc("entities/silverfish"));

        @Override
        protected void start() {
                addLootModifier("entities/creeper/sulfur_dust", SULFUR_DUST, CREEPER_DROP);
                addLootModifier("entities/blaze/sulfur_dust", SULFUR_DUST, BLAZE_DROP);
                addLootModifier("entities/ghast/sulfur_dust", SULFUR_DUST, GHAST_DROP);
                addLootModifier("entities/magma_cube/sulfur_dust", SULFUR_DUST, MAGMACUBE_DROP);

                addLootModifier("entities/silverfish/silicon_shard", SILICON_SHARD, SILVERFISH_DROP);
                
                addLootModifier("chests/slime_and_patina", PATINA_AND_SLIME,
                                BuiltInLootTables.ABANDONED_MINESHAFT,
                                BuiltInLootTables.SPAWN_BONUS_CHEST,
                                BuiltInLootTables.SIMPLE_DUNGEON);
        }

        public static abstract class LootModifier implements LootTableSubProvider, LootGenerator {

                private HolderLookup.Provider provider;
                private RegistryLookup<EntityType<?>> entities;

                public LootModifier(HolderLookup.Provider provider) {
                        this.provider = provider;
                        this.entities = this.provider.lookupOrThrow(Registries.ENTITY_TYPE);
                }

                public static SubProviderEntry[] compute() {
                        return new SubProviderEntry[] {
                                        new LootTableProvider.SubProviderEntry(Entities::new,
                                                        LootContextParamSets.ENTITY),
                                        new LootTableProvider.SubProviderEntry(Blocks::new,
                                                        LootContextParamSets.BLOCK),
                                        new LootTableProvider.SubProviderEntry(Chests::new,
                                                        LootContextParamSets.CHEST) };
                }

                public HolderLookup.Provider getProvider() {
                        return provider;
                }

                public RegistryLookup<EntityType<?>> getEntities() {
                        return entities;
                }

                public static class Entities extends LootModifier {

                        public Entities(HolderLookup.Provider r) {
                                super(r);
                        }

                        @Override
                        public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> c) {

                                c.accept(SULFUR_DUST,
                                                createSimpleItemTable(getProvider(), LibItems.SULFUR_DUST.get(), 2, 1));
                                c.accept(SILICON_SHARD,
                                                createSimpleItemTable(getProvider(), LibItems.SILICON_SHARD.get(),
                                                                UniformGenerator.between(1, 2),
                                                                UniformGenerator.between(1, 4)));

                        }
                }

                public static class Blocks extends LootModifier {

                        public Blocks(HolderLookup.Provider r) {
                                super(r);
                        }

                        @Override
                        public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> c) {

                        }
                }

                public static class Chests extends LootModifier {

                        public Chests(HolderLookup.Provider r) {
                                super(r);
                        }

                        @Override
                        public void generate(BiConsumer<ResourceKey<LootTable>, LootTable.Builder> c) {

                                c.accept(PATINA_AND_SLIME, LootTable.lootTable()
                                                .withPool(LootPool.lootPool().setRolls(UniformGenerator.between(1,
                                                                2))
                                                                .add(TagEntry.expandTag(
                                                                                Tags.Items.SLIME_BALLS)))
                                                .apply(SetItemCountFunction.setCount(
                                                                UniformGenerator.between(0, 2)))
                                                .apply(EnchantedCountIncreaseFunction.lootingMultiplier(
                                                                getProvider(),
                                                                UniformGenerator.between(0, 2))));

                        }

                }
        }

}
