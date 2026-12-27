package io.github.jadonlotsman.jadonspies.datagen;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.crafting.CompoundIngredient;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider {
    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // APPLE_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.APPLE_PIE.get(), 1)
                .requires(ModItems.BAKED_APPLE.get(), 2)
                .requires(Items.SUGAR)
                .requires(Items.EGG)
                .unlockedBy("has_apple", has(Items.APPLE))
                .unlockedBy("has_baked_apple", has(ModItems.BAKED_APPLE.get()))
                .save(output);

        // BAKED_APPLE — smelting
        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(Items.APPLE),
                        RecipeCategory.FOOD,
                        ModItems.BAKED_APPLE.get(),
                        0.35f,
                        160
                )
                .unlockedBy("has_apple", has(Items.APPLE))
                .save(output, ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, "baked_apple"));

        // BAKED_APPLE — smoking
        SimpleCookingRecipeBuilder.smoking(
                        Ingredient.of(Items.APPLE),
                        RecipeCategory.FOOD,
                        ModItems.BAKED_APPLE.get(),
                        0.35f,
                        80
                )
                .unlockedBy("has_apple", has(Items.APPLE))
                .save(output, ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, "baked_apple_from_smoking"));

        // BEETROOT_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.BEETROOT_PIE.get(), 1)
                .requires(Items.BEETROOT, 3)
                .requires(Items.WHEAT)
                .unlockedBy("has_beetroot", has(Items.BEETROOT))
                .save(output);

        // CARROT_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CARROT_PIE.get(), 1)
                .requires(Items.CARROT)
                .requires(Items.SUGAR)
                .requires(Items.WHEAT)
                .unlockedBy("has_carrot", has(Items.CARROT))
                .save(output);

        // CHICKEN_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CHICKEN_PIE.get(), 1)
                .requires(Items.COOKED_CHICKEN)
                .requires(CompoundIngredient.of(
                        Ingredient.of(Items.BAKED_POTATO),
                        Ingredient.of(Tags.Items.MUSHROOMS)
                ))
                .requires(Items.EGG)
                .requires(Items.WHEAT)
                .unlockedBy("has_chicken", has(Items.CHICKEN))
                .unlockedBy("has_cooked_chicken", has(Items.COOKED_CHICKEN))
                .save(output);

        // COCOA_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.COCOA_PIE.get(), 1)
                .requires(Items.COCOA_BEANS)
                .requires(Items.SUGAR)
                .requires(Items.EGG)
                .requires(Items.WHEAT)
                .unlockedBy("has_cocoa_beans", has(Items.COCOA_BEANS))
                .save(output);

        // HONEY_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.HONEY_PIE.get(), 1)
                .requires(Items.HONEY_BOTTLE, 2)
                .requires(Items.WHEAT)
                .unlockedBy("has_honey_bottle", has(Items.HONEY_BOTTLE))
                .save(output);

        // MUSHROOM_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.MUSHROOM_PIE.get(), 1)
                .requires(Ingredient.of(Tags.Items.MUSHROOMS), 2)
                .requires(Items.SUGAR)
                .requires(Items.WHEAT)
                .unlockedBy("has_mushroom", has(Tags.Items.MUSHROOMS))
                .save(output);

        // POPPY_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.POPPY_PIE.get(), 1)
                .requires(Items.POPPY)
                .requires(Items.SUGAR)
                .requires(Items.EGG)
                .unlockedBy("has_poppy", has(Items.POPPY))
                .save(output);

        // POTATO_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.POTATO_PIE.get(), 1)
                .requires(Items.BAKED_POTATO)
                .requires(Items.SUGAR)
                .requires(Items.WHEAT)
                .unlockedBy("has_potato", has(Items.POTATO))
                .unlockedBy("has_baked_potato", has(Items.BAKED_POTATO))
                .save(output);

        // SWEET_BERRY_PIE
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.SWEET_BERRY_PIE.get(), 1)
                .requires(Items.SWEET_BERRIES)
                .requires(Items.SUGAR)
                .requires(Items.WHEAT)
                .unlockedBy("has_sweet_berries", has(Items.SWEET_BERRIES))
                .save(output);
    }
}
