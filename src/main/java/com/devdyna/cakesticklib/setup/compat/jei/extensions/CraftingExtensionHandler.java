package com.devdyna.cakesticklib.setup.compat.jei.extensions;

import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.category.extensions.vanilla.crafting.ICraftingCategoryExtension;
import net.minecraft.world.item.crafting.CraftingRecipe;

public abstract class CraftingExtensionHandler<T extends CraftingRecipe> implements ICraftingCategoryExtension<T> {

    private IGuiHelper h;

    public CraftingExtensionHandler(IGuiHelper h) {
        this.h = h;
    }

    public IGuiHelper getIGuiHelper() {
        return h;
    }


}
