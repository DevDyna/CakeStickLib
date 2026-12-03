package com.devdyna.cakesticklib.api.aspect.logic;

import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.MenuConstructor;
@Deprecated
public interface MenuProvider extends MenuConstructor{
    
    Component getContainerName();

}
