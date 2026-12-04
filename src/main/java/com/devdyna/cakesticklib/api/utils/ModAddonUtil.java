package com.devdyna.cakesticklib.api.utils;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import com.devdyna.cakesticklib.api.ToolTipHelper;
import com.devdyna.cakesticklib.setup.registry.LibTags;

import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.fml.ModList;

public class ModAddonUtil {

    /**
     * simple check to define when a mod is loaded
     */
    public static boolean checkMod(String s) {
        return ModList.get().isLoaded(s);
    }

    public static class Requirements {

        private static List<Requirements> all = new ArrayList<>();

        public static final Requirements VINTAGE_TECH = new Requirements(
                "vintagetech", "Vintage Tech",
                LibTags.Items.REQUIRE_VINTAGE_TECH);

        public static final Requirements SYNERGY_MACHINES = new Requirements(
                "machines", "Synergy Machines",
                LibTags.Items.REQUIRE_SYNERGY_MACHINES);

        // TODO
        public static final Requirements ALCHEMIA = new Requirements(
                "alchemia", "Alchemia",
                LibTags.Items.REQUIRE_ALCHEMIA);

        private String id;
        private String display;
        private TagKey<Item> tag;

        public Requirements(String id, String display, TagKey<Item> tag) {
            this.id = id;
            this.display = display;
            this.tag = tag;
            all.add(this);
        }

        public static List<Requirements> getAll() {
            return all;
        }

        public TagKey<Item> getTag() {
            return tag;
        }

        public String getId() {
            return id;
        }

        public String getDisplay() {
            return display;
        }

        public static void datagen(BiConsumer<String, String> add) {
            add.accept(MODULE_ID + ".require_mods.tip",
                    TipColors.RED + "Require another mod to be used at full potential");
            for (var e : getAll())
                add.accept(MODULE_ID + ".require_mods." + e.getId(),
                        TipColors.RED + "- " + e.getDisplay() + " [" + e.getId() + "]");
        }

        public static void append(ItemStack item, List<Component> tip) {

            var bool = false;

            if (item.is(LibTags.Items.REQUIRE_MODS))
                for (var e : getAll())
                    if (!ModAddonUtil.checkMod(e.getId()))
                        if (item.is(e.getTag())) {
                            tip.add(ToolTipHelper.INDEX,
                                    Component.translatable(MODULE_ID + ".require_mods." + e.getId()));
                            bool = true;
                        }

            if (bool)
                tip.add(ToolTipHelper.INDEX,
                        Component.translatable(MODULE_ID + ".require_mods.tip"));

        }

    }
}
