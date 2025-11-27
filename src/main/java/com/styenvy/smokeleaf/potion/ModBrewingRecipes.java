package com.styenvy.smokeleaf.potion;

import com.styenvy.smokeleaf.item.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionBrewing;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.crafting.DataComponentIngredient;
import net.neoforged.neoforge.event.brewing.RegisterBrewingRecipesEvent;

/**
 * Registers all SmokeLeafEG brewing recipes.
 *
 * The important bit for us is that the final brewed result is our custom
 * SmokeleafPotionItem (with our bottle models/textures) instead of the
 * vanilla Items.POTION.
 *
 * We achieve this by using NeoForge's DataComponentIngredient and
 * PotionBrewing.Builder#addRecipe(Ingredient, Ingredient, ItemStack),
 * which allows arbitrary output stacks (including custom items).
 */
public final class ModBrewingRecipes {

    private ModBrewingRecipes() {
    }

    public static void onRegisterBrewing(RegisterBrewingRecipesEvent event) {
        PotionBrewing.Builder builder = event.getBuilder();

        // Base that all Smokeleaf potions brew from: a vanilla AWKWARD potion
        // in a normal potion bottle. We use a DataComponentIngredient so that
        // we only match stacks whose POTION_CONTENTS == Potions.AWKWARD.
        Ingredient awkwardPotion = DataComponentIngredient.of(
                false, // partial match: require our component, but allow others (lore, glint, etc.)
                () -> DataComponents.POTION_CONTENTS,
                new PotionContents(Potions.AWKWARD),
                Items.POTION
        );

        // Dreambloom: Awkward + Dreambloom -> Dreambloom Potion (custom bottle)
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.DREAMBLOOM.get(),
                ModItems.DREAMBLOOM_POTION.get());

        // Daydream Bloom
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.DAYDREAM_BLOOM.get(),
                ModItems.DAYDREAM_BLOOM_POTION.get());

        // Cloudpetal
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.CLOUDPETAL.get(),
                ModItems.CLOUDPETAL_POTION.get());

        // Crimson Emberleaf
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.CRIMSON_EMBERLEAF.get(),
                ModItems.CRIMSON_EMBERLEAF_POTION.get());

        // Runegrass
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.RUNEGRASS.get(),
                ModItems.RUNEGRASS_POTION.get());

        // Driftleaf
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.DRIFTLEAF.get(),
                ModItems.DRIFTLEAF_POTION.get());

        // Midnight Glow
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.MIDNIGHT_GLOW.get(),
                ModItems.MIDNIGHT_GLOW_POTION.get());

        // Amethyst Haze
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.AMETHYST_HAZE.get(),
                ModItems.AMETHYST_HAZE_POTION.get());

        // Skybud
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.SKYBUD.get(),
                ModItems.SKYBUD_POTION.get());

        // Alchemist's Ash
        addSmokeleafRecipe(builder,
                awkwardPotion,
                ModItems.ALCHEMIST_ASH.get(),
                ModItems.ALCHEMIST_ASH_POTION.get());
    }

    /**
     * Registers a single "Awkward + ingredient -> custom Smokeleaf potion item"
     * brewing recipe.
     */
    private static void addSmokeleafRecipe(PotionBrewing.Builder builder,
                                           Ingredient basePotion,
                                           Item ingredient,
                                           Item resultItem) {
        builder.addRecipe(
                basePotion,                 // goes in the bottle slots (0–2)
                Ingredient.of(ingredient),  // goes in the top ingredient slot
                resultItem.getDefaultInstance() // our custom SmokeleafPotionItem stack
        );
    }
}
