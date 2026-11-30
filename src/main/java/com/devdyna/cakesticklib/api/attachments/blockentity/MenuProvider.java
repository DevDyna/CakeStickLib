package com.devdyna.cakesticklib.api.attachments.blockentity;

import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuConstructor;

public interface MenuProvider extends MenuConstructor {

    Component getContainerName();

    default ContainerData getContainerData(){
        return null;
    }

}
