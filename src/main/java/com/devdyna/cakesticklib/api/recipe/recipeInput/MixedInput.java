package com.devdyna.cakesticklib.api.recipe.recipeInput;

import java.util.List;

import com.devdyna.cakesticklib.api.recipe.recipeInput.handler.TypeInputHandler;
import com.devdyna.cakesticklib.api.utils.x;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.fluids.FluidStack;

public class MixedInput {

    public record ItemFluidInput(FluidStack fluid, ItemStack item) implements TypeInputHandler {

        public static ItemFluidInput of(FluidStack a, ItemStack b) {
            return new ItemFluidInput(a, b);
        }

        public static ItemFluidInput of(Fluid a, ItemStack b) {
            return of(x.fluid(a), b);
        }

        public static ItemFluidInput of(Fluid a, ItemLike b) {
            return of(a, x.item(b));
        }

        public static ItemFluidInput of(FluidStack a, ItemLike b) {
            return of(a, x.item(b));
        }

        @Override
        public ItemStack getItem(int s) {
            return List.of(fluid.getFluidType().getBucket(fluid), item).get(s);
        }

        @Override
        public int size() {
            return 2;
        }

        @Override
        public List<Integer> getFluidIndexes() {
            return List.of(0);
        }

        @Override
        public List<Integer> getItemIndexes() {
            return List.of(1);
        }

    }

    public record DualFluidWithItem(FluidStack left, FluidStack right, ItemStack item) implements TypeInputHandler {

        public static DualFluidWithItem of(FluidStack l, FluidStack r, ItemStack b) {
            return new DualFluidWithItem(l, r, b);
        }

        public static DualFluidWithItem of(Fluid l, FluidStack r, ItemStack b) {
            return of(x.fluid(l), r, b);
        }

        public static DualFluidWithItem of(Fluid l, FluidStack r, ItemLike b) {
            return of(l, r, x.item(b));
        }

        public static DualFluidWithItem of(FluidStack l, Fluid r, ItemStack b) {
            return of(l, x.fluid(r), b);
        }

        public static DualFluidWithItem of(FluidStack l, Fluid r, ItemLike b) {
            return of(l, r, x.item(b));
        }

        public static DualFluidWithItem of(FluidStack l, FluidStack r, ItemLike b) {
            return of(l, r, x.item(b));
        }

        @Override
        public ItemStack getItem(int s) {
            return List.of(left.getFluidType().getBucket(left), right.getFluidType().getBucket(right), item).get(s);
        }

        @Override
        public int size() {
            return 3;
        }

        @Override
        public List<Integer> getFluidIndexes() {
            return List.of(0, 1);
        }

        @Override
        public List<Integer> getItemIndexes() {
            return List.of(2);
        }

    }
}
