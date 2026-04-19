package com.github.toukencraft.bringin.tags;

import com.github.toukencraft.bringin.BringIn;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ItemTags {
    public static final TagKey<Item> BRING_IN = bind("bring_in");
    public static final TagKey<Item> KEEP_ON_DEATH = bind("keep_on_death");

    private static TagKey<Item> bind(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(BringIn.MOD_ID, name));
    }
}
