package com.devdyna.cakesticklib.setup.common.events;

import java.util.Arrays;

import com.devdyna.cakesticklib.api.RandomUtil;
import com.devdyna.cakesticklib.api.utils.x;
import com.devdyna.cakesticklib.setup.Config;
import com.devdyna.cakesticklib.setup.registry.*;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.level.BlockEvent;

public class PatinaDropEvent {

    @SubscribeEvent
    public static void patinaDropEvent(BlockEvent.BlockToolModificationEvent event) {

        if (!(event.getLevel() instanceof Level level))
            return;

        if (event.getItemAbility() == ItemAbilities.AXE_SCRAPE) {

            if (level.isClientSide())
                return;

            if (!Config.GETTER.getBoolean(Config.Ids.COPPER_SCRAPPING_EVENT).get())
                return;

            if (event.getState().getBlock() instanceof WeatheringCopper oxidize)
                if (Arrays.asList(WeatherState.values()).indexOf(oxidize.getAge()) > 0)
                    if (RandomUtil.rnd50(level))
                        Block.popResourceFromFace(level, event.getPos(), event.getContext().getClickedFace(),
                                x.item(LibItems.PATINA.get(), 1 + (RandomUtil.rnd50(level) ? 1 : 0)));

        }

    }
}