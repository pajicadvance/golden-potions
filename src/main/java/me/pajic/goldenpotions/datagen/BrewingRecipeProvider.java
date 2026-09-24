package me.pajic.goldenpotions.datagen;

//? >26.2 && fabric {

import me.pajic.goldenpotions.potion.ModPotions;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.BrewingRecipeBuilder;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Recipe;
import org.jetbrains.annotations.NotNull;
import java.util.Set;import java.util.concurrent.CompletableFuture;

public class BrewingRecipeProvider extends FabricRecipeProvider {

    private static final Set<Item> CONTAINERS = Set.of(Items.POTION, Items.SPLASH_POTION, Items.LINGERING_POTION);

    public BrewingRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override @NotNull
    protected RecipeProvider createRecipeProvider(
            @NotNull HolderLookup.Provider registries,
            @NotNull BootstrapContext<Recipe<?>> recipes,
            @NotNull BootstrapContext<Advancement> advancements
    ) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {
                buildStartMix(Items.GOLDEN_APPLE, ModPotions.ABSORPTION, output);
                buildMix(ModPotions.ABSORPTION, Items.REDSTONE, ModPotions.LONG_ABSORPTION, output);
                buildMix(ModPotions.ABSORPTION, Items.GLOWSTONE_DUST, ModPotions.STRONG_ABSORPTION, output);
                splashVariant(ModPotions.ABSORPTION, output);
                lingeringVariant(ModPotions.ABSORPTION, output);

                buildStartMix(Items.ENCHANTED_GOLDEN_APPLE, ModPotions.LIFE_ELIXIR, output);
                splashVariant(ModPotions.LIFE_ELIXIR, output);
                lingeringVariant(ModPotions.LIFE_ELIXIR, output);
            }
        };
    }

    private static void buildMix(final Potion input, final Item reagent, final Potion output, RecipeOutput recipeOutput) {
        CONTAINERS.forEach(item -> BrewingRecipeBuilder.brewingMix(
                item, BuiltInRegistries.POTION.wrapAsHolder(input), reagent, BuiltInRegistries.POTION.wrapAsHolder(output)
        ).save(recipeOutput));
    }

    private static void buildStartMix(final Item reagent, final Potion output, RecipeOutput recipeOutput) {
        buildMix(Potions.WATER.value(), reagent, Potions.MUNDANE.value(), recipeOutput);
        buildMix(Potions.AWKWARD.value(), reagent, output, recipeOutput);
    }

    private static void splashVariant(final Potion potion, RecipeOutput recipeOutput) {
        BrewingRecipeBuilder.brewingContainerTransform(
                Items.POTION, BuiltInRegistries.POTION.wrapAsHolder(potion), Items.GUNPOWDER, Items.SPLASH_POTION
        ).save(recipeOutput);
    }

    private static void lingeringVariant(final Potion potion, RecipeOutput recipeOutput) {
        BrewingRecipeBuilder.brewingContainerTransform(
                Items.POTION, BuiltInRegistries.POTION.wrapAsHolder(potion), Items.DRAGON_BREATH, Items.LINGERING_POTION
        ).save(recipeOutput);
    }

    @Override @NotNull
    public String getName() {
        return "Golden Potions Brewing Recipe Provider";
    }
}
//?}
