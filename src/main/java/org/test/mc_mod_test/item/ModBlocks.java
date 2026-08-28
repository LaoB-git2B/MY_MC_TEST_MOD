package org.test.mc_mod_test.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.references.BlockItemId;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;

public class ModBlocks {
    public static Block register(BlockItemId id, Function<BlockBehaviour.Properties, Block>
            blockFactory, BlockBehaviour.Properties properties) {
        // Create the block instance
        Block block = Blocks.register(id.block(), blockFactory, properties);

        // Create the block item instance
        BlockItem blockItem = new BlockItem(block, new Item.Properties()
                .useBlockDescriptionPrefix().setId(id.item()));
        Registry.register(BuiltInRegistries.ITEM, id.item(), blockItem);

        return block;
    }

    public static BlockItemId create(String name) {
        Identifier id = Identifier.fromNamespaceAndPath("mc_mod_test", name);
        return BlockItemId.create(id, id);
    }

    public static void initialize() {}
}
