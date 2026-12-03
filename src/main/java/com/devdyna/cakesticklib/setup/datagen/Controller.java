package com.devdyna.cakesticklib.setup.datagen;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

import com.devdyna.cakesticklib.api.utils.ArrayUtils;
import com.devdyna.cakesticklib.setup.datagen.client.*;
import com.devdyna.cakesticklib.setup.datagen.server.*;
import com.devdyna.cakesticklib.setup.datagen.server.DataAdvancement.DataAdvancementGenerator;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.DataGenerator.PackGenerator;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = MODULE_ID)
public class Controller {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client e) {
        DataGenerator g = e.getGenerator();
        CompletableFuture<HolderLookup.Provider> pr = e.getLookupProvider();
        PackGenerator v = g.getVanillaPack(true);

        // client

        v.addProvider(DataLang::new);
        v.addProvider(DataModel::new);

        // server

        

        e.createBlockAndItemTags(DataBlockTag::new, DataItemTag::new);

        v.addProvider(o -> new DataAdvancement(o, pr, List.of(new DataAdvancementGenerator())));

        v.addProvider(o -> new LootTableProvider(o, Set.of(), // maybe i will see me here on future , ANYWAY not today!
                ArrayUtils.concat(List.of(
                        new LootTableProvider.SubProviderEntry(DataLootBlock::new, LootContextParamSets.BLOCK),
                        new LootTableProvider.SubProviderEntry(DataLootEntity::new, LootContextParamSets.ENTITY),
                        new LootTableProvider.SubProviderEntry(DataLootChest::new, LootContextParamSets.CHEST)),
                        DataGlobalLootModifier.LootModifier.compute()),
                pr));

        v.addProvider(o -> new DataRecipe.RecipeRunner(o, pr));

        e.createProvider(DataGlobalLootModifier::new);

    }

}