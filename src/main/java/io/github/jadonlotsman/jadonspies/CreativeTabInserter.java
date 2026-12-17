package io.github.jadonlotsman.jadonspies;

import net.minecraft.world.item.*;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class CreativeTabInserter {
    private static final List<DeferredItem<? extends Item>> PIE_TAB_ORDER = List.of(
            ModFoodItems.POTATO_PIE,
            ModFoodItems.CARROT_PIE,
            ModFoodItems.BEETROOT_PIE,
            ModFoodItems.MUSHROOM_PIE,
            ModFoodItems.CHICKEN_PIE,
            ModFoodItems.APPLE_PIE,
            ModFoodItems.HONEY_PIE,
            ModFoodItems.SWEET_BERRY_PIE,
            ModFoodItems.COCOA_PIE
    );

    @SubscribeEvent
    public static void onBuildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() != CreativeModeTabs.FOOD_AND_DRINKS) return;

        // Insert baked apple
        event.insertAfter(Items.APPLE.getDefaultInstance(),
                ModFoodItems.BAKED_APPLE.get().getDefaultInstance(),
                CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);

        // Insert pies
        ItemStack last = Items.PUMPKIN_PIE.getDefaultInstance();
        for (DeferredItem<? extends Item> deferred : PIE_TAB_ORDER) {
            ItemStack current = deferred.get().getDefaultInstance();
            event.insertAfter(last, current, CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
            last = current;
        }
    }
}
