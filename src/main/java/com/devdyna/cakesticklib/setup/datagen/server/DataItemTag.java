package com.devdyna.cakesticklib.setup.datagen.server;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.concurrent.CompletableFuture;

import com.devdyna.cakesticklib.api.RegistryUtils;
import com.devdyna.cakesticklib.setup.registry.*;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

public class DataItemTag extends ItemTagsProvider {

        public DataItemTag(PackOutput output, CompletableFuture<Provider> lookupProvider,
                        CompletableFuture<TagsProvider.TagLookup<Block>> blocks) {
                super(output, lookupProvider, MODULE_ID);
        }

        @Override
        protected void addTags(Provider p) {

                tag(LibTags.Items.OXIDIZER)
                                .add(LibItems.REDSTONE_ACID.get());

                tag(LibTags.Items.WAXING)
                                .add(LibItems.HONEY_SOLUTION.get(), Items.HONEYCOMB);

                tag(Tags.Items.DUSTS).add(RegistryUtils.getItems(LibItems.zDusts));

                tag(LibTags.Items.AMETHYST_DUST).add(LibItems.AMETHYST_DUST.get());
                tag(LibTags.Items.COAL_DUST).add(LibItems.CARBON_DUST.get());
                tag(LibTags.Items.CARBON_DUST).add(LibItems.CARBON_DUST.get());
                tag(LibTags.Items.COPPER_DUST).add(LibItems.COPPER_DUST.get());
                tag(LibTags.Items.DIAMOND_DUST).add(LibItems.DIAMOND_DUST.get());
                tag(LibTags.Items.EMERALD_DUST).add(LibItems.EMERALD_DUST.get());
                tag(LibTags.Items.GOLD_DUST).add(LibItems.GOLD_DUST.get());
                tag(LibTags.Items.IRON_DUST).add(LibItems.IRON_DUST.get());
                tag(LibTags.Items.LAPIS_DUST).add(LibItems.LAPIS_DUST.get());
                tag(LibTags.Items.QUARTZ_DUST).add(LibItems.QUARTZ_DUST.get());
                tag(LibTags.Items.GLASS_DUST).add(LibItems.GLASS_DUST.get());

                tag(LibTags.Items.SULFUR_DUST)
                                .add(LibItems.SULFUR_DUST.get());

                tag(LibTags.Items.SAWDUST)
                                .add(LibItems.SAWDUST.get())
                                .addOptionalTag(LibTags.Items.SAWDUST2);

                tag(ItemTags.PIGLIN_LOVED)
                                .addOptionalTags(
                                                LibTags.Items.GOLD_COIL,
                                                LibTags.Items.GOLD_DUST,
                                                LibTags.Items.GOLD_FOIL,
                                                LibTags.Items.GOLD_GEAR,
                                                LibTags.Items.GOLD_GEAR,
                                                LibTags.Items.GOLD_PLATE);

                tag(LibTags.Items.METAL_NUGGETS)
                                .addOptionalTag(Tags.Items.NUGGETS);

                tag(Tags.Items.SLIME_BALLS)
                                .add(LibItems.PATINA.get());

                tag(Tags.Items.INGOTS)
                                .add(RegistryUtils.getItems(LibItems.zIngots));

                tag(Tags.Items.NUGGETS)
                                .add(RegistryUtils.getItems(LibItems.zNuggets));

                tag(LibTags.Items.WROUGHT_IRON_INGOT).add(LibItems.WROUGHT_IRON_INGOT.get());
                tag(LibTags.Items.STEEL_INGOT).add(LibItems.STEEL_INGOT.get());
                tag(LibTags.Items.ADVANCED_ALLOY_INGOT).add(LibItems.ADVANCED_ALLOY_INGOT.get());
                tag(LibTags.Items.STEEL_NUGGET).add(LibItems.STEEL_NUGGET.get());
                tag(LibTags.Items.WROUGHT_IRON_NUGGET).add(LibItems.WROUGHT_IRON_NUGGET.get());
                tag(LibTags.Items.ADVANCED_ALLOY_NUGGET).add(LibItems.ADVANCED_ALLOY_NUGGET.get());

                tag(LibTags.Items.FOILS)
                                .add(RegistryUtils.getItems(LibItems.zFoils));

                tag(LibTags.Items.COPPER_FOIL).add(LibItems.COPPER_FOIL.get());
                tag(LibTags.Items.GOLD_FOIL).add(LibItems.GOLD_FOIL.get());
                tag(LibTags.Items.IRON_FOIL).add(LibItems.IRON_FOIL.get());

                tag(LibTags.Items.PLATES)
                                .add(RegistryUtils.getItems(LibItems.zPlates));

                tag(LibTags.Items.WROUGHT_IRON_PLATE).add(LibItems.WROUGHT_IRON_PLATE.get());
                tag(LibTags.Items.COAL_PLATE).add(LibItems.CARBON_PLATE.get());
                tag(LibTags.Items.COPPER_PLATE).add(LibItems.COPPER_PLATE.get());
                tag(LibTags.Items.GOLD_PLATE).add(LibItems.GOLD_PLATE.get());
                tag(LibTags.Items.IRON_PLATE).add(LibItems.IRON_PLATE.get());
                tag(LibTags.Items.STEEL_PLATE).add(LibItems.STEEL_PLATE.get());
                tag(LibTags.Items.ADVANCED_ALLOY_PLATE).add(LibItems.ADVANCED_ALLOY_PLATE.get());

                tag(LibTags.Items.PLASTIC).add(LibItems.PLASTIC.get())
                                .addOptionalTags(LibTags.Items.PLASTIC2, LibTags.Items.PLASTIC_PLATE,
                                                LibTags.Items.PLASTIC_PNEUMATICCRAFT);
                tag(LibTags.Items.PLASTIC2).add(LibItems.PLASTIC.get())
                                .addOptionalTags(LibTags.Items.PLASTIC, LibTags.Items.PLASTIC_PLATE,
                                                LibTags.Items.PLASTIC_PNEUMATICCRAFT);
                tag(LibTags.Items.PLASTIC_PLATE).add(LibItems.PLASTIC.get())
                                .addOptionalTags(LibTags.Items.PLASTIC, LibTags.Items.PLASTIC2,
                                                LibTags.Items.PLASTIC_PNEUMATICCRAFT);
                tag(LibTags.Items.PLASTIC_PNEUMATICCRAFT).add(LibItems.PLASTIC.get())
                                .addOptionalTags(LibTags.Items.PLASTIC, LibTags.Items.PLASTIC2,
                                                LibTags.Items.PLASTIC_PLATE);

                tag(Tags.Items.GEMS).add(LibItems.SILICON_GEM.get());

                tag(LibTags.Items.GEMS_SILICON).add(LibItems.SILICON_GEM.get());

                tag(LibTags.Items.SILICON).add(LibItems.SILICON_GEM.get());

                tag(LibTags.Items.GEARS).add(RegistryUtils.getItems(LibItems.zGears));
                tag(LibTags.Items.WOODEN_GEAR).add(LibItems.WOODEN_GEAR.get());
                tag(LibTags.Items.COPPER_GEAR).add(LibItems.COPPER_GEAR.get());
                tag(LibTags.Items.GOLD_GEAR).add(LibItems.GOLD_GEAR.get());
                tag(LibTags.Items.IRON_GEAR).add(LibItems.IRON_GEAR.get());
                tag(LibTags.Items.STEEL_GEAR).add(LibItems.STEEL_GEAR.get());

                tag(LibTags.Items.COILS)
                                .add(RegistryUtils.getItems(LibItems.zCoils));

                tag(LibTags.Items.COPPER_COIL).add(LibItems.COPPER_COIL.get());
                tag(LibTags.Items.GOLD_COIL).add(LibItems.GOLD_COIL.get());
                tag(LibTags.Items.IRON_COIL).add(LibItems.IRON_COIL.get());

                tag(LibTags.Items.UPGRADES)
                                .add(RegistryUtils.getItems(LibItems.zUpgrades));

                tag(LibTags.Items.MOLDS)
                                .add(RegistryUtils.getItems(LibItems.zMolds));

                tag(Tags.Items.STORAGE_BLOCKS)
                                .add(LibBlocks.ADVANCED_ALLOY_BLOCK.get().asItem(),
                                                LibBlocks.STEEL_BLOCK.get().asItem(),
                                                LibBlocks.WROUGHT_IRON_BLOCK.get().asItem());

                tag(LibTags.Items.ADVANCED_ALLOY_BLOCK)
                                .add(LibBlocks.ADVANCED_ALLOY_BLOCK.get().asItem());

                tag(LibTags.Items.STEEL_BLOCK)
                                .add(LibBlocks.STEEL_BLOCK.get().asItem());

                tag(LibTags.Items.WROUGHT_IRON_BLOCK)
                                .add(LibBlocks.WROUGHT_IRON_BLOCK.get().asItem());

                tag(LibTags.Items.ORE_DEPOSITS)
                                .add(RegistryUtils.getItems(LibItems.zDeposits));

                tag(LibTags.Items.BATTERIES)
                                .add(LibItems.GREEN_BATTERY.get(), LibItems.BLUE_BATTERY.get());

                tag(LibTags.Items.CARBON_FIBER)
                                .addOptionalTag(LibTags.Items.CARBON_FIBER2)
                                .add(LibItems.CARBON_FIBER.get());

                tag(LibTags.Items.CARBON_FIBER2)
                                .addOptionalTag(LibTags.Items.CARBON_FIBER)
                                .add(LibItems.CARBON_FIBER.get());

                tag(LibTags.Items.FLOUR)
                                .add(LibItems.FLOUR.get());

                tag(LibTags.Items.ELECTRON_TUBES)
                                .add(LibItems.ELECTRON_TUBE.get());

                tag(Tags.Items.TOOLS_WRENCH)
                                .add(LibItems.WRENCH.get());

                tag(LibTags.Items.HARVESTABLE_BLACKLIT)
                                .add(Items.BONE_MEAL, Items.DEBUG_STICK);

                tag(LibTags.Items.WRITABLE_BOOKS)
                                .add(Items.WRITABLE_BOOK, Items.WRITTEN_BOOK);

                tag(LibTags.Items.TURN_INTO_DIRT_PATH)
                                .add(Items.ROOTED_DIRT, Items.COARSE_DIRT, Items.DIRT, Items.GRASS_BLOCK, Items.PODZOL,
                                                Items.MYCELIUM);

                tag(LibTags.Items.TURN_INTO_FARMLAND)
                                .add(Items.DIRT, Items.GRASS_BLOCK, Items.DIRT_PATH);

                tag(LibTags.Items.TURN_INTO_DIRT)
                                .add(Items.ROOTED_DIRT, Items.COARSE_DIRT, Items.DIRT_PATH);

                tag(LibTags.Items.TURN_INTO_MUD)
                                .add(Items.COARSE_DIRT, Items.DIRT, Items.ROOTED_DIRT);

                tag(LibTags.Items.RECYCLE_COPPER_1).add(
                                Items.COPPER_SHOVEL,
                                Items.COPPER_SPEAR)
                                .addTags(LibTags.Items.COPPER_PLATE,
                                                LibTags.Items.COPPER_COIL,
                                                LibTags.Items.COPPER_FOIL,
                                                LibTags.Items.COPPER_DUST);

                tag(LibTags.Items.RECYCLE_COPPER_2).add(
                                Items.COPPER_HOE,
                                Items.COPPER_SWORD,
                                Items.COPPER_DOOR);

                tag(LibTags.Items.RECYCLE_COPPER_3).add(
                                Items.COPPER_PICKAXE,
                                Items.COPPER_AXE);

                tag(LibTags.Items.RECYCLE_COPPER_4).add(
                                Items.COPPER_BOOTS,
                                Items.COPPER_TRAPDOOR)
                                .addTags(LibTags.Items.COPPER_GEAR);

                tag(LibTags.Items.RECYCLE_COPPER_5).add(
                                Items.COPPER_HELMET);

                tag(LibTags.Items.RECYCLE_COPPER_6).add(
                                Items.COPPER_HORSE_ARMOR);

                tag(LibTags.Items.RECYCLE_COPPER_7).add(
                                Items.COPPER_LEGGINGS);

                tag(LibTags.Items.RECYCLE_COPPER_8).add(
                                Items.COPPER_CHESTPLATE);

                tag(LibTags.Items.RECYCLE_COPPER_9).add(
                                Items.COPPER_NAUTILUS_ARMOR);

                tag(LibTags.Items.RECYCLE_IRON_1).add(
                                Items.SHIELD,
                                Items.IRON_SHOVEL,
                                Items.IRON_SPEAR)
                                .addTags(LibTags.Items.IRON_PLATE,
                                                LibTags.Items.IRON_COIL,
                                                LibTags.Items.IRON_FOIL,
                                                LibTags.Items.IRON_DUST);

                tag(LibTags.Items.RECYCLE_IRON_2).add(
                                Items.IRON_HOE,
                                Items.SHEARS,
                                Items.IRON_SWORD,
                                Items.IRON_DOOR,
                                Items.HEAVY_WEIGHTED_PRESSURE_PLATE);

                tag(LibTags.Items.RECYCLE_IRON_3).add(
                                Items.BUCKET,
                                Items.IRON_PICKAXE,
                                Items.IRON_AXE);

                tag(LibTags.Items.RECYCLE_IRON_4).add(
                                Items.IRON_BOOTS,
                                Items.IRON_TRAPDOOR)
                                .addTags(LibTags.Items.IRON_GEAR);

                tag(LibTags.Items.RECYCLE_IRON_5).add(
                                Items.IRON_HELMET);

                tag(LibTags.Items.RECYCLE_IRON_6).add(
                                Items.IRON_HORSE_ARMOR);

                tag(LibTags.Items.RECYCLE_IRON_7).add(
                                Items.IRON_LEGGINGS);

                tag(LibTags.Items.RECYCLE_IRON_8).add(
                                Items.IRON_CHESTPLATE);

                tag(LibTags.Items.RECYCLE_IRON_9).add(
                                Items.IRON_NAUTILUS_ARMOR);

                tag(LibTags.Items.RECYCLE_GOLD_1).add(
                                Items.GOLDEN_SHOVEL,
                                Items.GOLDEN_SPEAR)
                                .addTags(LibTags.Items.GOLD_PLATE,
                                                LibTags.Items.GOLD_COIL,
                                                LibTags.Items.GOLD_FOIL,
                                                LibTags.Items.GOLD_DUST);

                tag(LibTags.Items.RECYCLE_GOLD_2).add(
                                Items.GOLDEN_HOE,
                                Items.GOLDEN_SWORD,
                                Items.LIGHT_WEIGHTED_PRESSURE_PLATE);

                tag(LibTags.Items.RECYCLE_GOLD_3).add(
                                Items.GOLDEN_PICKAXE,
                                Items.GOLDEN_AXE);

                tag(LibTags.Items.RECYCLE_GOLD_4).add(
                                Items.GOLDEN_BOOTS)
                                .addTags(LibTags.Items.GOLD_GEAR);

                tag(LibTags.Items.RECYCLE_GOLD_5).add(
                                Items.GOLDEN_HELMET);

                tag(LibTags.Items.RECYCLE_GOLD_6).add(
                                Items.GOLDEN_HORSE_ARMOR);

                tag(LibTags.Items.RECYCLE_GOLD_7).add(
                                Items.GOLDEN_LEGGINGS);

                tag(LibTags.Items.RECYCLE_GOLD_8).add(
                                Items.GOLDEN_CHESTPLATE);

                tag(LibTags.Items.RECYCLE_GOLD_9).add(
                                Items.GOLDEN_NAUTILUS_ARMOR);

                tag(LibTags.Items.LEGACY_STONES).add(Items.STONE, Items.DIORITE, Items.ANDESITE, Items.GRANITE);

                tag(LibTags.Items.MODERN_STONES).add(Items.DEEPSLATE, Items.TUFF);

                tag(LibTags.Items.VARIANT_ANDESITE)
                                .add(
                                                Items.ANDESITE,
                                                Items.ANDESITE_SLAB,
                                                Items.ANDESITE_STAIRS,
                                                Items.ANDESITE_WALL);

                tag(LibTags.Items.VARIANT_DIORITE)
                                .add(
                                                Items.DIORITE,
                                                Items.DIORITE_SLAB,
                                                Items.DIORITE_STAIRS,
                                                Items.DIORITE_WALL);

                tag(LibTags.Items.VARIANT_GRANITE)
                                .add(
                                                Items.GRANITE,
                                                Items.GRANITE_SLAB,
                                                Items.GRANITE_STAIRS,
                                                Items.GRANITE_WALL);

                tag(LibTags.Items.VARIANT_STONE)
                                .add(
                                                Items.STONE,
                                                Items.STONE_SLAB,
                                                Items.STONE_STAIRS);

                tag(LibTags.Items.VARIANT_COBBLESTONE)
                                .add(
                                                Items.COBBLESTONE,
                                                Items.COBBLESTONE_SLAB,
                                                Items.COBBLESTONE_STAIRS,
                                                Items.COBBLESTONE_WALL);

                tag(LibTags.Items.VARIANT_DEEPSLATE)
                                .add(
                                                Items.DEEPSLATE);

                tag(LibTags.Items.VARIANT_COBBLED_DEEPSLATE)
                                .add(
                                                Items.COBBLED_DEEPSLATE,
                                                Items.COBBLED_DEEPSLATE_SLAB,
                                                Items.COBBLED_DEEPSLATE_STAIRS,
                                                Items.COBBLED_DEEPSLATE_WALL);

                tag(LibTags.Items.VARIANT_TUFF)
                                .add(
                                                Items.TUFF,
                                                Items.TUFF_SLAB,
                                                Items.TUFF_STAIRS,
                                                Items.TUFF_WALL);

                tag(LibTags.Items.TOOLS_MINING_CRAFTING)
                                .add(LibItems.HAMMER.get(), LibItems.SAW.get(), LibItems.WOODEN_CROOK.get());

                tag(LibTags.Items.TOOLS_LEAVES_DROP_INCREASE)
                                .add(LibItems.WOODEN_CROOK.get());

                tag(ItemTags.MINING_ENCHANTABLE)
                                .addTags(LibTags.Items.TOOLS_MINING_CRAFTING, LibTags.Items.TOOLS_LEAVES_DROP_INCREASE);

                tag(ItemTags.DURABILITY_ENCHANTABLE)
                                .add(LibItems.REDSTONE_ACID.get(), LibItems.HONEY_SOLUTION.get())
                                .addTags(LibTags.Items.TOOLS_MINING_CRAFTING, LibTags.Items.TOOLS_LEAVES_DROP_INCREASE);

                tag(ItemTags.MINING_LOOT_ENCHANTABLE)
                                .addTags(LibTags.Items.TOOLS_MINING_CRAFTING, LibTags.Items.TOOLS_LEAVES_DROP_INCREASE);

                tag(ItemTags.VANISHING_ENCHANTABLE)
                                .add(LibItems.REDSTONE_ACID.get(), LibItems.HONEY_SOLUTION.get())
                                .addTags(LibTags.Items.TOOLS_MINING_CRAFTING, LibTags.Items.TOOLS_LEAVES_DROP_INCREASE);

                tag(LibTags.Items.REQUIRE_MODS)
                                .addTags(LibTags.Items.REQUIRE_SYNERGY_MACHINES,
                                                LibTags.Items.REQUIRE_VINTAGE_TECH);

                tag(LibTags.Items.REQUIRE_SYNERGY_MACHINES)
                                .addTag(LibTags.Items.UPGRADES)
                                .addTag(LibTags.Items.MOLDS)
                                .add(LibItems.PLASTIC.get());

                tag(LibTags.Items.REQUIRE_VINTAGE_TECH).add();
                
                tag(LibTags.Items.REQUIRE_ALCHEMIA).add();

        }

}
