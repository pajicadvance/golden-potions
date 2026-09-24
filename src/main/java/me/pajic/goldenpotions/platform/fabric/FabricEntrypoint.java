package me.pajic.goldenpotions.platform.fabric;

//? fabric {

import dev.kikugie.fletching_table.annotation.fabric.Entrypoint;
import me.pajic.goldenpotions.GoldenPotions;
import me.pajic.goldenpotions.potion.ModPotions;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;

//? <26.3 {
/*import net.fabricmc.fabric.api.registry.FabricPotionBrewingBuilder;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.item.crafting.Ingredient;
*///?} else {
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.fabric.api.resource.v1.pack.PackActivationType;
import net.fabricmc.loader.api.FabricLoader;
//?}

//? <26.1 {
/*import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
*///?} else {
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
//?}

@Entrypoint("main")
public class FabricEntrypoint implements ModInitializer {

	@Override
	public void onInitialize() {
		GoldenPotions.onInitialize();
        ModPotions.init();
        Registry.register(
                BuiltInRegistries.POTION,
                GoldenPotions.id("absorption"),
                ModPotions.ABSORPTION
        );
        Registry.register(
                BuiltInRegistries.POTION,
                GoldenPotions.id("long_absorption"),
                ModPotions.LONG_ABSORPTION
        );
        Registry.register(
                BuiltInRegistries.POTION,
                GoldenPotions.id("strong_absorption"),
                ModPotions.STRONG_ABSORPTION
        );
        Registry.register(
                BuiltInRegistries.POTION,
                GoldenPotions.id("elixir_of_life"),
                ModPotions.LIFE_ELIXIR
        );
        //~ if <26.1 'CreativeModeTabEvents.modifyOutputEvent' -> 'ItemGroupEvents.modifyEntriesEvent'
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(entries ->
                //~ if <26.1 'insertAfter' -> 'addAfter'
                entries.insertAfter(Items.GOLDEN_CARROT, Items.GOLDEN_APPLE, Items.ENCHANTED_GOLDEN_APPLE)
        );
        //? <26.3 {
        /*FabricPotionBrewingBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(
                    Potions.AWKWARD,
                    Ingredient.of(Items.GOLDEN_APPLE),
                    BuiltInRegistries.POTION.wrapAsHolder(ModPotions.ABSORPTION)
            );
            builder.registerPotionRecipe(
                    BuiltInRegistries.POTION.wrapAsHolder(ModPotions.ABSORPTION),
                    Ingredient.of(Items.REDSTONE),
                    BuiltInRegistries.POTION.wrapAsHolder(ModPotions.LONG_ABSORPTION)
            );
            builder.registerPotionRecipe(
                    BuiltInRegistries.POTION.wrapAsHolder(ModPotions.ABSORPTION),
                    Ingredient.of(Items.GLOWSTONE_DUST),
                    BuiltInRegistries.POTION.wrapAsHolder(ModPotions.STRONG_ABSORPTION)
            );
            builder.registerPotionRecipe(
                    Potions.AWKWARD,
                    Ingredient.of(Items.ENCHANTED_GOLDEN_APPLE),
                    BuiltInRegistries.POTION.wrapAsHolder(ModPotions.LIFE_ELIXIR)
            );
        });
        *///?} else {
        FabricLoader.getInstance().getModContainer(GoldenPotions.MOD_ID).ifPresent(container ->
                ResourceLoader.registerBuiltinPack(
                        GoldenPotions.id("brewing_recipes"),
                        container,
                        Component.translatable("goldenpotions.pack.brewing_recipes"),
                        PackActivationType.ALWAYS_ENABLED
                )
        );
        //?}
	}
}
//?}
