package com.devdyna.cakesticklib.setup.common.events;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import com.devdyna.cakesticklib.api.ToolTipHelper;
import com.devdyna.cakesticklib.api.attachments.block.BlockItemKeeper;
import com.devdyna.cakesticklib.api.attachments.item.EffectItem;
import com.devdyna.cakesticklib.api.upgrades.UpgradeComponents.UpgradeType;
import com.devdyna.cakesticklib.api.upgrades.modifiers.DirectionalModifier;
import com.devdyna.cakesticklib.api.upgrades.modifiers.ModifierUtils;
import com.devdyna.cakesticklib.api.upgrades.modifiers.NumericModifier;
import com.devdyna.cakesticklib.api.upgrades.modifiers.base.BaseModifier.UseType;
import com.devdyna.cakesticklib.api.utils.ModAddonUtil;
import com.devdyna.cakesticklib.api.utils.TipColors;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.registry.builders.CakeStick;
import com.devdyna.cakesticklib.setup.registry.builders.Chisel;
import com.devdyna.cakesticklib.setup.registry.builders.GlassCutter;
import com.devdyna.cakesticklib.setup.registry.builders.HoneySolution;
import com.devdyna.cakesticklib.setup.registry.builders.RedstoneAcid;
import com.devdyna.cakesticklib.setup.registry.builders.Wrench;
import com.devdyna.cakesticklib.setup.registry.builders.dynamite.DynamiteItem;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.SpectralArrowItem;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import com.devdyna.cakesticklib.setup.Config;
import com.devdyna.cakesticklib.setup.registry.LibComponents;
import com.devdyna.cakesticklib.setup.registry.LibItems;
import com.devdyna.cakesticklib.setup.registry.LibTags;

public class ItemToolTipped {

    @SubscribeEvent
    public static void main(ItemTooltipEvent event) {

        var item = event.getItemStack();
        var tip = event.getToolTip();

        if (!Config.DISABLE_RESOURCE_MOD_CHECK.get()) {

            if (!ModAddonUtil.checkMod("machines"))
                if (item.is(LibTags.Items.REQUIRE_SYNERGY_MACHINES))
                    tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".require_mods.machines"));

