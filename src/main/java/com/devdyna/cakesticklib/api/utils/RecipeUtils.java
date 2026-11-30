package com.devdyna.cakesticklib.api.utils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;

import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public class RecipeUtils {

    /**
     * use {@link RecipeUtils#getRecipesByType(Level, RecipeType)}
     */
    @Deprecated
    public static <INPUT extends RecipeInput, RECIPE extends Recipe<INPUT>> List<RecipeHolder<?>> getRecipesByType(
            Level level, Function<Recipe<?>, Boolean> check) {
        return level.getServer().getRecipeManager().getRecipes().stream().filter(h -> check.apply(h.value())).toList();
    }

    private static RecipeManager getManager(Level l) {
        return (l == null || l.getServer() == null)
                ? null
                : l.getServer().getRecipeManager();
    }

    public static <RECIPE extends Recipe<INPUT>, INPUT extends RecipeInput> Optional<RecipeHolder<RECIPE>> getRecipes(
            Level l, RecipeType<RECIPE> r, INPUT i) {
        return getManager(l) == null
                ? Optional.empty()
                : getManager(l).getRecipeFor(r, i, l);
    }

    public static <RECIPE extends Recipe<INPUT>, INPUT extends RecipeInput> Stream<RecipeHolder<RECIPE>> getRecipeStream(
            Level l, RecipeType<RECIPE> r, INPUT i) {
        return getManager(l) == null
                ? null
                : getManager(l).recipeMap().getRecipesFor(r, i, l);
    }

    public static <RECIPE extends Recipe<INPUT>, INPUT extends RecipeInput> Collection<RecipeHolder<RECIPE>> getRecipesByType(
            Level l, RecipeType<RECIPE> r) {
        return getManager(l) == null
                ? new ArrayList<>()
                : getManager(l).recipeMap().byType(r);
    }

    public static <RECIPE extends Recipe<INPUT>, INPUT extends RecipeInput> RECIPE getUnsafeRecipes(
            Level level, RecipeType<RECIPE> recipe, INPUT input) {
        return getManager(level).getRecipeFor(recipe, input, level).get().value();
    }

}
