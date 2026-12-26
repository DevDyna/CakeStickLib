package com.devdyna.cakesticklib.setup.registry;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import com.devdyna.cakesticklib.CakeStickLib;
import com.devdyna.cakesticklib.api.RegistryUtils;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;

public class LibTags {

        public static void register(IEventBus bus) {
                Blocks.register(bus);
                Items.register(bus);
        }

        public class Blocks {
                public static void register(IEventBus bus) {
                }

                public static final TagKey<Block> HARVESTABLE_BLACKLIST = RegistryUtils
                                .Tags.block(MODULE_ID, "harvestable/blacklist");

                // storage_blocks
                public static final TagKey<Block> STEEL_BLOCK = RegistryUtils
                                .Tags.block("c", "storage_blocks/steel");

                public static final TagKey<Block> ADVANCED_ALLOY_BLOCK = RegistryUtils
                                .Tags.block("c", "storage_blocks/advanced_alloy");

                public static final TagKey<Block> WROUGHT_IRON_BLOCK = RegistryUtils
                                .Tags.block("c", "storage_blocks/wrought_iron");

                public static final TagKey<Block> MINEABLE_WITH_GLASS_CUTTER = RegistryUtils
                                .Tags.block(MODULE_ID, "mineable/glass_cutter");

                public static final TagKey<Block> MINEABLE_WITH_CROOK = RegistryUtils
                                .Tags.block(MODULE_ID, "mineable/crook");

                public static final TagKey<Block> IGNORE_MINEABLE_WITH_CRAFTING_TOOLS = RegistryUtils
                                .Tags.block(MODULE_ID, "mineable/ignore_crafting_tools");

        }

        public class Items {

                public static void register(IEventBus bus) {
                }

                public static final TagKey<Item> HARVESTABLE_BLACKLIT = RegistryUtils
                                .Tags.item(MODULE_ID, "harvestable/blacklist");

                // sawdust
                public static final TagKey<Item> SAWDUST = RegistryUtils.Tags.item("c", "dusts/wood");
                public static final TagKey<Item> SAWDUST2 = RegistryUtils.Tags.item("c", "dusts/saw");
                // dusts
                public static final TagKey<Item> SULFUR_DUST = RegistryUtils.Tags.item("c", "dusts/sulfur");
                public static final TagKey<Item> GOLD_DUST = RegistryUtils.Tags.item("c", "dusts/gold");
                public static final TagKey<Item> IRON_DUST = RegistryUtils.Tags.item("c", "dusts/iron");
                public static final TagKey<Item> EMERALD_DUST = RegistryUtils.Tags.item("c", "dusts/emerald");
                public static final TagKey<Item> QUARTZ_DUST = RegistryUtils.Tags.item("c", "dusts/quartz");
                public static final TagKey<Item> DIAMOND_DUST = RegistryUtils.Tags.item("c", "dusts/diamond");
                public static final TagKey<Item> AMETHYST_DUST = RegistryUtils.Tags.item("c", "dusts/amethyst");
                public static final TagKey<Item> COPPER_DUST = RegistryUtils.Tags.item("c", "dusts/copper");
                public static final TagKey<Item> COAL_DUST = RegistryUtils.Tags.item("c", "dusts/coal");
                public static final TagKey<Item> CARBON_DUST = RegistryUtils.Tags.item("c", "dusts/carbon");
                public static final TagKey<Item> LAPIS_DUST = RegistryUtils.Tags.item("c", "dusts/lapis");
                public static final TagKey<Item> GLASS_DUST = RegistryUtils.Tags.item("c", "dusts/glass");
                // ingots
                public static final TagKey<Item> STEEL_INGOT = RegistryUtils.Tags.item("c", "ingots/steel");
                public static final TagKey<Item> ADVANCED_ALLOY_INGOT = RegistryUtils.Tags.item("c",
                                "ingots/advanced_alloy");
                public static final TagKey<Item> WROUGHT_IRON_INGOT = RegistryUtils.Tags.item("c", "ingots/wrought_iron");
                // nuggets
                public static final TagKey<Item> STEEL_NUGGET = RegistryUtils.Tags.item("c", "nuggets/steel");
                public static final TagKey<Item> ADVANCED_ALLOY_NUGGET = RegistryUtils.Tags.item("c",
                                "nuggets/advanced_alloy");
                public static final TagKey<Item> COPPER_NUGGET = RegistryUtils.Tags.item("c", "nuggets/copper");
                public static final TagKey<Item> WROUGHT_IRON_NUGGET = RegistryUtils.Tags.item("c",
                                "nuggets/wrought_iron");
                // foils
                public static final TagKey<Item> FOILS = RegistryUtils.Tags.item("c", "foils");
                public static final TagKey<Item> COPPER_FOIL = RegistryUtils.Tags.item("c", "foils/copper");
                public static final TagKey<Item> GOLD_FOIL = RegistryUtils.Tags.item("c", "foils/gold");
                public static final TagKey<Item> IRON_FOIL = RegistryUtils.Tags.item("c", "foils/iron");
                // plates
                public static final TagKey<Item> PLATES = RegistryUtils.Tags.item("c", "plates");
                public static final TagKey<Item> COPPER_PLATE = RegistryUtils.Tags.item("c", "plates/copper");
                public static final TagKey<Item> GOLD_PLATE = RegistryUtils.Tags.item("c", "plates/gold");
                public static final TagKey<Item> IRON_PLATE = RegistryUtils.Tags.item("c", "plates/iron");
                public static final TagKey<Item> STEEL_PLATE = RegistryUtils.Tags.item("c", "plates/steel");
                public static final TagKey<Item> COAL_PLATE = RegistryUtils.Tags.item("c", "plates/coal");
                public static final TagKey<Item> CARBON_PLATE = RegistryUtils.Tags.item("c", "plates/carbon");
                public static final TagKey<Item> ADVANCED_ALLOY_PLATE = RegistryUtils.Tags.item("c",
                                "plates/advanced_alloy");
                public static final TagKey<Item> WROUGHT_IRON_PLATE = RegistryUtils.Tags.item("c", "plates/wrought_iron");
                // plastic
                public static final TagKey<Item> PLASTIC = RegistryUtils.Tags.item("c", "plastic");
                public static final TagKey<Item> PLASTIC2 = RegistryUtils.Tags.item("c", "plastics");
                public static final TagKey<Item> PLASTIC_PLATE = RegistryUtils.Tags.item("c", "plates/plastic");
                public static final TagKey<Item> PLASTIC_PNEUMATICCRAFT = RegistryUtils.Tags.item("pneumaticcraft",
                                "plates/plastic_sheets");
                // silicon
                public static final TagKey<Item> GEMS_SILICON = RegistryUtils.Tags.item("c", "gems/silicon");
                public static final TagKey<Item> SILICON = RegistryUtils.Tags.item("c", "silicon");
                // gears
                public static final TagKey<Item> GEARS = RegistryUtils.Tags.item("c", "gears");
                public static final TagKey<Item> WOODEN_GEAR = RegistryUtils.Tags.item("c", "gears/wooden");
                public static final TagKey<Item> IRON_GEAR = RegistryUtils.Tags.item("c", "gears/iron");
                public static final TagKey<Item> GOLD_GEAR = RegistryUtils.Tags.item("c", "gears/gold");
                public static final TagKey<Item> COPPER_GEAR = RegistryUtils.Tags.item("c", "gears/copper");
                public static final TagKey<Item> STEEL_GEAR = RegistryUtils.Tags.item("c", "gears/steel");
                // coils
                public static final TagKey<Item> COILS = RegistryUtils.Tags.item("c", "coils");
                public static final TagKey<Item> COPPER_COIL = RegistryUtils.Tags.item("c", "coils/copper");
                public static final TagKey<Item> GOLD_COIL = RegistryUtils.Tags.item("c", "coils/gold");
                public static final TagKey<Item> IRON_COIL = RegistryUtils.Tags.item("c", "coils/iron");

