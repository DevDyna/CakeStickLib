package com.devdyna.cakesticklib.setup.registry.builders;

import com.devdyna.cakesticklib.api.attachments.item.ItemResourceDecorated;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.registry.LibComponents;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.item.crafting.SelectableRecipe.SingleInputEntry;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.item.crafting.StonecutterRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;

public class Chisel extends Item implements ItemResourceDecorated {

    public Chisel(Properties properties) {
        super(properties.stacksTo(1).component(LibComponents.IDENTIFIER, null));
    }

    @Override
    public InteractionResult useOn(UseOnContext c) {
        var level = c.getLevel();
        var pos = c.getClickedPos();
        var block = level.getBlockState(c.getClickedPos());
        var player = c.getPlayer();
        var item = c.getItemInHand();
        var blockItem = x.item(block);
        var hand = c.getHand();

        if (player.isCrouching()) {
            var id = x.rl(blockItem.getItem());
            if (id == null) {
                return InteractionResult.FAIL;
            }

            item.set(LibComponents.IDENTIFIER, id);
            level.playSound(player, pos, SoundEvents.RESPAWN_ANCHOR_CHARGE, SoundSource.BLOCKS, 1f, 1f);
            player.swing(hand);
        } else {

            if (!item.has(LibComponents.IDENTIFIER))
                return InteractionResult.FAIL;

            var id = item.get(LibComponents.IDENTIFIER);

            player.swing(hand);

            if (id == null)
                return InteractionResult.FAIL;

            var saved = x.getItem(id);

            var recipes = level.recipeAccess().stonecutterRecipes().selectByInput(blockItem);

            if (recipes == null || recipes.isEmpty())
                return InteractionResult.FAIL;

            ItemStack result = null;

            for (SingleInputEntry<StonecutterRecipe> entries : recipes.entries()) {
                var r = entries.recipe().recipe();

                if (r == null || r.isEmpty())
                    continue;

                var output = r.get().value().assemble(new SingleRecipeInput(blockItem)).copy();

                if (output.is(saved)) {
                    result = output;
                    break;
                }
            }

            if (result == null)
                return InteractionResult.FAIL;

            if (saved instanceof BlockItem bi) {
                level.setBlockAndUpdate(pos,
                        bi.getBlock().getStateForPlacement(new BlockPlaceContext(c)));

                if (bi.getBlock() instanceof EntityBlock)
                    level.getBlockEntity(pos).setChanged();

            } else {
                level.removeBlock(pos, false);
                spawnItemDropped(level, player, pos, saved);
            }

            if (result.getCount() > 1)
                for (int j = 0; j < result.getCount() - 1; j++)
                    spawnItemDropped(level, player, pos, saved);

            level.playSound(player, pos, SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundSource.BLOCKS, 1f, 1f);

            return InteractionResult.SUCCESS;
        }
        return InteractionResult.FAIL;

    }

    public void spawnItemDropped(Level level, Player player, BlockPos pos, Item item) {
        if (!player.isCreative() && !player.isSpectator())
            level.addFreshEntity(
                    new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5,
                            x.item(item)));
    }

    @Override
    public Identifier getResource(ItemStack stack) {
        return stack.get(LibComponents.IDENTIFIER);
    }

}