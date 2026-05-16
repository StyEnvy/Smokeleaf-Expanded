package com.styenvy.smokeleaf.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class SmokeleafCookieItem extends Item {
    public SmokeleafCookieItem(Properties properties) {
        super(properties);
    }

    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context,
                                @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);

        FoodProperties food = stack.getFoodProperties(null);
        if (food == null || food.effects().isEmpty()) {
            return;
        }

        tooltipComponents.add(Component.translatable("tooltip.smokeleafeg.when_eaten")
                .withStyle(ChatFormatting.DARK_PURPLE));
        PotionContents.addPotionTooltip(
                food.effects().stream().map(FoodProperties.PossibleEffect::effect).toList(),
                tooltipComponents::add,
                1.0F,
                context.tickRate());
    }
}
