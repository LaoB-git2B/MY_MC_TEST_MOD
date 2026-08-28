package org.test.mc_mod_test.item;

import net.fabricmc.fabric.api.client.model.loading.v1.PreparableModelLoadingPlugin;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.Holder;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;

import java.util.List;
import java.util.Map;

public class ModArmorEffect {
    public static final Map<TagKey<Item>, List<Template>> EFFECTS =
            Map.of(ModTools.WU_DI_ARMOR, List.of(
                    new Template(MobEffects.SPEED, 1000, 1000),
                    new Template(MobEffects.JUMP_BOOST, 1000, 1000),
                    new Template(MobEffects.INSTANT_HEALTH, 1000, 1000),
                    new Template(MobEffects.HEALTH_BOOST, 1000, 1000)
            ));

    private static boolean hasFullArmor(Player player, TagKey<Item> tag) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(tag) &&
                player.getItemBySlot(EquipmentSlot.CHEST).is(tag) &&
                player.getItemBySlot(EquipmentSlot.LEGS).is(tag) &&
                player.getItemBySlot(EquipmentSlot.FEET).is(tag);
    }

    private static void tickPlayer(Player player) {
        for (Map.Entry<TagKey<Item>, List<Template>> entry : EFFECTS.entrySet()) {
            if (hasFullArmor(player, entry.getKey())) {
                applyEffects(player, entry.getValue());
                break;
            }
        }
    }

    private static void applyEffects(Player player, List<Template> effects) {
        for (Template t : effects) {
            MobEffectInstance effectInstance = new MobEffectInstance(t.effect(), t.duration(),
                    t.amplifier(), false, false, true);
            if (!player.hasEffect(effectInstance.getEffect())) {
                player.addEffect(effectInstance);
            }
        }
    }

    public static void register() {
        ServerTickEvents.END_LEVEL_TICK.register(serverLevel -> {
            for (Player player : serverLevel.players()) {
                tickPlayer(player);
            }
        });
    }

    public record Template(Holder<MobEffect> effect,
                           int duration, int amplifier) {}
}
