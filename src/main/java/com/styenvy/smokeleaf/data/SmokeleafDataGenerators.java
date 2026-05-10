package com.styenvy.smokeleaf.data;

import com.styenvy.smokeleaf.SmokeLeafEG;
import com.styenvy.smokeleaf.block.ModBlocks;
import com.styenvy.smokeleaf.item.ModItems;
import com.styenvy.smokeleaf.villager.ModPOITypes;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.tags.PoiTypeTagsProvider;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.PoiTypeTags;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

public final class SmokeleafDataGenerators {
    private SmokeleafDataGenerators() {
    }

    public static void gatherData(GatherDataEvent event) {
        event.createProvider(SmokeleafRecipeProvider::new);
        event.createProvider((output, lookupProvider) -> new SmokeleafBlockTagsProvider(
                output,
                lookupProvider,
                SmokeLeafEG.MODID,
                event.getExistingFileHelper()));
        event.createProvider((output, lookupProvider) -> new SmokeleafPoiTagsProvider(
                output,
                lookupProvider,
                SmokeLeafEG.MODID,
                event.getExistingFileHelper()));
        event.createProvider((output, lookupProvider) -> new LootTableProvider(
                output,
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(SmokeleafBlockLootProvider::new, LootContextParamSets.BLOCK)),
                lookupProvider));
    }

    private static final class SmokeleafRecipeProvider extends RecipeProvider {
        private SmokeleafRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected void buildRecipes(RecipeOutput output) {
            smokeleafCookie(output, ModItems.DREAMBLOOM_COOKIE.get(), ModItems.DREAMBLOOM.get());
            smokeleafCookie(output, ModItems.AMETHYST_HAZE_COOKIE.get(), ModItems.AMETHYST_HAZE.get());
            smokeleafCookie(output, ModItems.CLOUDPETAL_COOKIE.get(), ModItems.CLOUDPETAL.get());
            smokeleafCookie(output, ModItems.CRIMSON_EMBERLEAF_COOKIE.get(), ModItems.CRIMSON_EMBERLEAF.get());
            smokeleafCookie(output, ModItems.DAYDREAM_BLOOM_COOKIE.get(), ModItems.DAYDREAM_BLOOM.get());
            smokeleafCookie(output, ModItems.RUNEGRASS_COOKIE.get(), ModItems.RUNEGRASS.get());
            smokeleafCookie(output, ModItems.SKYBUD_COOKIE.get(), ModItems.SKYBUD.get());
            smokeleafCookie(output, ModItems.DRIFTLEAF_COOKIE.get(), ModItems.DRIFTLEAF.get());
            smokeleafCookie(output, ModItems.MIDNIGHT_GLOW_COOKIE.get(), ModItems.MIDNIGHT_GLOW.get());
            smokeleafCookie(output, ModItems.ALCHEMIST_ASH_COOKIE.get(), ModItems.ALCHEMIST_ASH.get());

            ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COOKIE_TRAY.get())
                    .pattern("I I")
                    .pattern("III")
                    .define('I', Items.IRON_NUGGET)
                    .unlockedBy("has_iron_nugget", has(Items.IRON_NUGGET))
                    .save(output);

            ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.COOKIE_OVEN.get())
                    .pattern("BBB")
                    .pattern("BFB")
                    .pattern("III")
                    .define('B', Items.BRICK)
                    .define('F', Items.FURNACE)
                    .define('I', Items.IRON_INGOT)
                    .unlockedBy("has_furnace", has(Items.FURNACE))
                    .save(output);

            ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, ModItems.GERMINATION_TABLE.get())
                    .pattern("GDG")
                    .pattern("WCW")
                    .pattern("W W")
                    .define('G', Items.GLASS)
                    .define('D', Items.DIRT)
                    .define('W', ItemTags.PLANKS)
                    .define('C', Items.CRAFTING_TABLE)
                    .unlockedBy("has_crafting_table", has(Items.CRAFTING_TABLE))
                    .save(output);
        }

        private static void smokeleafCookie(RecipeOutput output, Item result, ItemLike strain) {
            ShapedRecipeBuilder.shaped(RecipeCategory.FOOD, result, 8)
                    .pattern("WSW")
                    .define('W', Items.WHEAT)
                    .define('S', strain)
                    .unlockedBy("has_" + getItemName(strain), has(strain))
                    .save(output);
        }
    }

    private static final class SmokeleafBlockTagsProvider extends BlockTagsProvider {
        private SmokeleafBlockTagsProvider(
                PackOutput output,
                CompletableFuture<HolderLookup.Provider> lookupProvider,
                String modId,
                @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, modId, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(BlockTags.MAINTAINS_FARMLAND).add(
                    ModBlocks.DREAMBLOOM_CROP.get(),
                    ModBlocks.AMETHYST_HAZE_CROP.get(),
                    ModBlocks.DAYDREAM_BLOOM_CROP.get(),
                    ModBlocks.CLOUDPETAL_CROP.get(),
                    ModBlocks.CRIMSON_EMBERLEAF_CROP.get(),
                    ModBlocks.DRIFTLEAF_CROP.get(),
                    ModBlocks.MIDNIGHT_GLOW_CROP.get(),
                    ModBlocks.RUNEGRASS_CROP.get(),
                    ModBlocks.SKYBUD_CROP.get(),
                    ModBlocks.ALCHEMIST_ASH_CROP.get());
        }
    }

    private static final class SmokeleafPoiTagsProvider extends PoiTypeTagsProvider {
        private SmokeleafPoiTagsProvider(
                PackOutput output,
                CompletableFuture<HolderLookup.Provider> provider,
                String modId,
                @Nullable ExistingFileHelper existingFileHelper) {
            super(output, provider, modId, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(PoiTypeTags.ACQUIRABLE_JOB_SITE).add(
                    ModPOITypes.COOKIE_OVEN_POI.getKey(),
                    ModPOITypes.GERMINATION_TABLE_POI.getKey());
        }
    }

    private static final class SmokeleafBlockLootProvider extends BlockLootSubProvider {
        private SmokeleafBlockLootProvider(HolderLookup.Provider registries) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
        }

        @Override
        protected void generate() {
            dropSelf(ModBlocks.COOKIE_OVEN.get());
            dropSelf(ModBlocks.GERMINATION_TABLE.get());
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return List.of(
                    ModBlocks.COOKIE_OVEN.get(),
                    ModBlocks.GERMINATION_TABLE.get());
        }
    }
}
