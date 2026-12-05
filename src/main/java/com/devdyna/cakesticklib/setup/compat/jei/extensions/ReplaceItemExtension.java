
package com.devdyna.cakesticklib.setup.compat.jei.extensions;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.*;

import com.devdyna.cakesticklib.api.compat.jei.ImageJei;
import com.devdyna.cakesticklib.setup.common.recipes.item_replace.ReplaceItemRecipe;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.ingredient.ICraftingGridHelper;
import mezz.jei.api.gui.ingredient.IRecipeSlotDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.display.SlotDisplay;

public class ReplaceItemExtension extends CraftingExtensionHandler<ReplaceItemRecipe> {

    private ImageJei consume;
    private ImageJei replace;

    private static final String FILTER_PREFIX = MODULE_ID + ":filter/";

    public ReplaceItemExtension(IGuiHelper h) {
        super(h);
        this.consume = ImageJei.of().rl(MODULE_ID, "textures/gui/jei/widgets/consume.png").size(9, 9);
        this.replace = ImageJei.of().rl(MODULE_ID, "textures/gui/jei/widgets/replace.png").size(9, 9);
    }

    @Override
    public List<SlotDisplay> getIngredients(RecipeHolder<ReplaceItemRecipe> holder) {
        return holder.value().getDisplayFilterSlots();
    }

    private final Map<Identifier, Map<Integer, Rect2i>> recipes = new HashMap<>();

    // TODO JEI ReplaceItem Extencion
    // probably there is another way to make it without rebuild entirely but i
    // need to find out
    @Override
    public void setRecipe(RecipeHolder<ReplaceItemRecipe> r, IRecipeLayoutBuilder builder,
            ICraftingGridHelper helper, IFocusGroup focuses) {

        var recipe = r.value();
        var filters = recipe.getDisplayFilterSlots();

        builder.setShapeless();

        var grid = new IRecipeSlotBuilder[3][3];

        // back grid
        for (var x = 0; x < 3; x++)
            for (var y = 0; y < 3; y++)
                grid[x][y] = builder
                        .addInputSlot(x * 18 + 1, y * 18 + 1)
                        .setStandardSlotBackground();

        for (var i = 0; i < filters.size(); i++) {
            var index = switch (filters.size()) {
                case 1 -> 4;
                case 2 -> i;
                case 3 -> i == 2 ? 3 : i;
                default -> i;
            };

            var slot = grid[(index % 3)][(index / 3)];

            if (i < recipe.getFilters().size())
                slot.setSlotName(FILTER_PREFIX + i);

            slot.add(filters.get(i));
        }

        helper.createAndSetOutputs(builder, recipe.display().getFirst().result());
    }

    @Override
    public void onDisplayedIngredientsUpdate(RecipeHolder<ReplaceItemRecipe> recipe, List<IRecipeSlotDrawable> slots,
            IFocusGroup focuses) {

        var map = new HashMap<Integer, Rect2i>();

        for (var slot : slots) {

            if (slot.getRole() != RecipeIngredientRole.INPUT)
                continue;

            var id = slot.getSlotName();

            if (id.isEmpty() || !id.get().contains(FILTER_PREFIX))
                continue;

            map.put(Integer.parseInt(id.get().replace(FILTER_PREFIX, "")), slot.getAreaIncludingBackground());

        }

        if (!recipes.containsKey(recipe.id().identifier()))
            recipes.put(recipe.id().identifier(), map);

    }

    @Override
    public void drawInfo(RecipeHolder<ReplaceItemRecipe> recipe, int recipeWidth, int recipeHeight,
            GuiGraphicsExtractor guiGraphics, double mouseX, double mouseY) {

        if (!recipes.containsKey(recipe.id().identifier()))
            return;

        var cache = recipes.get(recipe.id().identifier());

        var filters = recipe.value().getFilters();

        for (var i = 0; i < filters.size(); i++) {

            if (!cache.containsKey(i))
                continue;

            var area = cache.get(i);

            var png = filters.get(i).isNotConsume()
                    ? consume
                    : replace;

            png.offset(area.getX() + area.getWidth() - 9,
                    area.getY() + 1 + ((recipe.value().isSingleItem()) ? 18 : 0))
                    .render(getIGuiHelper(), guiGraphics);
        }
    }
}
