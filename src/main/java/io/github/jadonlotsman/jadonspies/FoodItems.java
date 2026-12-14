package io.github.jadonlotsman.jadonspies;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class FoodItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(JadonsPies.MODID);

    public static final DeferredItem<Item> APPLE_PIE = ITEMS.registerSimpleItem(
            "apple_pie",
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(8)
                    .saturationModifier(0.8F)
                    .build())
    );

    public static final DeferredItem<Item> HONEY_PIE = ITEMS.registerItem(
            "honey_pie",
            properties -> new Item(properties) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity livingEntity) {
                    net.minecraft.world.item.ItemStack result = super.finishUsingItem(stack, level, livingEntity);
                    if (!level.isClientSide) {
                        livingEntity.removeEffect(net.minecraft.world.effect.MobEffects.POISON);
                    }
                    return result;
                }
            },
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(0.6F)
                    .alwaysEdible()
                    .build())
    );

    public static final DeferredItem<Item> SWEET_BERRY_PIE = ITEMS.registerSimpleItem(
            "sweet_berry_pie",
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(6)
                    .saturationModifier(0.55F)
                    .build())
    );

    public static final DeferredItem<Item> COCOA_PIE = ITEMS.registerSimpleItem(
            "cocoa_pie",
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(8)
                    .saturationModifier(0.6F)
                    .build())
    );

    public static final DeferredItem<Item> CHICKEN_PIE = ITEMS.registerSimpleItem(
            "chicken_pie",
            new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(10)
                    .saturationModifier(0.6F)
                    .build())
    );
}
