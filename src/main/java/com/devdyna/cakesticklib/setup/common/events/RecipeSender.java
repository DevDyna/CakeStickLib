package com.devdyna.cakesticklib.setup.common.events;

import com.devdyna.cakesticklib.api.utils.ModAddonUtil;
import com.devdyna.cakesticklib.setup.registry.*;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.OnDatapackSyncEvent;

public class RecipeSender {
    @SubscribeEvent
    public static void onDatapackSync(OnDatapackSyncEvent event) {
        if (ModAddonUtil.checkMod("jei"))
            event.sendRecipes(
                    LibRecipeTypes.COPPER_OXIDATION.getType(),
                    LibRecipeTypes.DURABILITY_USE.getType(),
                    LibRecipeTypes.REPLACE_ITEM.getType(),
                    LibRecipeTypes.UPGRADE_APPLICATION.getType(),
                    LibRecipeTypes.JEI_MODIFIER.getType(),
                    RecipeType.CRAFTING);

    }
}