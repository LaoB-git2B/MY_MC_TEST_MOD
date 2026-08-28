package org.test.mc_mod_test.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.advancements.predicates.ItemPredicate.Builder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.spongepowered.asm.mixin.injection.struct.InjectorGroupInfo;
import net.minecraft.resources.ResourceKey;

import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class Test1 {
    public static final ResourceKey<EquipmentAsset> BIG_SB_KEY =
            ResourceKey.create(EquipmentAssets.ROOT_ID,
                    Identifier.fromNamespaceAndPath("mc_mod_test"
                            , "nb_armor"));

    public static final ArmorMaterial BIG_SB = new ArmorMaterial(
            1000000000, Map.of(ArmorType.HELMET, 1000000000,
            ArmorType.CHESTPLATE, 1000000000, ArmorType.LEGGINGS, 1000000000,
            ArmorType.BOOTS, 1000000000), 30, SoundEvents.ARMOR_EQUIP_NETHERITE,
            1000000000f, 1000000000f,
            ModTools.REPAIR_WU_DE, BIG_SB_KEY);

    public static final ResourceKey<Item> SB_registry = ModItems.create("sb");

    public static final Item SB = ModItems.register(Test1.SB_registry,
        Item::new, new Item.Properties().sword(ModTools.SB, 5000000000f,
                    0.0f));

    public static final ResourceKey<Item> Armor_helmet_key = ModItems.create("armor_helmet");
    public static final ResourceKey<Item> Armor_chestplate_key = ModItems.create("armor_chestplate");
    public static final ResourceKey<Item> Armor_leggings_key = ModItems.create("armor_leggings");
    public static final ResourceKey<Item> Armor_boots_key = ModItems.create("armor_boots");

    public static final Item Armor_HELMET = ModItems.register(
            Armor_helmet_key, Item::new, new Item.Properties()
                    .humanoidArmor(Test1.BIG_SB, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(100000000)));

    public static final Item Armor_CHESTPLATE = ModItems.register(
            Armor_chestplate_key, Item::new, new Item.Properties()
                    .humanoidArmor(Test1.BIG_SB, ArmorType.CHESTPLATE)
            .durability(ArmorType.CHESTPLATE.getDurability(100000000)));

    public static final Item Armor_LEGGINGS = ModItems.register(
            Armor_leggings_key, Item::new, new Item.Properties()
                    .humanoidArmor(Test1.BIG_SB, ArmorType.LEGGINGS)
            .durability(ArmorType.LEGGINGS.getDurability(1000000000)));

    public static final Item Armor_BOOTS = ModItems.register(
            Armor_boots_key, Item::new, new Item.Properties()
            .humanoidArmor(Test1.BIG_SB, ArmorType.BOOTS)
            .durability(ArmorType.BOOTS.getDurability(1000000000)));

    public static final Consumable FOOD_CONSUMABLE = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.STRENGTH, 1000000000,
                    1000000000), 1.0f)).onConsume(
                    new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                            MobEffects.LUCK, 1000000000,
                            1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.JUMP_BOOST, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.SPEED, 1000000000, 1000000000),
                    1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.CONDUIT_POWER, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.HEALTH_BOOST, 1000000000, 2147483647),
                    1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.REGENERATION, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.RESISTANCE, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.WATER_BREATHING, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.NIGHT_VISION, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.INSTANT_HEALTH, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.ABSORPTION, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.SATURATION, 1000000000,
                    1000000000), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new
                    MobEffectInstance(MobEffects.DOLPHINS_GRACE, 1000000000,
                    2147483647), 1.0f)).build();

    public static final Consumable FOOD_CONSUMABLE_ZHI = Consumables.defaultFood()
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.NIGHT_VISION, 6000, 10), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.ABSORPTION, 6000, 10), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.INSTANT_HEALTH, 6000, 10), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.RESISTANCE, 6000, 10), 1.0f))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.SPEED, 6000, 10)))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.STRENGTH, 6000, 10)))
            .onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(
                    MobEffects.JUMP_BOOST, 6000, 5)))
            .build();

    public static final Item NIU_LAI = ModItems.register(ModItems.create("niu_lai"),
            Item::new, new Item.Properties().food(new FoodProperties
                    .Builder().nutrition(1000000000).
                    saturationModifier(1000000000).alwaysEdible().build(), FOOD_CONSUMABLE));

    public static ResourceKey<Item> WU_DI_KUANG_REGISTER = ModItems.create("wu_di_kuang");

    public static final Item WU_DI_KUANG = ModItems.register(WU_DI_KUANG_REGISTER,
            Item::new, new Item.Properties());

    public static final Block WU_DE_KUANG_BLOCK = ModBlocks.register(
            ModBlocks.create("wu_de_kuang_block"), Block::new, BlockBehaviour
                    .Properties.of().sound(SoundType.IRON).requiresCorrectToolForDrops()
                    .strength(1000f)
    );

    public static final Item CAT_AND_DOG = ModItems.register(
            ModItems.create("cat_and_dog"), Item::new, new Item.Properties()
                    .pickaxe(ModTools.SB_1,
                            1000000000f, 0.0f)
    );

    public static final Item NAI_LONG = ModItems.register(
            ModItems.create("nai_long"), Item::new, new Item.Properties()
                    .sword(ModTools.SB_1, 2147483647, 0.0f)
                    .pickaxe(ModTools.SB_1, 2147483647, 0.0f)
    );

    public static final Item ZHI_YING = ModItems.register(
            ModItems.create("zhi_ying"), Item::new, new Item.Properties()
                    .food(new FoodProperties.Builder().nutrition(100)
                            .saturationModifier(100).alwaysEdible().build(),
                            FOOD_CONSUMABLE_ZHI));

    public static final Item CHU_YIN =  ModItems.register(ModItems.create("chu_yin"),
            Item::new, new Item.Properties());

    public static final Block NAI_LONG_BLOCK = ModBlocks.register(ModBlocks.create("nai_long_block"),
            Block::new, BlockBehaviour.Properties.of().sound(SoundType.METAL).requiresCorrectToolForDrops()
                    .strength(1200f));

    public static final Item NAI_LONG_KUANG = ModItems.register(ModItems.create("nai_long_kuang"),
            Item::new, new Item.Properties());

    public static final Block BIG_DOG_BLOCK = ModBlocks.register(ModBlocks.create("big_dog_block"),
            Block::new, BlockBehaviour.Properties.of().sound(SoundType.NETHER_GOLD_ORE).requiresCorrectToolForDrops()
                    .strength(2000f));

    public static final Item BIG_DOG_KUANG = ModItems.register(ModItems.create("big_dog_kuang"),
            Item::new, new Item.Properties());

    public static final Block ROUND_CAT_BLOCK = ModBlocks.register(ModBlocks.create("round_cat_block"),
            Block::new, BlockBehaviour.Properties.of().sound(SoundType.COPPER).requiresCorrectToolForDrops()
                    .strength(1500f));

    public static final Item ROUND_CAT_KUANG = ModItems.register(ModItems.create("round_cat_kuang"),
            Item::new, new Item.Properties());

    public static final Item CHU_YIN_1 = ModItems.register(ModItems.create("chu_yin_1"),
            Item::new, new Item.Properties());

    public static final Item CHU_YIN_2 = ModItems.register(ModItems.create("chu_yin_2"),
            Item::new, new Item.Properties());

    public static final Item NI_ZHOU = ModItems.register(ModItems.create("ni_zhou"),
            Item::new, new Item.Properties());

    public static final Item MO_WAN = ModItems.register(ModItems.create("mo_wan"),
            Item::new, new Item.Properties());

    public static final Item YE_SHEN_GOU_NAI = ModItems.register(ModItems.create("ye_shen_gou_nai"),
            Item::new, new Item.Properties());

    // 注册写前面

    public static final ResourceKey<CreativeModeTab> CUSTOM_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(),
            Identifier.fromNamespaceAndPath("mc_mod_test", "creative_tab"));

    public static final CreativeModeTab CUSTOM_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(SB))
            .title(Component.translatable("mc_mod_test.creative_tab"))
            .displayItems((params, output) -> {
                output.accept(SB);
                output.accept(CAT_AND_DOG);
                output.accept(NAI_LONG);
                output.accept(Armor_HELMET);
                output.accept(Armor_CHESTPLATE);
                output.accept(Armor_LEGGINGS);
                output.accept(Armor_BOOTS);
                output.accept(ZHI_YING);
                output.accept(NIU_LAI);
                output.accept(WU_DI_KUANG);
                output.accept(NAI_LONG_KUANG);
                output.accept(BIG_DOG_KUANG);
                output.accept(ROUND_CAT_KUANG);
                output.accept(WU_DE_KUANG_BLOCK);
                output.accept(NAI_LONG_BLOCK);
                output.accept(BIG_DOG_BLOCK);
                output.accept(ROUND_CAT_BLOCK);
                output.accept(CHU_YIN);
                output.accept(CHU_YIN_1);
                output.accept(CHU_YIN_2);
                output.accept(NI_ZHOU);
                output.accept(MO_WAN);
                output.accept(YE_SHEN_GOU_NAI);
            }).build();

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
                Test1.CUSTOM_CREATIVE_TAB_KEY, Test1.CUSTOM_CREATIVE_TAB);
    }
}
