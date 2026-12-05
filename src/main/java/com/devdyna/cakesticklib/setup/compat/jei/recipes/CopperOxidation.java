package com.devdyna.cakesticklib.setup.compat.jei.recipes;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.devdyna.cakesticklib.api.utils.OxidationStatus;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.registry.LibTags;

import net.minecraft.core.Holder.Reference;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper;
import net.neoforged.neoforge.common.DataMapHooks;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

public record CopperOxidation(OxidationStatus oxidationType, Ingredient catalyst, Block input, Block output,
                        boolean isCopper) {

                public static final List<Block> OXIDIZABLES = x.getBlocks(NeoForgeDataMaps.OXIDIZABLES)
                                .stream()
                                .filter(Optional::isPresent)
                                .map(Optional::get)
                                .map(Reference::value).toList();

                public static final List<Block> WAXABLES = x.getBlocks(NeoForgeDataMaps.WAXABLES)
                                .stream()
                                .filter(Optional::isPresent)
                                .map(Optional::get)
                                .map(Reference::value).toList();

                public static final List<CopperOxidation> all() {

                        List<CopperOxidation> recipes = new ArrayList<>();

                        for (var wax : WAXABLES) {

                                recipes.add(new CopperOxidation(
                                                OxidationStatus.WAXING,
                                                x.itemIngredient(BuiltInRegistries.ITEM
                                                                .getOrThrow(LibTags.Items.WAXING)),
                                                wax, DataMapHooks.getBlockWaxed(wax), wax instanceof WeatheringCopper));

                                recipes.add(new CopperOxidation(
                                                OxidationStatus.UNWAXING,
                                                x.itemIngredient(BuiltInRegistries.ITEM.getOrThrow(ItemTags.AXES)),
                                                DataMapHooks.getBlockWaxed(wax), wax, wax instanceof WeatheringCopper));

                        }

                        for (var ox : OXIDIZABLES) {

                                recipes.add(new CopperOxidation(
                                                OxidationStatus.OXIDIZING,
                                                x.itemIngredient(BuiltInRegistries.ITEM
                                                                .getOrThrow(LibTags.Items.OXIDIZER)),
                                                ox, DataMapHooks.getNextOxidizedStage(ox),
                                                ox instanceof WeatheringCopper));

                                recipes.add(new CopperOxidation(
                                                OxidationStatus.SCRAPPING,
                                                x.itemIngredient(BuiltInRegistries.ITEM.getOrThrow(ItemTags.AXES)),
                                                DataMapHooks.getNextOxidizedStage(ox), ox,
                                                ox instanceof WeatheringCopper));

                        }

                        return recipes;
                }

        }