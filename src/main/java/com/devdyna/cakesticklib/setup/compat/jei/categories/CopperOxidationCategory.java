package com.devdyna.cakesticklib.setup.compat.jei.categories;

import com.devdyna.cakesticklib.api.compat.jei.*;
import com.devdyna.cakesticklib.api.primitive.Size;
import com.devdyna.cakesticklib.api.utils.ClientUtils;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.compat.jei.JeiRecipes.CopperOxidation;
import com.devdyna.cakesticklib.setup.registry.*;
import static com.devdyna.cakesticklib.CakeStickLib.MODULE_ID;

import javax.annotation.Nullable;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;

public class CopperOxidationCategory extends BaseCategory<CopperOxidation>
                implements JeiModifierHandler<CopperOxidation> {

        public CopperOxidationCategory(IGuiHelper h) {
                super(h);
        }

        public static final IRecipeType<CopperOxidation> TYPE = IRecipeType
                        .create(MODULE_ID, "copper_oxidation", CopperOxidation.class);

        @Override
        public IRecipeType<CopperOxidation> getRecipeType() {
                return TYPE;
        }

        @Override
        public String getTraslationKey() {
                return MODULE_ID + ".jei.copper_oxidation";
        }

        @Override
        public ItemLike getIconItem() {
                return LibItems.REDSTONE_ACID.get();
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
        public void setRecipe(IRecipeLayoutBuilder builder, CopperOxidation recipe, IFocusGroup focuses) {

                super.setRecipe(builder, recipe, focuses);

                if (recipe.catalyst() != null)
                        builder.addInputSlot(29, 2).add(recipe.catalyst());

                if (recipe.input() != null)
                        builder.addInputSlot(2, 2).add(recipe.input());

                if (recipe.output() != null)
                        builder.addOutputSlot(59, 2).add(recipe.output());

                var modifier = getRecipeModifier(recipe);

                if (modifier != null)
                        if (modifier.getOutput() != null) {
                                builder.addOutputSlot(59, 21).setStandardSlotBackground()
                                                .add(modifier.getOutput().item());
                        }

        }

        @Override
        public void draw(CopperOxidation recipe, IRecipeSlotsView recipeSlotsView,
                        GuiGraphicsExtractor guiGraphics,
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
                this.backgroundImage
                                .size(77, 20)
                                .render(helper, graphics);
        }

        @Override
        public @Nullable Identifier getIdentifier(CopperOxidation recipe) {
                return recipe.oxidationType().getIdentifier()
                                .withSuffix((recipe.isCopper() ? "" : "/" + x.name(recipe.output())));
        }

}