                // storage_blocks
                public static final TagKey<Item> STEEL_BLOCK = RegistryUtils.Tags.item("c", "storage_blocks/steel");
                public static final TagKey<Item> ADVANCED_ALLOY_BLOCK = RegistryUtils.Tags.item("c",
                                "storage_blocks/advanced_alloy");
                public static final TagKey<Item> WROUGHT_IRON_BLOCK = RegistryUtils.Tags.item("c",
                                "storage_blocks/wrought_iron");
                //
                public static final TagKey<Item> ORE_DEPOSITS = RegistryUtils.Tags.item("c", "deposit");
                //
                public static final TagKey<Item> BATTERIES = RegistryUtils.Tags.item("c", "batteries");
                //
                public static final TagKey<Item> UPGRADES = RegistryUtils
                                .Tags.item(CakeStickLib.MODULE_ID, "upgrades");
                //
                public static final TagKey<Item> MOLDS = RegistryUtils
                                .Tags.item("c", "molds");
                //
                public static final TagKey<Item> ELECTRON_TUBES = RegistryUtils.Tags.item("c", "electron_tubes");
                //
                public static final TagKey<Item> OXIDIZER = RegistryUtils.Tags.item(CakeStickLib.MODULE_ID, "oxidizer");
                public static final TagKey<Item> WAXING = RegistryUtils.Tags.item(CakeStickLib.MODULE_ID, "waxing");
                //
                public static final TagKey<Item> METAL_NUGGETS = RegistryUtils.Tags.item("c", "metal_nuggets");
                //
                public static final TagKey<Item> FLOUR = RegistryUtils.Tags.item("c", "flour");
                //
                public static final TagKey<Item> CARBON_FIBER = RegistryUtils.Tags.item("c", "carbon_fiber");
                public static final TagKey<Item> CARBON_FIBER2 = RegistryUtils.Tags.item("c", "carbon_fibers");

                public static final TagKey<Item> WRITABLE_BOOKS = RegistryUtils.Tags.item("c", "writable_books");

                public static final TagKey<Item> TURN_INTO_DIRT_PATH = RegistryUtils.Tags.item(MODULE_ID,
                                "turn_into/dirt_path");
                public static final TagKey<Item> TURN_INTO_FARMLAND = RegistryUtils.Tags.item(MODULE_ID,
                                "turn_into/farmland");
                public static final TagKey<Item> TURN_INTO_DIRT = RegistryUtils.Tags.item(MODULE_ID, "turn_into/dirt");

