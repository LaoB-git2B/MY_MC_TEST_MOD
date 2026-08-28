package org.test.mc_mod_test.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import net.minecraft.client.particle.EndRodParticle;
import net.minecraft.client.particle.FireflyParticle;
import net.minecraft.client.particle.FireworkParticles;
import net.minecraft.client.particle.ParticleProvider;
import org.test.mc_mod_test.item.ModEvent;
import org.test.mc_mod_test.item.ModParticle;
import org.test.mc_mod_test.worldgen.ModWorldgenProvider;

public class Mc_mod_testClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ModWorldgenProvider.initializeClient();

        ParticleProviderRegistry.getInstance().register(ModParticle.NB_PARTICLE,
                EndRodParticle.Provider::new);
    }
}
