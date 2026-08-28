package org.test.mc_mod_test.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricDynamicRegistryProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.test.mc_mod_test.item.ModBlocks;
import org.test.mc_mod_test.item.Test1;

import java.rmi.registry.Registry;
import java.util.concurrent.CompletableFuture;

public class ModWorldgenProvider {
    public static final ResourceKey<PlacedFeature> WU_DI_KUANG_PLACED_KEY =
            ResourceKey.create(Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath("mc_mod_test", "wu_de_kuang_block"));

    public static final ResourceKey<PlacedFeature> NAI_LONG_KUANG_PLACED_KEY =
            ResourceKey.create(Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath("mc_mod_test", "nai_long_block"));

    public static final ResourceKey<PlacedFeature> BIG_DOG_PLACED_KEY =
            ResourceKey.create(Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath("mc_mod_test", "big_dog_block"));

    public static final ResourceKey<PlacedFeature> ROUND_CAT_PLACED_KEY =
            ResourceKey.create(Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath("mc_mod_test", "round_cat_block"));

    public static void initializeClient() {
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES, WU_DI_KUANG_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES, NAI_LONG_KUANG_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES, BIG_DOG_PLACED_KEY);
        BiomeModifications.addFeature(BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_ORES, ROUND_CAT_PLACED_KEY);
    }
}
