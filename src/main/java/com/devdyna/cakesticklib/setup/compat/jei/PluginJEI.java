package com.devdyna.cakesticklib.setup.compat.jei;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.Collections;
import java.util.List;

import com.devdyna.cakesticklib.api.compat.jei.*;
import com.devdyna.cakesticklib.api.compat.jei.JEIAliasesHelper.Alias;
import com.devdyna.cakesticklib.api.gui.BaseScreen;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.Client;
import com.devdyna.cakesticklib.setup.common.recipes.item_replace.ReplaceItemRecipe;
import com.devdyna.cakesticklib.setup.common.recipes.tool_durability.DurabilityConsumeRecipe;
import com.devdyna.cakesticklib.setup.compat.jei.categories.*;
import com.devdyna.cakesticklib.setup.compat.jei.extensions.*;
import com.devdyna.cakesticklib.setup.registry.*;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IIngredientAliasRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.registration.IVanillaCategoryExtensionRegistration;
import net.minecraft.client.renderer.Rect2i;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeType;
import com.devdyna.cakesticklib.setup.compat.jei.recipes.*;

@JeiPlugin
public class PluginJEI implements IModPlugin {

    @Override
    public Identifier getPluginUid() {
        return x.rl(MODULE_ID, "jei_plugin");
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration r) {

        r.addCraftingStation(CopperOxidationCategory.TYPE, LibItems.REDSTONE_ACID.get(), LibItems.HONEY_SOLUTION.get());
        r.addCraftingStation(RecipeTypes.STONECUTTING, LibItems.CHISEL.get());

    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration r) {
        var helper = r.getJeiHelpers().getGuiHelper();

        r.addRecipeCategories(

                new CopperOxidationCategory(helper),
                new StrippableCategory(helper)

        );

    }

    @Override
    public void registerRecipes(IRecipeRegistration r) {

        r.addRecipes(CopperOxidationCategory.TYPE, CopperOxidation.all());

        r.addRecipes(StrippableCategory.TYPE, Strippable.all());

    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration r) {
        r.registerFromDataComponentTypes(
                LibItems.EJECT_UPGRADE.get(),
                LibComponents.UPGRADE_COMPONENTS.get());
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration r) {

        JeiExclusionUtils.addExclusionJEIArea(r, BaseScreen.class, screen -> {
            var shape = screen.getScreenUsage();
            return screen.enableScreenUsage()
                    ? List.of(new Rect2i(
                            screen.getLeftPos() + shape.getX0(),
                            screen.getTopPos() + shape.getY0(),
                            shape.getX1(),
                            shape.getY1()))
                    : Collections.emptyList();
        });

    }

    @Override
    public void registerIngredientAliases(IIngredientAliasRegistration r) {

        JEIAliasesHelper.addAlias(r, List.of(LibItems.DYNAMITE),
                Alias.TNT_LIKE, Alias.MINING_TOOL);
    }

    @Override
    public void registerVanillaCategoryExtensions(IVanillaCategoryExtensionRegistration r) {
        var h = r.getJeiHelpers().getGuiHelper();
        var crafting = r.getCraftingCategory();

        crafting.addExtension(DurabilityConsumeRecipe.class, new DurabilityExtension(h));
        crafting.addExtension(ReplaceItemRecipe.class, new ReplaceItemExtension(h));
    }

    @SuppressWarnings("unused")
    private <C extends RecipeInput, T extends Recipe<C>> List<RecipeHolder<T>> getRecipes(RecipeType<T> type) {
        return List.copyOf(Client.getRecipeCollector().byType(type));
    }

}