package io.github.jadonlotsman.jadonspies;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FoodItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(JadonsPies.MODID);

    public static final DeferredItem<Item> APPLE_PIE = ITEMS.registerSimpleItem(
            "apple_pie",
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(8)
                    .saturationModifier(0.6F)
                    .build())
    );

    public static final DeferredItem<Item> COCOA_PIE = ITEMS.registerSimpleItem(
            "cocoa_pie",
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(0.4F)
                    .build())
    );

    public static final DeferredItem<Item> SWEET_BERRY_PIE = ITEMS.registerSimpleItem(
            "sweet_berry_pie",
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(5)
                    .saturationModifier(0.5F)
                    .build())
    );
}