            if (!ModAddonUtil.checkMod("vintagetech"))
                if (item.is(LibTags.Items.REQUIRE_VINTAGE_TECH))
                    tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".require_mods.vintage_tech"));

            // if(!ModAddonUtil.checkMod("alchemia"))
            // if (item.is(LibTags.Items.REQUIRE_ALCHEMIA))
            // tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID +
            // ".require_mods.alchemia"));

            if (!ModAddonUtil.checkMod("vintagetech") || !ModAddonUtil.checkMod("machines"))
                if (item.is(LibTags.Items.REQUIRE_MODS))
                    tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".require_mods.tip"));

        }

        if (item.getItem() instanceof CakeStick)
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".cakestick.tip"));

        if (item.has(LibComponents.UPGRADE_COMPONENTS)) {
            var nbt = item.get(LibComponents.UPGRADE_COMPONENTS);

            if (nbt != null && !ModifierUtils.isEmpty(nbt)) {
                tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".upgrades.title"));

                if (ModifierUtils.has(nbt, UpgradeType.ENERGY)) {
                    int energy = ((NumericModifier) ModifierUtils.get(nbt, UpgradeType.ENERGY)).value();
                    tip.add(2, Component.translatable(MODULE_ID + ".upgrades.modifier.energy",
                            (ModifierUtils.getColoredTip(energy < 0, energy == 0, false) + energy + "%")));
                }
                if (ModifierUtils.has(nbt, UpgradeType.SPEED)) {
                    int speed = ((NumericModifier) ModifierUtils.get(nbt, UpgradeType.SPEED)).value();
                    tip.add(2, Component.translatable(MODULE_ID + ".upgrades.modifier.speed",
                            (ModifierUtils.getColoredTip(speed > 0, speed == 0, true) + speed + "%")));
                }
                if (ModifierUtils.has(nbt, UpgradeType.LUCK)) {
                    int luck = ((NumericModifier) ModifierUtils.get(nbt, UpgradeType.LUCK)).value();
                    tip.add(2, Component.translatable(MODULE_ID + ".upgrades.modifier.luck",
                            (ModifierUtils.getColoredTip(luck > 0, luck == 0, true) + luck + "%")));
                }
                if (ModifierUtils.has(nbt, UpgradeType.FLUID)) {
                    int fluid = ((NumericModifier) ModifierUtils.get(nbt, UpgradeType.FLUID)).value();
                    tip.add(2, Component.translatable(MODULE_ID + ".upgrades.modifier.fluid",
                            (ModifierUtils.getColoredTip(fluid < 0, fluid == 0, false) + fluid + "%")));
                }
                if (ModifierUtils.has(nbt, UpgradeType.EJECT)) {
                    tip.add(2, Component.translatable(MODULE_ID + ".upgrades.modifier.eject.shift"));

                    var eject = ((DirectionalModifier) ModifierUtils.get(nbt, UpgradeType.EJECT));

                    tip.add(2, Component.translatable(MODULE_ID + ".upgrades.modifier.eject",
                            TipColors.GOLD + eject.dir().name(),
                            (eject.type() == UseType.FLUID ? TipColors.LIGHT_BLUE : TipColors.YELLOW)
                                    + eject.type().name()));

                }

            }
        }

        if (item.is(LibTags.Items.UPGRADES) && !item.has(LibComponents.UPGRADE_COMPONENTS))
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".upgrades.modifier.empty"));

        if (item.getItem() instanceof GlassCutter)
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".glass_cutter.tip"));

        if (item.getItem() instanceof Wrench)
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".wrench.tip"));

        if (item.getItem() instanceof Chisel)
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".info.identifier.desc"));

        if (item.has(LibComponents.IDENTIFIER)) {
            var nbt = item.get(LibComponents.IDENTIFIER);

            if (nbt != null)
                tip.add(2, Component.translatable(MODULE_ID + ".info.identifier.hold")
                        .append(Component.translatable(x.getItem(nbt).getDescriptionId())
                                .withStyle(ChatFormatting.GREEN)));

        }

        if (item.getItem() instanceof RedstoneAcid)
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".redstone_acid.tip"));

        if (item.getItem() instanceof HoneySolution)
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".honey_solution.tip"));

        if (item.getItem() instanceof BlockItem bi && bi.getBlock() instanceof BlockItemKeeper)
            if (item.has(LibComponents.ITEM_CONTAINER))
                if (item.get(LibComponents.ITEM_CONTAINER) != null)
                    ToolTipHelper.add(tip, MODULE_ID + ".keep.storage.contain");
                else
                    ToolTipHelper.add(tip, MODULE_ID + ".keep.storage.tip");

        if (item.getItem() instanceof SpectralArrowItem)
            tip.add(ToolTipHelper.INDEX, Component.translatable("extra.effect.minecraft.glowing"));

        if (item.getItem() instanceof EffectItem effect)
            ToolTipHelper.add(tip, effect.getEffectToolTip());

        if (item.has(LibComponents.EXPLOSION_DELAY)
                || item.has(LibComponents.EXPLOSION_RANGE)
                || item.is(LibItems.DYNAMITE))
            DynamiteItem.createExplosiveTooltip(tip, item);

        if (item.is(LibItems.DYNAMITE))
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".dynamite.tip"));

        if (item.is(LibItems.WOODEN_CROOK))
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".wooden_crook.tip"));

        if (item.is(LibTags.Items.TOOLS_MINING_CRAFTING))
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".tool_mining.tip"));

        if (item.is(LibItems.SULFUR_DUST))
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".sulfur.tip"));

        if (item.is(LibItems.SILICON_SHARD))
            tip.add(ToolTipHelper.INDEX, Component.translatable(MODULE_ID + ".silicon.tip"));

    }

}
