package com.styenvy.smokeleaf.compat.jei;

import com.styenvy.smokeleaf.SmokeLeafEG;
import com.styenvy.smokeleaf.item.ModItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.RecipeTypes;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.recipe.vanilla.IJeiBrewingRecipe;
import mezz.jei.api.recipe.vanilla.IVanillaRecipeFactory;
import mezz.jei.api.registration.IExtraIngredientRegistration;
import mezz.jei.api.registration.IIngredientAliasRegistration;
import mezz.jei.api.registration.IModInfoRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.ItemLike;

import java.util.List;

@JeiPlugin
public final class SmokeleafJeiPlugin implements IModPlugin {
    private static final ResourceLocation PLUGIN_UID =
            ResourceLocation.fromNamespaceAndPath(SmokeLeafEG.MODID, "jei_plugin");

    @Override
    public ResourceLocation getPluginUid() {
        return PLUGIN_UID;
    }

    @Override
    public void registerExtraIngredients(IExtraIngredientRegistration registration) {
        registration.addExtraItemStacks(potionStacks());
    }

    @Override
    public void registerIngredientAliases(IIngredientAliasRegistration registration) {
        registration.addAliases(VanillaTypes.ITEM_STACK, seedStacks(), List.of(
                "smokeleaf seeds",
                "smokeleaf crop",
                "strain seeds"
        ));
        registration.addAliases(VanillaTypes.ITEM_STACK, strainStacks(), List.of(
                "smokeleaf",
                "smokeleaf strain",
                "brewing ingredient"
        ));
        registration.addAliases(VanillaTypes.ITEM_STACK, cookieStacks(), List.of(
                "smokeleaf cookie",
                "effect cookie"
        ));
        registration.addAliases(VanillaTypes.ITEM_STACK, potionStacks(), List.of(
                "smokeleaf potion",
                "brewing",
                "effect potion"
        ));
        registration.addAliases(VanillaTypes.ITEM_STACK, workstationStacks(), List.of(
                "smokeleaf workstation",
                "villager job site"
        ));
    }

    @Override
    public void registerModInfo(IModInfoRegistration registration) {
        registration.addModAliases(SmokeLeafEG.MODID, "Smokeleaf", "SmokeLeaf", "Smoke Leaf");
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addItemStackInfo(seedStacks(), Component.translatable("jei.smokeleafeg.info.seeds"));
        registration.addItemStackInfo(strainStacks(), Component.translatable("jei.smokeleafeg.info.strains"));
        registration.addItemStackInfo(cookieStacks(), Component.translatable("jei.smokeleafeg.info.cookies"));
        registration.addItemStackInfo(potionStacks(), Component.translatable("jei.smokeleafeg.info.potions"));
        registration.addItemStackInfo(workstationStacks(), Component.translatable("jei.smokeleafeg.info.workstations"));

        registration.addRecipes(RecipeTypes.BREWING, brewingRecipes(registration.getVanillaRecipeFactory()));
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalysts(RecipeTypes.BREWING, Items.BREWING_STAND);
    }

    private static List<ItemStack> seedStacks() {
        return List.of(
                stack(ModItems.DREAMBLOOM_SEEDS.get()),
                stack(ModItems.AMETHYST_HAZE_SEEDS.get()),
                stack(ModItems.CLOUDPETAL_SEEDS.get()),
                stack(ModItems.CRIMSON_EMBERLEAF_SEEDS.get()),
                stack(ModItems.DAYDREAM_BLOOM_SEEDS.get()),
                stack(ModItems.RUNEGRASS_SEEDS.get()),
                stack(ModItems.SKYBUD_SEEDS.get()),
                stack(ModItems.DRIFTLEAF_SEEDS.get()),
                stack(ModItems.MIDNIGHT_GLOW_SEEDS.get()),
                stack(ModItems.ALCHEMIST_ASH_SEEDS.get())
        );
    }

    private static List<ItemStack> strainStacks() {
        return List.of(
                stack(ModItems.DREAMBLOOM.get()),
                stack(ModItems.AMETHYST_HAZE.get()),
                stack(ModItems.CLOUDPETAL.get()),
                stack(ModItems.CRIMSON_EMBERLEAF.get()),
                stack(ModItems.DAYDREAM_BLOOM.get()),
                stack(ModItems.RUNEGRASS.get()),
                stack(ModItems.SKYBUD.get()),
                stack(ModItems.DRIFTLEAF.get()),
                stack(ModItems.MIDNIGHT_GLOW.get()),
                stack(ModItems.ALCHEMIST_ASH.get())
        );
    }

