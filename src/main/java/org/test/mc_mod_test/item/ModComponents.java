package org.test.mc_mod_test.item;

import net.fabricmc.fabric.api.item.v1.ItemComponentTooltipProviderRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

import java.util.function.Consumer;

public record ModComponents(int clickCount) implements TooltipProvider {
    @Override
    public void addToTooltip(Item.TooltipContext tooltip,
                             Consumer<Component> textConsumer,
                             TooltipFlag type, DataComponentGetter components) {
        textConsumer.accept(Component.translatable(
                "item.mc_mod_test.sb.info",
                this.clickCount).withStyle(ChatFormatting.GOLD));
    }

    public static void initialize() {
        ItemComponentTooltipProviderRegistry.addAfter(DataComponents.DAMAGE, Registry.register(
                BuiltInRegistries.DATA_COMPONENT_TYPE,
                Identifier.fromNamespaceAndPath("mc_mod_test", "tooltip"),
                DataComponentType.<ComponentWithTooltip>builder().persistent(ComponentWithTooltip.CODEC).build()));
    }
}

