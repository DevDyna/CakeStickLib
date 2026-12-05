package com.devdyna.cakesticklib.setup.compat.jei.extensions;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.List;

import com.devdyna.cakesticklib.api.compat.jei.ImageJei;
import com.devdyna.cakesticklib.setup.common.recipes.tool_durability.DurabilityConsumeRecipe;

import mezz.jei.api.helpers.IGuiHelper;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.ShapedCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.ShapelessCraftingRecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;

public class DurabilityExtension extends CraftingExtensionHandler<DurabilityConsumeRecipe> {

    private ImageJei durability;

    public DurabilityExtension(IGuiHelper h) {
        super(h);
        this.durability = ImageJei.of().rl(MODULE_ID, "textures/gui/jei/widgets/durability.png").size(9, 9);
    }

    @Override
    public void drawInfo(RecipeHolder<DurabilityConsumeRecipe> holder, int recipeWidth, int recipeHeight,
            GuiGraphicsExtractor graphics, double mouseX, double mouseY) {

        durability.offset(8, 8).render(getIGuiHelper(), graphics);

    }

    @Override
    public List<SlotDisplay> getIngredients(RecipeHolder<DurabilityConsumeRecipe> r) {
        var d = r.value().display();

        if (d.isEmpty())
            return List.of();

        var f = d.getFirst();

        if (f instanceof ShapedCraftingRecipeDisplay sp)
            return sp.ingredients();

        if (f instanceof ShapelessCraftingRecipeDisplay sh)
            return sh.ingredients();

        return List.of();
    }

}
