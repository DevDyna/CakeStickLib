package com.devdyna.cakesticklib.api.compat.jei;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.Arrays;
import java.util.List;

import com.devdyna.cakesticklib.api.utils.x;

import mezz.jei.api.registration.IIngredientAliasRegistration;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.registries.DeferredHolder;

public class JEIAliasesHelper {

    public static enum Alias {

        // redstone
        HOPPER(MODULE_ID + ".jei.alias.redstone.hopper","Hopper"),
        REDSTONE_SENSIBLE(MODULE_ID + ".jei.alias.redstone.sensible","Redstone Sensible"),
        REDSTONE_TIMER(MODULE_ID + ".jei.alias.redstone.timer","Redstone clock"),
        REDSTONE_COMPONENT(MODULE_ID + ".jei.alias.redstone.component","Redstone component"),

        // entity related
        ENTITY_KILLER(MODULE_ID + ".jei.alias.entity.killer","Entity killer"),
        ENTITY_FAKEPLAYER(MODULE_ID + ".jei.alias.entity.fakeplayer","FakePlayer"),
        ENTITY_MOVER(MODULE_ID + ".jei.alias.entity.mover","Entity Mover"),

        // machine related
        ITEM_COLLECTOR(MODULE_ID + ".jei.alias.item.collector","Item Collector"),
        BLOCK_BREAKER(MODULE_ID + ".jei.alias.block.break","Block Breaker"),
        TIMER(MODULE_ID + ".jei.alias.timer","Timer"),
        ENERGY_GENERATOR(MODULE_ID + ".jei.alias.generator.energy","Energy Generator"),
        ITEM_REPAIRER(MODULE_ID + ".jei.alias.item.repairer","Item Repairer"),
        TRASH_CAN(MODULE_ID + ".jei.alias.trash_can","Trash Can"),
        FLUID_BUFFER(MODULE_ID + ".jei.alias.buffer.fluid","Fluid storage buffer"),
        ENERGY_BUFFER(MODULE_ID + ".jei.alias.buffer.energy","Energy storage buffer"),
        ITEM_BUFFER(MODULE_ID + ".jei.alias.buffer.item","Item storage buffer"),

        // misc
        TREE_CUTTER(MODULE_ID + ".jei.alias.tree.cutter","Tree cutter"),
        TREE_FELLER(MODULE_ID + ".jei.alias.tree.feller","Tree feller"),
        DRILL(MODULE_ID + ".jei.alias.drill","Drill"),
        MINER(MODULE_ID + ".jei.alias.miner","Miner"),
        ETHEREAL(MODULE_ID + ".jei.alias.ethereal_block","Ethereal"),
        MINING_TOOL(MODULE_ID + ".jei.alias.mining.tool","Mining tool"),
        TNT_LIKE(MODULE_ID + ".jei.alias.tnt_like","TNT like"),
        BACKPACK(MODULE_ID + ".jei.alias.backpack","Backpack like"),
        BUNDLE(MODULE_ID + ".jei.alias.bundle","Bundle like"),

        ;

        private String k;
        private String t;

        Alias(String k,String t) {
            this.k = k;
            this.t=t;
        }

        public String key() {
            return k;
        }

        public String traslated() {
            return t;
        }

    }

    @Deprecated
    public static class Aliases {
        public static final String BLOCK_BREAKER = MODULE_ID + ".jei.alias.block.break";
        public static final String DRILL = MODULE_ID + ".jei.alias.drill";
        public static final String MINER = MODULE_ID + ".jei.alias.miner";
        public static final String TREE_CUTTER = MODULE_ID + ".jei.alias.tree.cutter";
        public static final String TREE_FELLER = MODULE_ID + ".jei.alias.tree.feller";
        public static final String ENTITY_KILLER = MODULE_ID + ".jei.alias.entity.killer";
        public static final String FAKEPLAYER = MODULE_ID + ".jei.alias.fakeplayer";
        public static final String HOPPER = MODULE_ID + ".jei.alias.hopper";
        public static final String ITEM_COLLECTOR = MODULE_ID + ".jei.alias.item.collector";
        public static final String ENTITY_MOVER = MODULE_ID + ".jei.alias.entity.mover";
        public static final String REDSTONE_SENSIBLE = MODULE_ID + ".jei.alias.redstone.sensible";

    }

    public static void addAlias(IIngredientAliasRegistration r,
            List<DeferredHolder<? extends ItemLike, ? extends ItemLike>> i,
            String... alias) {

        i.stream()
                .map(DeferredHolder::get).map(x::item)
                .forEach(e -> Arrays.asList(alias).forEach(a -> r.addAlias(e, a)));

    }

    public static void addAlias(IIngredientAliasRegistration r,
            List<DeferredHolder<? extends ItemLike, ? extends ItemLike>> i,
            Alias... alias) {
        addAlias(r, i, Arrays.asList(alias).stream().map(Alias::key).toArray(String[]::new));
    }
}
