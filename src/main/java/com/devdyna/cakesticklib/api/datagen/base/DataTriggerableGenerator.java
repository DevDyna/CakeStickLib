package com.devdyna.cakesticklib.api.datagen.base;

import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.advancements.criterion.ItemPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public interface DataTriggerableGenerator {

    abstract String getModName();

    default Criterion<InventoryChangeTrigger.TriggerInstance> has(Item item) {
        return InventoryChangeTrigger.TriggerInstance.hasItems(item);
    }

    default Criterion<InventoryChangeTrigger.TriggerInstance> has(ItemPredicate item) {
        return InventoryChangeTrigger.TriggerInstance.hasItems(item);
    }

    default Criterion<InventoryChangeTrigger.TriggerInstance> has(ItemPredicate.Builder item) {
        return InventoryChangeTrigger.TriggerInstance.hasItems(item);
    }

    default Criterion<InventoryChangeTrigger.TriggerInstance> has(HolderLookup.Provider p, TagKey<Item> tag) {
        return has(ItemPredicate.Builder.item().of(p.lookupOrThrow(Registries.ITEM), tag));
    }

}
