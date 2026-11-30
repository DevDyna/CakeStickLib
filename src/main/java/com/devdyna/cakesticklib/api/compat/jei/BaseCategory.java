package com.devdyna.cakesticklib.api.compat.jei;

import org.jetbrains.annotations.Nullable;

import com.devdyna.cakesticklib.api.primitive.Size;
import com.devdyna.cakesticklib.api.utils.x;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.drawable.IDrawableAnimated;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.ItemLike;

/**
 * A generic recipe category to show hardcoded implementations without a defined
 * dependency
 */
public abstract class BaseCategory<T> implements IRecipeCategory<T> {

    protected IGuiHelper helper;

    public final Font font = Minecraft.getInstance().font;

    protected final ImageJei backgroundImage;

    protected IDrawableAnimated arrow;

    public BaseCategory(IGuiHelper h) {
        this.helper = h;
        this.backgroundImage = ImageJei.of()
                .rl(this.setBackGround())
                .size(this.getWidth(), this.getHeight());
        this.arrow = helper
                .drawableBuilder(getArrowSprite(),
                        0, 0, getArrowSize().getX(), getArrowSize().getY())
                .setTextureSize(getArrowSize().getX(), getArrowSize().getY())
                .buildAnimated(getArrowSpeed(),
                        IDrawableAnimated.StartDirection.LEFT, false);
    }

    public Identifier getArrowSprite() {
        return x.mcLoc("textures/gui/sprites/container/furnace/burn_progress.png");
    }

    public Size getArrowSize() {
        return Size.of(24, 16);
    }

    /**
     * ticks based
     */
    public int getArrowSpeed() {
        return 60;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, T recipe, IFocusGroup focuses) {
    }

    /**
     * Define the category title
     * <br/>
     * <br/>
     * It must be <code>MODID.jei.KEY</code>
     */
    public abstract String getTraslationKey();

    public abstract ItemLike getIconItem();

    /**
     * Set Size of all category
     * <br/>
     * <br/>
     * If the background image doesn't fit , you need to override
     * <code>background(GuiGraphics)</code>
     */
    public abstract Size setXY();

    /**
     * This value cannot be null !
     */
    public abstract Identifier setBackGround();

    @Override
    public Component getTitle() {
        return Component.translatable(getTraslationKey());
    }

    @Override
    public @Nullable IDrawable getIcon() {
        return helper.createDrawableItemLike(getIconItem());
    }

    @Override
    public int getWidth() {
        return setXY().getX();
    }

    @Override
    public int getHeight() {
        return setXY().getY();
    }

    /**
     * Don't override without super it!
     */
    public void background(GuiGraphicsExtractor graphics) {
        this.backgroundImage.render(helper, graphics);
    }

    @Override
    public void draw(T recipe, IRecipeSlotsView recipeSlotsView, GuiGraphicsExtractor guiGraphics, double mouseX,
            double mouseY) {
        background(guiGraphics);
        if (enableAnimatedArrow())
            arrow.draw(guiGraphics, getRecipeArrowXY().getX(), getRecipeArrowXY().getY());

    }

    public void drawCenteredString(GuiGraphicsExtractor pGuiGraphics, Font font, Component text, int x, int y,
            int color, boolean dropShadow) {
        var f = text.getVisualOrderText();
        pGuiGraphics.text(font, f, x - font.width(f) / 2, y, color, dropShadow);
    }

    public Size getRecipeArrowXY() {
        return Size.of(29, 22);
    }

    public boolean enableAnimatedArrow() {
        return false;
    }

}