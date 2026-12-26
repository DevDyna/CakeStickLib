package com.devdyna.cakesticklib.setup;

import com.devdyna.cakesticklib.setup.registry.*;

import net.neoforged.bus.api.IEventBus;

public class RegistryHub {
        /**
         * DON'T OVERRIDE OR IT WILL LOSE ANY RECIPE TYPES AND HANDLERS!
         */
        public static void register(IEventBus bus) {
                LibHandlers.register(bus);
                LibItems.register(bus);
                LibComponents.register(bus);
                LibRecipeTypes.register(bus);
                LibTags.register(bus);
                LibCreativeTab.register(bus);
                LibBlocks.register(bus);
                LibContainer.register(bus);
                LibFluids.register(bus);
                LibEntities.register(bus);
                LibBlockEntities.register(bus);
        }
}
