package com.devdyna.cakesticklib.setup.common.recipes.jei_modifier;

import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import java.util.LinkedHashMap;

import com.devdyna.cakesticklib.api.recipe.recipeBuilder.BaseRecipeBuilder;
import com.devdyna.cakesticklib.api.recipe.recipeBuilder.ItemAttach;
import com.devdyna.cakesticklib.api.recipe.recipeOutput.ChanceOutput;
import com.devdyna.cakesticklib.api.recipe.recipeOutput.ChanceOutput.Item;
import com.devdyna.cakesticklib.api.utils.OxidationStatus;
import com.devdyna.cakesticklib.api.utils.x;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.NeoForgeMod;

public class JeiModiferRecipeBuilder extends BaseRecipeBuilder
        implements ItemAttach.Output.ItemOutputChance<JeiModiferRecipeBuilder> {

    private Identifier target;
    private ChanceOutput.Item output;

    public JeiModiferRecipeBuilder(HolderLookup.Provider p) {
        super(p);
        this.criteria = new LinkedHashMap<String, Criterion<?>>();
    }

    public static JeiModiferRecipeBuilder of(HolderLookup.Provider p) {
        return new JeiModiferRecipeBuilder(p);
    }

    public JeiModiferRecipeBuilder unlockedBy() {
        return unlockedBy(output.item().item().value());
    }

    public JeiModiferRecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }

    public JeiModiferRecipeBuilder target(Identifier target) {
        this.target = target;
        return this;
    }

    public JeiModiferRecipeBuilder target(String mod, String path) {
        return target(x.rl(mod, path));
    }

    public JeiModiferRecipeBuilder strippable(Block stripped) {
        return target(x.rl(NeoForgeMod.MOD_ID, "strippable/" + x.name(stripped)));
    }

    public JeiModiferRecipeBuilder scrapping(Block scrapped) {
        return target(OxidationStatus.SCRAPPING.getIdentifier().withSuffix("/" + x.name(scrapped)));
    }

    public JeiModiferRecipeBuilder scrapping(OxidationStatus type) {
        return target(type.getIdentifier());
    }

    @Override
    public Identifier getSuffix(String extra) {
        return x.rl(MODULE_ID, "jei_modifier/" + x.name(output.item()) + extra);
    }

    @Override
    public Recipe<?> createRecipe() {
        return new JeiModiferRecipe(target, output);
    }

    @Override
    public JeiModiferRecipeBuilder getBuilder() {
        return this;
    }

    @Override
    public JeiModiferRecipeBuilder outputChance(Item output) {
        this.output = output;
        return this;
    }

}