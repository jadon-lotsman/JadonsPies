package io.github.jadonlotsman.jadonspies;

import io.github.jadonlotsman.jadonspies.init.ModItems;
import net.minecraft.world.item.*;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class CreativeTabInserter {
    private static final List<DeferredItem<? extends Item>> PIE_TAB_ORDER = List.of(
            ModItems.POTATO_PIE,
            ModItems.CARROT_PIE,
            ModItems.BEETROOT_PIE,
            ModItems.MUSHROOM_PIE,
            ModItems.CHICKEN_PIE,
            ModItems.APPLE_PIE,
            ModItems.POPPY_PIE,
            ModItems.HONEY_PIE,
            ModItems.SWEET_BERRY_PIE,
            ModItems.COCOA_PIE
    );

    @SubscribeEvent
    public static void onBuildCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() != CreativeModeTabs.FOOD_AND_DRINKS) return;

        // Insert baked apple
        event.insertAfter(Items.APPLE.getDefaultInstance(),
                ModItems.BAKED_APPLE.get().getDefaultInstance(),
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
