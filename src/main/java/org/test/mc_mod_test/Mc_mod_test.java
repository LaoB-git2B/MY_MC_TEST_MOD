package org.test.mc_mod_test;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleProviderRegistry;
import org.test.mc_mod_test.item.*;
import org.test.mc_mod_test.worldgen.ModWorldgenProvider;

public class Mc_mod_test implements ModInitializer {

    @Override
    public void onInitialize() {
        ModWorldgenProvider.initializeClient();
        ModItems.initialize();
        ModWorldgenProvider.initializeClient();
        ModTools.initialize();
        ModBlocks.initialize();
        Test1.initialize();
        ModParticle.initialize();
        ModArmorEffect.register();
        ModEvent.register();
        ModComponents.initialize();
    }
}
