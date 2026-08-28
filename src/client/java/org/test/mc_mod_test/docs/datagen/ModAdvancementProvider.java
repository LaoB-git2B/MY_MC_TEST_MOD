package org.test.mc_mod_test.docs.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.advancements.triggers.*;
//import net.minecraft.advancements.predicates.
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.SimpleCriterionTrigger;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.renderer.block.dispatch.multipart.Condition;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestSequence;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.npc.InventoryCarrier;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.level.levelgen.SurfaceRules;
import org.spongepowered.asm.mixin.injection.Constant;
import org.test.mc_mod_test.item.Test1;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends FabricAdvancementProvider {
    public ModAdvancementProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    @Override
    public void generateAdvancement(HolderLookup.Provider wrapperLookup, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder getWu_di = Advancement.Builder.advancement().display(
                        Test1.WU_DI_KUANG, Component.literal("无敌之进度"), Component.literal("这似乎有一段神秘过往"),
                        Identifier.fromNamespaceAndPath("mc_mod_test",
                                "gui/advancements/backgrounds/adventure"),
                        AdvancementType.TASK, true, true, false
                ).addCriterion("got_wu_di_kuang", InventoryChangeTrigger.TriggerInstance.hasItems(Test1.WU_DI_KUANG))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/root"));

        final HolderLookup.RegistryLookup<Item> itemLookup = wrapperLookup.lookupOrThrow(Registries.ITEM);

        AdvancementHolder get_chu_yin = Advancement.Builder.advancement().parent(getWu_di)
                .display(Test1.CHU_YIN, Component.literal("催化剂这一块"),
                        Component.literal("我就炸俞(细节)你气不气i🤣🤣🤣"), null, AdvancementType.TASK,
                        true, true, false)
                .addCriterion("got_chu_yin", InventoryChangeTrigger.TriggerInstance.hasItems(Test1.CHU_YIN))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_chu_yin"));

        AdvancementHolder get_ni_zhou = Advancement.Builder.advancement().parent(get_chu_yin)
                .display(Test1.NI_ZHOU, Component.literal("尼肘"), Component.literal("饿，就吃饭！！"),
                        null, AdvancementType.TASK, true, true, false)
                .addCriterion("got_ni_zhou", InventoryChangeTrigger.TriggerInstance.hasItems(Test1.NI_ZHOU))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_ni_zhou"));

        AdvancementHolder get_mo_wan = Advancement.Builder.advancement().parent(get_ni_zhou).display(Test1.MO_WAN,
                        Component.literal("怎么一半灵珠一半魔丸的"), Component.literal("助我破鼎！！！！！"),
                        null, AdvancementType.TASK, true, true, false)
                .addCriterion("got_mo_wan", InventoryChangeTrigger.TriggerInstance.hasItems(Test1.MO_WAN))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_mo_wan"));

        AdvancementHolder getKai_jia = Advancement.Builder.advancement().parent(get_mo_wan).display(
                Test1.Armor_CHESTPLATE, Component.literal("什么，无敌铠甲"),
                Component.literal("低调i🤫🤫🤫🤫"), null,
                AdvancementType.TASK, true, true, false
        ).addCriterion("got_wu_di_kai_jia", InventoryChangeTrigger.TriggerInstance.hasItems(
                Test1.Armor_CHESTPLATE)).save(consumer,
                Identifier.withDefaultNamespace("mc_mod_test/got_wu_di_kai_jia"));

        Advancement.Builder.advancement().parent(getKai_jia).display(Test1.WU_DE_KUANG_BLOCK,
                Component.literal("铠甲合体!!!!!!!"), Component.literal("NB!! 温馨提示：你神了"),
            null, AdvancementType.TASK, true, true, false)
                .addCriterion("got_leggings", InventoryChangeTrigger.
                        TriggerInstance.hasItems(Test1.Armor_LEGGINGS)).addCriterion("got_boots",
                        InventoryChangeTrigger.TriggerInstance.hasItems(Test1.Armor_BOOTS))
                .addCriterion("got_chestplate",  InventoryChangeTrigger.TriggerInstance.
                        hasItems(Test1.Armor_CHESTPLATE)).addCriterion("got_helmet", InventoryChangeTrigger
                        .TriggerInstance.hasItems(Test1.Armor_HELMET)).save(consumer,
                        Identifier.withDefaultNamespace("mc_mod_test/got_nb_tao"));

        AdvancementHolder get_sb = Advancement.Builder.advancement().parent(get_mo_wan).display(Test1.SB,
                Component.literal("嘉豪！！！"), Component.literal("十年前的愁难道不报了吗？"),
                null, AdvancementType.TASK, true, true, false)
                .addCriterion("got_sb", InventoryChangeTrigger.TriggerInstance.hasItems(Test1.SB))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_sb"));

        AdvancementHolder get_cat_and_dog = Advancement.Builder.advancement().parent(get_sb).display(
                Test1.CAT_AND_DOG, Component.literal("耄耋与大狗，嚼嚼嚼"),
                Component.literal("你挖的没我快！你信不信？"), null,
                AdvancementType.TASK, true, true, false
        ).addCriterion("got_cat_and_dog", InventoryChangeTrigger.TriggerInstance.hasItems(Test1.CAT_AND_DOG))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_cat_and_dog"));

        Advancement.Builder.advancement().parent(get_cat_and_dog).display(Test1.NAI_LONG,
                Component.literal("无敌奶龙"), Component.literal("我挖的比你快，你不炸了吗？"),
                null, AdvancementType.TASK, true, true, false)
                .addCriterion("got_nai_long", InventoryChangeTrigger.TriggerInstance.hasItems(Test1.NAI_LONG))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_nai_long"));

        AdvancementHolder get_zhi_ying = Advancement.Builder.advancement().parent(get_mo_wan).display(Test1.ZHI_YING,
                Component.literal("神的开端"), Component.literal("你干嘛？嗨嗨哟"), null, AdvancementType.TASK,
                true, true, false).addCriterion("get_zhi_ying",
                InventoryChangeTrigger.TriggerInstance.hasItems(Test1.ZHI_YING))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_zhi_ying"));

        AdvancementHolder get_niu_lai = Advancement.Builder.advancement().parent(get_zhi_ying).display(Test1.NIU_LAI,
                        Component.literal("这期真神了！！！！"),
                Component.literal("你知道吗？并不是所有的无敌都是无敌！！！"), null, AdvancementType.TASK,
                true, true, false).addCriterion("get_niu_lai",
                InventoryChangeTrigger.TriggerInstance.hasItems(Test1.NIU_LAI))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_niu_lai"));

        Advancement.Builder.advancement().parent(get_niu_lai).display(Test1.NIU_LAI, Component.literal(
                "君临天下 Pro Max"), Component.literal("坏了，这期真是神人了！！！"), null, AdvancementType.TASK,
                true, true, false).addCriterion("get_niu_lai_nb",
                        ConsumeItemTrigger.TriggerInstance.usedItem(null, Test1.NIU_LAI))
                .save(consumer, Identifier.withDefaultNamespace("mc_mod_test/got_niu_lai_nb"));

        consumer.accept(getWu_di);
    }
}
