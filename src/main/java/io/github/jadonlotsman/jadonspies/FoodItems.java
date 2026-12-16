package io.github.jadonlotsman.jadonspies;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Consumer;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class FoodItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JadonsPies.MODID);

    public static final DeferredItem<Item> APPLE_PIE
            = registerFood("apple_pie", 8, 0.8F);

    public static final DeferredItem<Item> HONEY_PIE
            = registerFood("honey_pie", 7, 0.65F, true,
            livingEntity -> livingEntity.removeEffectsCuredBy(EffectCures.HONEY));

    public static final DeferredItem<Item> SWEET_BERRY_PIE
            = registerFood("sweet_berry_pie", 6, 0.55F);

    public static final DeferredItem<Item> COCOA_PIE
            = registerFood("cocoa_pie", 8, 0.7F);

    public static final DeferredItem<Item> CHICKEN_PIE
            = registerFood("chicken_pie", 10, 0.7F);

    public static final DeferredItem<Item> CARROT_PIE
            = registerFood("carrot_pie", 8, 0.55F);

    public static final DeferredItem<Item> BEETROOT_PIE
            = registerFood("beetroot_pie", 7, 0.55F);

    public static final DeferredItem<Item> POTATO_PIE
            = registerFood("potato_pie", 7, 0.6F);

    public static final DeferredItem<Item> MUSHROOM_PIE
            = registerFood("mushroom_pie", 6, 0.6F);

    private static DeferredItem<Item> registerFood(String name, int nutrition, float saturation) {
        return registerFood(name, nutrition, saturation, false, null);
    }

    private static DeferredItem<Item> registerFood(String name, int nutrition, float saturation, boolean alwaysEdible, @Nullable Consumer<LivingEntity> onEaten) {
        var food = new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationModifier(saturation);

        if (alwaysEdible)
            food.alwaysEdible();

        FoodProperties foodProps = food.build();

        if (onEaten == null) {
            return ITEMS.registerSimpleItem(name, new Item.Properties().food(foodProps));
        } else {
            return ITEMS.registerItem(name, properties -> new Item(properties) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    ItemStack result = super.finishUsingItem(stack, level, entity);
                    if (!level.isClientSide) {
                        onEaten.accept(entity);
                    }
                    return result;
                }
            }, new Item.Properties().food(foodProps));
        }
    }

    private static final List<DeferredItem<? extends Item>> PIE_TAB_ORDER = List.of(
            POTATO_PIE,
            CARROT_PIE,
            BEETROOT_PIE,
            MUSHROOM_PIE,
            CHICKEN_PIE,
            APPLE_PIE,
            HONEY_PIE,
            SWEET_BERRY_PIE,
            COCOA_PIE
    );

    @SubscribeEvent
    public static void onBuildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() != CreativeModeTabs.FOOD_AND_DRINKS) return;

        ItemStack last = Items.PUMPKIN_PIE.getDefaultInstance();
        for (DeferredItem<? extends Item> deferred : PIE_TAB_ORDER) {
            ItemStack current = deferred.get().getDefaultInstance();
            event.insertAfter(last, current, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            last = current;
        }
    }
}