                public static final TagKey<Item> TURN_INTO_MUD = RegistryUtils.Tags.item(MODULE_ID, "turn_into/mud");

                // stones pre-1.17 (overworld)
                public static final TagKey<Item> LEGACY_STONES = RegistryUtils.Tags.item(MODULE_ID, "legacy_stones");

                // only stones post-1.17
                public static final TagKey<Item> MODERN_STONES = RegistryUtils.Tags.item(MODULE_ID, "modern_stones");

                public static final TagKey<Item> RECYCLE_COPPER_1 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/1");
                public static final TagKey<Item> RECYCLE_COPPER_2 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/2");
                public static final TagKey<Item> RECYCLE_COPPER_3 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/3");
                public static final TagKey<Item> RECYCLE_COPPER_4 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/4");
                public static final TagKey<Item> RECYCLE_COPPER_5 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/5");
                public static final TagKey<Item> RECYCLE_COPPER_6 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/6");
                public static final TagKey<Item> RECYCLE_COPPER_7 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/7");
                public static final TagKey<Item> RECYCLE_COPPER_8 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/8");
                public static final TagKey<Item> RECYCLE_COPPER_9 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/copper/9");

                public static final TagKey<Item> RECYCLE_IRON_1 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/1");
                public static final TagKey<Item> RECYCLE_IRON_2 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/2");
                public static final TagKey<Item> RECYCLE_IRON_3 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/3");
                public static final TagKey<Item> RECYCLE_IRON_4 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/4");
                public static final TagKey<Item> RECYCLE_IRON_5 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/5");
                public static final TagKey<Item> RECYCLE_IRON_6 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/6");
                public static final TagKey<Item> RECYCLE_IRON_7 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/7");
                public static final TagKey<Item> RECYCLE_IRON_8 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/8");
                public static final TagKey<Item> RECYCLE_IRON_9 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/iron/9");

                public static final TagKey<Item> RECYCLE_GOLD_1 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/1");
                public static final TagKey<Item> RECYCLE_GOLD_2 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/2");
                public static final TagKey<Item> RECYCLE_GOLD_3 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/3");
                public static final TagKey<Item> RECYCLE_GOLD_4 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/4");
                public static final TagKey<Item> RECYCLE_GOLD_5 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/5");
                public static final TagKey<Item> RECYCLE_GOLD_6 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/6");
                public static final TagKey<Item> RECYCLE_GOLD_7 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/7");
                public static final TagKey<Item> RECYCLE_GOLD_8 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/8");
                public static final TagKey<Item> RECYCLE_GOLD_9 = RegistryUtils.Tags.item(MODULE_ID,
                                "recipe_recycle/gold/9");

                public static final TagKey<Item> VARIANT_COBBLESTONE = RegistryUtils.Tags.item("c",
                                "variants/stone/cobbled");
                public static final TagKey<Item> VARIANT_COBBLED_DEEPSLATE = RegistryUtils.Tags.item("c",
                                "variants/deepslate/cobbled");

                public static final TagKey<Item> VARIANT_STONE = RegistryUtils.Tags.item("c", "variants/stone/plain");
                public static final TagKey<Item> VARIANT_DIORITE = RegistryUtils.Tags.item("c", "variants/diorite/plain");
                public static final TagKey<Item> VARIANT_ANDESITE = RegistryUtils.Tags.item("c",
                                "variants/andesite/plain");
                public static final TagKey<Item> VARIANT_GRANITE = RegistryUtils.Tags.item("c", "variants/granite/plain");
                public static final TagKey<Item> VARIANT_TUFF = RegistryUtils.Tags.item("c", "variants/tuff/plain");
                public static final TagKey<Item> VARIANT_DEEPSLATE = RegistryUtils.Tags.item("c",
                                "variants/deepslate/plain");

                // TODO polished / bricks / tiles / smooth tags?
                // TODO wood variants?

                public static final TagKey<Item> TOOLS_MINING_CRAFTING = RegistryUtils.Tags.item(MODULE_ID,
                                "tools/crafting");

                public static final TagKey<Item> TOOLS_LEAVES_DROP_INCREASE = RegistryUtils.Tags.item(MODULE_ID,
                                "tools/leaves_drop_increase");

                // dev only
                public static final TagKey<Item> REQUIRE_MODS = RegistryUtils.Tags.item(MODULE_ID,
                                "require_mods");

                public static final TagKey<Item> REQUIRE_VINTAGE_TECH = RegistryUtils.Tags.item(MODULE_ID,
                                "require/vintage_tech");

                public static final TagKey<Item> REQUIRE_SYNERGY_MACHINES = RegistryUtils.Tags.item(MODULE_ID,
                                "require/synergy_machines");
                // wait , is this a spoiler ?!
                public static final TagKey<Item> REQUIRE_ALCHEMIA = RegistryUtils.Tags.item(MODULE_ID,
                                "require/alchemia");

        }

}
