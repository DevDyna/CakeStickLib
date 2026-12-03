package com.devdyna.cakesticklib.setup.compat.jei.categories;

import com.devdyna.cakesticklib.api.compat.jei.*;
import com.devdyna.cakesticklib.api.primitive.Size;
import com.devdyna.cakesticklib.api.utils.ClientUtils;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.compat.jei.JeiRecipes.Strippable;
import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import org.jspecify.annotations.Nullable;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.NeoForgeMod;

public class StrippableCategory extends BaseCategory<Strippable> implements JeiModifierHandler<Strippable> {

    public StrippableCategory(IGuiHelper h) {
        super(h);
    }

    public static final IRecipeType<Strippable> TYPE = IRecipeType
            .create(MODULE_ID, "strippable", Strippable.class);

    @Override
    public IRecipeType<Strippable> getRecipeType() {
        return TYPE;
    }

    @Override
    public String getTraslationKey() {
        return MODULE_ID + ".jei.strippable";
    }

    @Override
    public ItemLike getIconItem() {
        return Items.IRON_AXE;
    }

    @Override
    public Size setXY() {
        return Size.of(77, 39);
    }

    @Override
    public Identifier setBackGround() {
        return x.rl(MODULE_ID, "textures/gui/jei/catalyst.png");
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, Strippable recipe, IFocusGroup focuses) {

        super.setRecipe(builder, recipe, focuses);

        builder.addInputSlot(2, 2)
                .add(recipe.input());

        var axes = BuiltInRegistries.ITEM.get(ItemTags.AXES);

        if (axes.isPresent())
            builder.addInputSlot(29, 2)
                    .add(x.itemIngredient(axes.get()));

        builder.addOutputSlot(59, 2)
                .add(recipe.output());

        var modifier = getRecipeModifier(recipe);

        if (modifier != null)
            if (modifier.getOutput() != null)
                builder.addOutputSlot(59, 21).add(modifier.getOutput().item()).setStandardSlotBackground();

    }

    @Override
    public void draw(Strippable recipe, IRecipeSlotsView recipeSlotsView, GuiGraphicsExtractor guiGraphics,
            double mouseX, double mouseY) {
        super.draw(recipe, recipeSlotsView, guiGraphics, mouseX, mouseY);

        var modifier = getRecipeModifier(recipe);

        if (modifier != null)
            if (modifier.getOutput() != null)
                drawCenteredString(guiGraphics, font,
                        Component.literal((int) (modifier.getOutput().chance() * 100) + "%"),
                        29 + 20, 21 + 6,
                        ClientUtils.defaultToolTipColor.getRGB(), false);

    }

    @Override
    public void background(GuiGraphicsExtractor graphics) {
        backgroundImage.size(77, 20).render(helper, graphics);
    }

    @Override
    public @Nullable Identifier getIdentifier(Strippable recipe) {
        return x.rl(NeoForgeMod.MOD_ID, "strippable/" + x.name(recipe.output()));
    }

}