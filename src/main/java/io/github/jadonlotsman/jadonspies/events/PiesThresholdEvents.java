package io.github.jadonlotsman.jadonspies.events;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import io.github.jadonlotsman.jadonspies.init.ModTags;
import io.github.jadonlotsman.jadonspies.init.ModTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.registries.DeferredItem;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class PiesThresholdEvents {
    public static final int HONEY_PIE_THRESHOLD = 15;

    @SubscribeEvent
    public static void onCraft(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!(event.getCrafting().is(ModTags.Items.PIES))) return;

        if (isThresholdCompleted(player, ModItems.HONEY_PIE, HONEY_PIE_THRESHOLD))
            ModTriggers.HONEY_PIES_THRESHOLD_BAKED.get().trigger(player);
    }

    private static boolean isThresholdCompleted(ServerPlayer player, DeferredItem<Item> concretePie, int threshold) {
        int baked = player.getStats().getValue(Stats.ITEM_CRAFTED.get(concretePie.get()));
        return baked >= threshold;
    }
}
