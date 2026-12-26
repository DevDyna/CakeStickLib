
package com.devdyna.cakesticklib.setup;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import com.devdyna.cakesticklib.api.config.ConfigBuilder;
import com.devdyna.cakesticklib.api.utils.ModAddonUtil;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec.BooleanValue;
import net.neoforged.neoforge.common.ModConfigSpec.IntValue;

public class Config {

        private static final ConfigBuilder CONFIG = ConfigBuilder.of(MODULE_ID);

        public static final ConfigBuilder.Getter GETTER;

        private static final String LAZINESS = "This config key is mainly used from other mods otherwise it doesn't affect anything\n\n";

        public static void register(ModContainer c) {
                CONFIG.register(ModConfig.Type.SERVER, c);
        }

        static {

                CONFIG.push("extra", "Gameplay Additions");

                CONFIG.push("events", "Events");

                CONFIG.keyBoolean(
                                Ids.HARVESTABLE_ACTION,
                                "Harvestable Action",
                                "Player can right-click on crops to collect instead of breaking"
                                                + "\nIf detected Farmers Delight it will turn off by default",
                                !ModAddonUtil.checkMod("farmersdelight"));

                CONFIG.keyBoolean(
                                Ids.ENDER_EYE_RETURN_EVENT,
                                "Ender Eye Return Event",
                                "End Portal Frame can be interacted with to remove Eye of Ender",
                                true);

                CONFIG.keyBoolean(
                                Ids.COPPER_SCRAPPING_EVENT,
                                "Patina Drop Event",
                                "Patina and other items will drop when scrapping specific oxidized copper blocks",
                                true);

                CONFIG.keyBoolean(
                                Ids.STRIPPABLE,
                                "Stripping Drop Event",
                                "Items will drop when stripping specific blocks",
                                true);

                CONFIG.keyBoolean(
                                Ids.REDSTONE_ACID_EVENT,
                                "Redstone Acid Event",
                                "Redstone Acid can be used to increase a stage of oxidation at the copper block clicked",
                                true);

                CONFIG.keyBoolean(
                                Ids.HONEY_SOLUTION_EVENT,
                                "Honey Solution Event",
                                "Honey Solution can be used to wax copper blocks clicked",
                                true);

                CONFIG.keyBoolean(
                                Ids.CROOK_DROP_EVENT,
                                "Crook Item Event",
                                "Leaves drop more items when broken with a crook item",
                                true);

                CONFIG.keyBoolean(
                                Ids.MINED_RETURN_CRAFT_EVENT,
                                "Tool In-World Crafting Event",
                                "Mined blocks with specific tools will return the crafted result instead of the dropped",
                                true);

                CONFIG.pop();

                CONFIG.keyInt(
                                Ids.TREE_CUTTING_LIMIT,
                                "Tree Cutting Limit",
                                LAZINESS + "Max number of harvestable blocks for each interaction",
                                2048, 0, Integer.MAX_VALUE);

                CONFIG.keyBoolean(
                                Ids.DISABLE_RESOURCE_MOD_CHECK,
                                "Disable Unobtainable Warning",
                                "Disable the warning tooltip on specific unobtainable item ingredients",
                                false);

                CONFIG.pop();

                CONFIG.push("upgrades", "Modular Upgrades Settings");

                CONFIG.push("modifiers", "Machine Modifiers");

                CONFIG.keyInt(
                                Ids.MACHINE_MAX_SPEED_UPGRADES_TYPE,
                                "Maximal Speed Modifiers",
                                LAZINESS + "Max Speed Increaser Upgrade Types usable for each machine",
                                4, 0, 16);

                CONFIG.keyInt(
                                Ids.MACHINE_MAX_ENERGY_UPGRADES_TYPE,
                                "Maximal Energy Modifiers",
                                LAZINESS + "Max Energy Efficiency Upgrade Types usable for each machine",
                                16, 0, 16);

                CONFIG.keyInt(
                                Ids.MACHINE_MAX_LUCK_UPGRADES_TYPE,
                                "Maximal Luck Modifiers",
                                LAZINESS + "Max Secondary Output Increaser Upgrade Types usable for each machine",
                                4, 0, 16);

                CONFIG.keyInt(
                                Ids.MACHINE_MAX_FLUID_UPGRADES_TYPE,
                                "Maximal Fluid Modifiers",
                                LAZINESS + "Max Fluid Efficiency Upgrade Types usable for each machine",
                                4, 0, 16);

                CONFIG.pop();

                CONFIG.push("limits", "Machine Limits");
                CONFIG.keyInt(
                                Ids.MACHINE_MINIMAL_TICK_DELAY,
                                "Minimal Tick Rate",
                                LAZINESS + "Minimal tick delay based on upgrade installed",
                                1, 0, Integer.MAX_VALUE);

                CONFIG.keyInt(
                                Ids.MACHINE_MINIMAL_FE_COST,
                                "Minimal FE Cost",
                                LAZINESS + "Minimal Energy cost based on upgrade installed",
                                5, 0, Integer.MAX_VALUE);

                CONFIG.keyInt(
                                Ids.MACHINE_MINIMAL_FLUID_COST,
                                "Minimal Fluid Cost",
                                LAZINESS + "Minimal Fluid cost based on upgrade installed",
                                1, 0, Integer.MAX_VALUE);

                CONFIG.keyInt(
                                Ids.MACHINE_MAXIMAL_LUCK,
                                "Maximal Luck",
                                LAZINESS + "Maximal Secondary Chance based on upgrade installed",
                                100, 0, 100);
                CONFIG.pop();

                CONFIG.pop();

                GETTER = CONFIG.getter();
        }