    private static List<ItemStack> cookieStacks() {
        return List.of(
                stack(ModItems.DREAMBLOOM_COOKIE.get()),
                stack(ModItems.AMETHYST_HAZE_COOKIE.get()),
                stack(ModItems.CLOUDPETAL_COOKIE.get()),
                stack(ModItems.CRIMSON_EMBERLEAF_COOKIE.get()),
                stack(ModItems.DAYDREAM_BLOOM_COOKIE.get()),
                stack(ModItems.RUNEGRASS_COOKIE.get()),
                stack(ModItems.SKYBUD_COOKIE.get()),
                stack(ModItems.DRIFTLEAF_COOKIE.get()),
                stack(ModItems.MIDNIGHT_GLOW_COOKIE.get()),
                stack(ModItems.ALCHEMIST_ASH_COOKIE.get())
        );
    }

    private static List<ItemStack> potionStacks() {
        return List.of(
                stack(ModItems.DREAMBLOOM_POTION.get()),
                stack(ModItems.AMETHYST_HAZE_POTION.get()),
                stack(ModItems.CLOUDPETAL_POTION.get()),
                stack(ModItems.CRIMSON_EMBERLEAF_POTION.get()),
                stack(ModItems.DAYDREAM_BLOOM_POTION.get()),
                stack(ModItems.RUNEGRASS_POTION.get()),
                stack(ModItems.SKYBUD_POTION.get()),
                stack(ModItems.DRIFTLEAF_POTION.get()),
                stack(ModItems.MIDNIGHT_GLOW_POTION.get()),
                stack(ModItems.ALCHEMIST_ASH_POTION.get())
        );
    }

    private static List<ItemStack> workstationStacks() {
        return List.of(
                stack(ModItems.COOKIE_OVEN.get()),
                stack(ModItems.GERMINATION_TABLE.get()),
                stack(ModItems.COOKIE_TRAY.get())
        );
    }

    private static List<IJeiBrewingRecipe> brewingRecipes(IVanillaRecipeFactory factory) {
        ItemStack awkwardPotion = awkwardPotionStack();
        return List.of(
                brewingRecipe(factory, "dreambloom", ModItems.DREAMBLOOM.get(), ModItems.DREAMBLOOM_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "amethyst_haze", ModItems.AMETHYST_HAZE.get(), ModItems.AMETHYST_HAZE_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "cloudpetal", ModItems.CLOUDPETAL.get(), ModItems.CLOUDPETAL_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "crimson_emberleaf", ModItems.CRIMSON_EMBERLEAF.get(), ModItems.CRIMSON_EMBERLEAF_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "daydream_bloom", ModItems.DAYDREAM_BLOOM.get(), ModItems.DAYDREAM_BLOOM_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "runegrass", ModItems.RUNEGRASS.get(), ModItems.RUNEGRASS_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "skybud", ModItems.SKYBUD.get(), ModItems.SKYBUD_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "driftleaf", ModItems.DRIFTLEAF.get(), ModItems.DRIFTLEAF_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "midnight_glow", ModItems.MIDNIGHT_GLOW.get(), ModItems.MIDNIGHT_GLOW_POTION.get(), awkwardPotion),
                brewingRecipe(factory, "alchemist_ash", ModItems.ALCHEMIST_ASH.get(), ModItems.ALCHEMIST_ASH_POTION.get(), awkwardPotion)
        );
    }

    private static IJeiBrewingRecipe brewingRecipe(IVanillaRecipeFactory factory, String name, ItemLike ingredient,
                                                   ItemLike result, ItemStack inputPotion) {
        return factory.createBrewingRecipe(
                List.of(stack(ingredient)),
                inputPotion.copy(),
                stack(result),
                ResourceLocation.fromNamespaceAndPath(SmokeLeafEG.MODID, "brewing/" + name)
        );
    }

    private static ItemStack awkwardPotionStack() {
        ItemStack stack = Items.POTION.getDefaultInstance();
        stack.set(DataComponents.POTION_CONTENTS, new PotionContents(Potions.AWKWARD));
        return stack;
    }

    private static ItemStack stack(ItemLike item) {
        return item.asItem().getDefaultInstance();
    }
}
