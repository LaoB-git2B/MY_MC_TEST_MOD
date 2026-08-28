package org.test.mc_mod_test.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTag {
    public static TagKey<Item> of(String id) {
        return TagKey.create(Registries.ITEM,
                Identifier.fromNamespaceAndPath(
                        "mc_mod_test", id));
    }
}
