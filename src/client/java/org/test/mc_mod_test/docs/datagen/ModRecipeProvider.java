package org.test.mc_mod_test.docs.datagen;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditions;
import org.test.mc_mod_test.item.Test1;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            @Override
            public void buildRecipes() {
                HolderLookup.RegistryLookup<Item> itemLookup = registries.lookupOrThrow(Registries.ITEM);

                shapeless(RecipeCategory.MISC, Test1.CHU_YIN, 1)
                        .requires(Items.WOODEN_SWORD)
                        .requires(Items.STONE_SWORD)
                        .requires(Items.IRON_SWORD)
                        .requires(Items.GOLDEN_SWORD)
                        .requires(Items.DIAMOND_SWORD)
                        .requires(Items.NETHERITE_SWORD)
                        .requires(Items.COPPER_SWORD)
                        .requires(Test1.NAI_LONG_KUANG)
                        .requires(Test1.WU_DI_KUANG)
                        .group("craft_chu_yin")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shapeless(RecipeCategory.MISC, Test1.CHU_YIN_1, 1)
                        .requires(Items.EMERALD_BLOCK)
                        .requires(Items.LAPIS_BLOCK)
                        .requires(Items.COPPER_BLOCK.asList().getFirst())
                        .requires(Items.IRON_BLOCK)
                        .requires(Items.GOLD_BLOCK)
                        .requires(Items.DIAMOND_BLOCK)
                        .requires(Items.NETHERITE_BLOCK)
                        .requires(Items.DRAGON_HEAD)
                        .requires(Test1.CHU_YIN)
                        .group("craft_chu_yin_1")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shapeless(RecipeCategory.MISC, Test1.CHU_YIN_2, 1)
                    .requires(Items.BEACON)
                    .requires(Items.SPONGE)
                    .requires(Items.ELYTRA)
                    .requires(Items.DRAGON_HEAD)
                    .requires(Items.NETHERITE_BLOCK)
                    .requires(Items.BLUE_ICE)
                    .requires(Items.OBSIDIAN)
                    .requires(Items.POISONOUS_POTATO)
                    .requires(Test1.CHU_YIN_1)
                    .group("craft_chu_yin_2")
                    .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                            has(Items.CRAFTING_TABLE))
                    .save(output);

                shapeless(RecipeCategory.MISC, Test1.NI_ZHOU, 1)
                    .requires(Items.LARGE_FERN)
                    .requires(Items.TALL_GRASS)
                    .requires(Items.DIAMOND_HORSE_ARMOR)
                    .requires(Items.NAUTILUS_SHELL)
                    .requires(Items.DEEPSLATE_EMERALD_ORE)
                    .requires(Items.TOTEM_OF_UNDYING)
                    .requires(Items.MUSIC_DISC_11)
                    .requires(Items.MUSIC_DISC_5)
                    .requires(Test1.CHU_YIN_2)
                    .group("craft_ni_zhou")
                    .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                            has(Items.CRAFTING_TABLE))
                    .save(output);

                shaped(RecipeCategory.MISC, Test1.MO_WAN, 1)
                    .pattern("aaa")
                    .pattern("aba")
                    .pattern("aaa")
                    .define('a', Items.NETHERITE_BLOCK)
                    .define('b', Test1.NI_ZHOU)
                    .group("craft_mo_wan")
                    .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                            has(Items.CRAFTING_TABLE))
                    .save(output);

                shapeless(RecipeCategory.MISC, Test1.YE_SHEN_GOU_NAI, 1)
                    .requires(Test1.WU_DI_KUANG)
                    .requires(Test1.NAI_LONG_KUANG)
                    .requires(Test1.ROUND_CAT_KUANG)
                    .requires(Test1.BIG_DOG_KUANG)
                    .requires(Test1.MO_WAN)
                    .group("craft_ye_shen_gou_nai")
                    .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                            has(Items.CRAFTING_TABLE))
                    .save(output);

                shaped(RecipeCategory.TOOLS, Test1.SB, 1)
                        .pattern(" a ")
                        .pattern("bab")
                        .pattern(" a ")
                        .define('a', Test1.WU_DI_KUANG)
                        .define('b', Test1.YE_SHEN_GOU_NAI)
                        .group("craft_sb")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.TOOLS, Test1.CAT_AND_DOG, 1)
                        .pattern("dbd")
                        .pattern("abc")
                        .pattern(" b ")
                        .define('a', Test1.ROUND_CAT_KUANG)
                        .define('b', Test1.WU_DI_KUANG)
                        .define('c', Test1.BIG_DOG_KUANG)
                        .define('d', Test1.MO_WAN)
                        .group("craft_cat_and_dog")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.TOOLS, Test1.NAI_LONG, 1)
                        .pattern("aba")
                        .pattern("cdc")
                        .pattern(" e ")
                        .define('a', Test1.MO_WAN)
                        .define('b', Test1.SB)
                        .define('c', Test1.NAI_LONG_KUANG)
                        .define('d', Test1.CAT_AND_DOG)
                        .define('e', Test1.WU_DI_KUANG)
                        .group("craft_nai_long")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.MISC, Test1.ZHI_YING, 1)
                        .pattern("aaa")
                        .pattern("aba")
                        .pattern("aaa")
                        .define('a', Test1.MO_WAN)
                        .define('b', Items.GOLDEN_APPLE)
                        .group("craft_zhi_ying")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.MISC, Test1.NIU_LAI, 1)
                        .pattern("aaa")
                        .pattern("aba")
                        .pattern("aaa")
                        .define('a', Test1.ZHI_YING)
                        .define('b', Test1.YE_SHEN_GOU_NAI)
                        .group("craft_niu_lai")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.MISC, Test1.Armor_HELMET, 1)
                        .pattern("aba")
                        .pattern("c c")
                        .define('a', Test1.WU_DI_KUANG)
                        .define('b', Test1.YE_SHEN_GOU_NAI)
                        .define('c', Test1.NAI_LONG_KUANG)
                        .group("craft_nb_helmet")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.MISC, Test1.Armor_CHESTPLATE, 1)
                        .pattern("a a")
                        .pattern("cbc")
                        .pattern("ada")
                        .define('a', Test1.YE_SHEN_GOU_NAI)
                        .define('b', Test1.WU_DI_KUANG)
                        .define('c', Test1.MO_WAN)
                        .define('d', Test1.NAI_LONG_KUANG)
                        .group("craft_nb_chestplate")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.MISC, Test1.Armor_LEGGINGS, 1)
                        .pattern("aba")
                        .pattern("c c")
                        .pattern("a a")
                        .define('a', Test1.YE_SHEN_GOU_NAI)
                        .define('b', Test1.WU_DI_KUANG)
                        .define('c', Test1.MO_WAN)
                        .group("craft_nb_leggings")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);

                shaped(RecipeCategory.MISC, Test1.Armor_BOOTS, 1)
                        .pattern("a a")
                        .pattern("c c")
                        .pattern("a a")
                        .define('a', Test1.YE_SHEN_GOU_NAI)
                        .define('c', Test1.WU_DI_KUANG)
                        .group("craft_nb_boots")
                        .unlockedBy(getHasName(Items.CRAFTING_TABLE),
                                has(Items.CRAFTING_TABLE))
                        .save(output);
            }
        };
    }

    @Override
    public String getName() {
        return "ModRecipeProvider";
    }
}