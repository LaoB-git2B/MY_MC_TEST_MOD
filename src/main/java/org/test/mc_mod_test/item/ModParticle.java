package org.test.mc_mod_test.item;

import net.fabricmc.fabric.api.client.particle.v1.ParticleGroupRegistry;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.fabricmc.fabric.impl.client.particle.ParticleProviderRegistryImpl;
import net.minecraft.commands.arguments.ParticleArgument;
import net.minecraft.core.Cloner;
import net.minecraft.core.Registry;
import net.minecraft.core.particles.ParticleLimit;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ParticleStatus;
import net.minecraft.util.ParticleUtils;
import net.minecraft.world.level.block.EndRodBlock;
import net.minecraft.world.level.block.entity.trialspawner.TrialSpawner;

public class ModParticle {
    public static final SimpleParticleType NB_PARTICLE = FabricParticleTypes.simple();

    public static void initialize() {
        Registry.register(BuiltInRegistries.PARTICLE_TYPE,
                Identifier.fromNamespaceAndPath("mc_mod_test",
                        "nb_particle"), NB_PARTICLE);
    }
}
