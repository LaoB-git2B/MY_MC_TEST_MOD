package org.test.mc_mod_test.item;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.commands.arguments.ParticleArgument;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.server.WorldStem;
import net.minecraft.server.level.ParticleStatus;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.WorldData;
import net.minecraft.world.phys.Vec3;

public class ModEvent {
    public static boolean the_player_is_flying = false;

    public static void register() {
        AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> {
            BlockState state = level.getBlockState(pos);

            // Manual spectator check is necessary because AttackBlockCallbacks fire before the spectator check
            if (!player.isSpectator() && player.getMainHandItem().isEmpty() &&
                    state.requiresCorrectToolForDrops() && level instanceof ServerLevel serverLevel) {
                player.hurtServer(serverLevel, level.damageSources().generic(), 1.0F);
            }

            return InteractionResult.PASS;
        });

        AttackEntityCallback.EVENT.register((player, level,
                                             interactionHand, entity, entityHitResult) -> {
            if (!player.isSpectator() && entity.is(EntityTypes.HAPPY_GHAST) && level instanceof ServerLevel serverLevel) {
                player.hurtServer(serverLevel, level.damageSources().generic(), 10000000000F);
            }

            return InteractionResult.PASS;
        });

        ServerTickEvents.START_LEVEL_TICK.register(serverLevel -> {
            for (Player player : serverLevel.players()) {
                if (!player.isSpectator() || !player.isCreative()) {
                    boolean [] wear_nb_armor = { false, false, false, false };

                    if (player.getItemBySlot(EquipmentSlot.CHEST).getItem() == Test1.Armor_CHESTPLATE) {
                        wear_nb_armor[0] = true;
                        player.setSpeed(1000000000f);
                        player.addEffect(new MobEffectInstance(MobEffects.SPEED, 1000, 70));
                        player.addEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 1000, 6));
                        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.SATURATION, 1000, 1000));
                    }
                    else
                    {
                        wear_nb_armor[0] = false;
                    }

                    if (player.getItemBySlot(EquipmentSlot.HEAD).getItem() == Test1.Armor_HELMET) {
                        wear_nb_armor[1] = true;
                        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.CONDUIT_POWER, 1000, 1000));
                    }
                    else
                    {
                        wear_nb_armor[1] = false;
                    }

                    if (player.getItemBySlot(EquipmentSlot.LEGS).getItem() == Test1.Armor_LEGGINGS) {
                        wear_nb_armor[2] = true;
                        player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.WATER_BREATHING, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.RESISTANCE, 1000, 1000));
                    }
                    else
                    {
                        wear_nb_armor[2] = false;
                    }

                    if (player.getItemBySlot(EquipmentSlot.FEET).getItem() == Test1.Armor_BOOTS) {
                        wear_nb_armor[3] = true;
                        player.addEffect(new MobEffectInstance(MobEffects.HEALTH_BOOST, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.INSTANT_HEALTH, 1000, 1000));
                        player.addEffect(new MobEffectInstance(MobEffects.STRENGTH, 1000, 1000));
                    }
                    else
                    {
                        wear_nb_armor[3] = false;
                    }

                    if (wear_nb_armor[0] && wear_nb_armor[1] &&
                            wear_nb_armor[2] && wear_nb_armor[3]) {
                        var abilities = player.getAbilities();

                        abilities.setFlyingSpeed(0.4f);
                        abilities.flying = true;
                        abilities.mayfly = true;
                        player.onUpdateAbilities();
                        the_player_is_flying = true;


                        double x = player.getX();
                        double y = player.getY();
                        double z = player.getZ();
                    }
                    else
                    {
                        var abilities = player.getAbilities();

                        abilities.setFlyingSpeed(0.4f);
                        abilities.flying = false;
                        abilities.mayfly = false;
                        player.onUpdateAbilities();
                        the_player_is_flying = false;
                    }
                }

                if (player.isCreative() || player.isSpectator())
                {
                    var abilities = player.getAbilities();

                    abilities.setFlyingSpeed(0.1f);
                    abilities.flying = true;
                    abilities.mayfly = false;
                    player.onUpdateAbilities();
                }
            }
        });

        ServerTickEvents.END_LEVEL_TICK.register(server -> {
            server.addParticle(ModParticle.NB_PARTICLE, 0.0, 0.0, 0.0,
                    0.0, 0.0, 0.0);
        });
    }
}