        public static final class Ids {

                public static final String HARVESTABLE_ACTION = "harvestable_action";
                public static final String TREE_CUTTING_LIMIT = "tree_cutting_limit";
                public static final String ENDER_EYE_RETURN_EVENT = "ender_eye_return";
                public static final String COPPER_SCRAPPING_EVENT = "patina_drop";
                public static final String STRIPPABLE = "strip_blocks";
                public static final String REDSTONE_ACID_EVENT = "redstone_acid_oxide";
                public static final String HONEY_SOLUTION_EVENT = "honey_solution_wax";
                public static final String CROOK_DROP_EVENT = "crook_drop_event";
                public static final String MINED_RETURN_CRAFT_EVENT = "mined_return_craft_event";
                public static final String DISABLE_RESOURCE_MOD_CHECK = "disable_unobtainable_warning";

                public static final String MACHINE_MAX_SPEED_UPGRADES_TYPE = "max_speed_upgrades";
                public static final String MACHINE_MAX_ENERGY_UPGRADES_TYPE = "max_energy_upgrades";
                public static final String MACHINE_MAX_LUCK_UPGRADES_TYPE = "max_luck_upgrades";
                public static final String MACHINE_MAX_FLUID_UPGRADES_TYPE = "max_fluid_upgrades";
                public static final String MACHINE_MINIMAL_TICK_DELAY = "min_tick_rate";
                public static final String MACHINE_MINIMAL_FE_COST = "min_fe_cost";
                public static final String MACHINE_MINIMAL_FLUID_COST = "min_mb_cost";
                public static final String MACHINE_MAXIMAL_LUCK = "max_luck";
        }

        // deprecated

        @Deprecated
        public static final BooleanValue HARVESTABLE_ACTION = GETTER.getBoolean(Ids.HARVESTABLE_ACTION);

        @Deprecated
        public static final IntValue TREE_CUTTING_LIMIT = GETTER.getInt(Ids.TREE_CUTTING_LIMIT);

        @Deprecated
        public static final BooleanValue ENDER_EYE_RETURN_EVENT = GETTER.getBoolean(Ids.ENDER_EYE_RETURN_EVENT);

        @Deprecated
        public static final BooleanValue COPPER_SCRAPPING_EVENT = GETTER.getBoolean(Ids.COPPER_SCRAPPING_EVENT);

        @Deprecated
        public static final BooleanValue WOOD_STRIPPABLE_EVENT = GETTER.getBoolean(Ids.STRIPPABLE);

        @Deprecated
        public static final BooleanValue REDSTONE_ACID_EVENT = GETTER.getBoolean(Ids.REDSTONE_ACID_EVENT);

        @Deprecated
        public static final BooleanValue HONEY_SOLUTION_EVENT = GETTER.getBoolean(Ids.HONEY_SOLUTION_EVENT);

        @Deprecated
        public static final BooleanValue CROOK_DROP_EVENT = GETTER.getBoolean(Ids.CROOK_DROP_EVENT);

        @Deprecated
        public static final BooleanValue MINED_RETURN_CRAFT_EVENT = GETTER.getBoolean(Ids.MINED_RETURN_CRAFT_EVENT);

        @Deprecated
        public static final BooleanValue DISABLE_RESOURCE_MOD_CHECK = GETTER.getBoolean(Ids.DISABLE_RESOURCE_MOD_CHECK);

        @Deprecated
        public static final IntValue MACHINE_MAX_SPEED_UPGRADES_TYPE = GETTER
                        .getInt(Ids.MACHINE_MAX_SPEED_UPGRADES_TYPE);

        @Deprecated
        public static final IntValue MACHINE_MAX_ENERGY_UPGRADES_TYPE = GETTER
                        .getInt(Ids.MACHINE_MAX_ENERGY_UPGRADES_TYPE);

        @Deprecated
        public static final IntValue MACHINE_MAX_LUCK_UPGRADES_TYPE = GETTER.getInt(Ids.MACHINE_MAX_LUCK_UPGRADES_TYPE);

        @Deprecated
        public static final IntValue MACHINE_MAX_FLUID_UPGRADES_TYPE = GETTER
                        .getInt(Ids.MACHINE_MAX_FLUID_UPGRADES_TYPE);

        @Deprecated
        public static final IntValue MACHINE_MINIMAL_TICK_DELAY = GETTER.getInt(Ids.MACHINE_MINIMAL_TICK_DELAY);

        @Deprecated
        public static final IntValue MACHINE_MINIMAL_FE_COST = GETTER.getInt(Ids.MACHINE_MINIMAL_FE_COST);

        @Deprecated
        public static final IntValue MACHINE_MINIMAL_FLUID_COST = GETTER.getInt(Ids.MACHINE_MINIMAL_FLUID_COST);

        @Deprecated
        public static final IntValue MACHINE_MAXIMAL_LUCK = GETTER.getInt(Ids.MACHINE_MAXIMAL_LUCK);
}
