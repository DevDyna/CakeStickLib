package com.devdyna.cakesticklib.setup.common.recipes.jei_modifier;

import com.devdyna.cakesticklib.api.recipe.recipeOutput.ChanceOutput;
import com.devdyna.cakesticklib.api.recipe.recipeType.BaseRecipeType;
import com.devdyna.cakesticklib.setup.registry.LibItems;
import com.devdyna.cakesticklib.setup.registry.LibRecipeTypes;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeInput;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public class JeiModiferRecipe extends BaseRecipeType<RecipeInput> {

    private final Identifier target;
    private final ChanceOutput.Item output;

    public JeiModiferRecipe(Identifier target, ChanceOutput.Item output) {
        super();
        this.target = target;
        this.output = output;
    }

    public Identifier getTarget() {
        return target;
    }

    public ChanceOutput.Item getOutput() {
        return output;
    }

    @Override
    public boolean matches(RecipeInput r, Level l) {
        return false;
    }

    @Override
    public ItemStack assemble(RecipeInput input) {
        return output == null
                ? ItemStack.EMPTY
                : output.item().create().copy();
    }

    @Override
    public Item getToastIcon() {
        return LibItems.PATINA.get();
    }

    public static final RecipeSerializer<JeiModiferRecipe> serializer() {
        return new RecipeSerializer<>(CODEC, STREAM_CODEC);
    }

    public static final MapCodec<JeiModiferRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(

            Identifier.CODEC
                    .fieldOf("target")
                    .forGetter(JeiModiferRecipe::getTarget),

            ChanceOutput.Item.CODEC
                    .fieldOf("output")
                    .forGetter(JeiModiferRecipe::getOutput)

    ).apply(inst, JeiModiferRecipe::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, JeiModiferRecipe> STREAM_CODEC = StreamCodec
            .composite(
                    Identifier.STREAM_CODEC,
                    JeiModiferRecipe::getTarget,

                    ChanceOutput.Item.STREAM_CODEC,
                    JeiModiferRecipe::getOutput,

                    JeiModiferRecipe::new);

    @Override
    public RecipeSerializer<? extends Recipe<RecipeInput>> getSerializer() {
        return LibRecipeTypes.JEI_MODIFIER.getSerializer();
    }

    @Override
    public RecipeType<? extends Recipe<RecipeInput>> getType() {
        return LibRecipeTypes.JEI_MODIFIER.getType();
    }

    @Override
    public String group() {
        return "jei_modifier";
    }
}