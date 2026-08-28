package org.test.mc_mod_test.docs.datagen;

import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.references.BlockItemIds;
import net.minecraft.references.ItemIds;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import org.test.mc_mod_test.item.ModItems;
import org.test.mc_mod_test.item.ModTools;
import org.test.mc_mod_test.item.Test1;

import static org.test.mc_mod_test.item.Test1.WU_DI_KUANG_REGISTER;

public class ModItemTagProvider extends FabricTagsProvider.ItemTagsProvider {
    public ModItemTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        builder(ModTools.REPAIR_WU_DE)
                .add(WU_DI_KUANG_REGISTER);

        builder(ItemTags.SWORDS)
                .add(Test1.SB_registry)
                .add(ModItems.create("nai_long"));
        builder(ItemTags.PICKAXES)
                .add(ModItems.create("nai_long"))
                .add(ModItems.create("cat_and_dog"));

        builder(ItemTags.HEAD_ARMOR)
                .add(ModItems.create("armor_helmet"));
        builder(ItemTags.CHEST_ARMOR)
                .add(ModItems.create("armor_chestplate"));
        builder(ItemTags.LEG_ARMOR)
                .add(ModItems.create("armor_leggings"));
        builder(ItemTags.FOOT_ARMOR)
                .add(ModItems.create("armor_boots"));

        builder(ModTools.WU_DI_ARMOR)
                .add(Test1.Armor_helmet_key)
                .add(Test1.Armor_chestplate_key)
                .add(Test1.Armor_leggings_key)
                .add(Test1.Armor_boots_key);
    }
}
