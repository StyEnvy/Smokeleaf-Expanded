package com.styenvy.smokeleaf.item;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionContents;
import org.jetbrains.annotations.NotNull;

import net.minecraft.network.chat.Component;
import java.util.List;
import java.util.function.Supplier;

/**
 * Simple potion item that:
 * - Uses the vanilla potion bottle and behavior.
 * - Pre-fills its default stack with the specified custom Potion.
 * No custom container, no custom bottle — just a normal PotionItem with a preset PotionContents.
 */
public class SmokeleafPotionItem extends PotionItem {

    private final Supplier<ResourceKey<Potion>> potionKey;

    public SmokeleafPotionItem(Supplier<ResourceKey<Potion>> potionKey, Item.Properties properties) {
        super(properties);
        this.potionKey = potionKey;
    }

    @Override
    public @NotNull ItemStack getDefaultInstance() {
        ItemStack stack = super.getDefaultInstance();
        Holder<Potion> holder = BuiltInRegistries.POTION.getHolderOrThrow(this.potionKey.get());
        stack.set(DataComponents.POTION_CONTENTS, new PotionContents(holder));
        return stack;
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context,
                                @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        if (stack.has(DataComponents.POTION_CONTENTS)) {
            super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
            return;
        }

        ItemStack tooltipStack = stack.copy();
        Holder<Potion> holder = BuiltInRegistries.POTION.getHolderOrThrow(this.potionKey.get());
        tooltipStack.set(DataComponents.POTION_CONTENTS, new PotionContents(holder));
        super.appendHoverText(tooltipStack, context, tooltipComponents, tooltipFlag);
    }

    /**
     * Helper to create a ResourceKey<Potion> for your custom potions.
     */
    public static ResourceKey<Potion> key(String modId, String path) {
        return ResourceKey.create(
                Registries.POTION,
                ResourceLocation.fromNamespaceAndPath(modId, path)
        );
    }
}
