package org.test.mc_mod_test.item;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class ModTools {
    public static final TagKey<Item> REPAIR_WU_DE =
            TagKey.create(BuiltInRegistries.ITEM.key(),
                    Identifier.fromNamespaceAndPath("mc_mod_test",
                            "repairs_nb_things"));

    public static final TagKey<Item> WU_DI_ARMOR =
            TagKey.create(BuiltInRegistries.ITEM.key(),
                    Identifier.fromNamespaceAndPath("mc_mod_test",
                            "nb_armor_key"));

    public static final ToolMaterial SB = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 100000000,
            10f, 500000000, 1000000000,
            REPAIR_WU_DE);

    public static final ToolMaterial SB_1 = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 100000000,
            1000000000f, 500000000, 1000000000,
            REPAIR_WU_DE);

    public static void initialize() {}
}
