package io.github.jadonlotsman.jadonspies.handler;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.attachment.PiesPerDayCounter;
import io.github.jadonlotsman.jadonspies.init.ModAttachments;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import io.github.jadonlotsman.jadonspies.init.ModTriggers;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

import java.util.ArrayList;
import java.util.List;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class PiesPerDayHandler {

    @SubscribeEvent
    public static void onCraft(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        ItemStack crafted = event.getCrafting();
        if (!isPie(crafted)) return;

        ServerLevel level = player.serverLevel();
        long currentDay = level.getDayTime() / 24000L;

        PiesPerDayCounter counter = player.getData(ModAttachments.PIE_DAY_COUNTER);
        if (counter.dayNumber != currentDay) {
            counter.dayNumber = currentDay;
            counter.count = 0;
        }

        counter.count++;

        player.setData(ModAttachments.PIE_DAY_COUNTER, counter);
        ModTriggers.PIES_PER_DAY_TRIGGER.get().trigger(player, counter.count);
    }

    private static boolean isPie(ItemStack stack) {
        List<Item> reqPies = new ArrayList<>();
        reqPies.add(Items.PUMPKIN_PIE);

        ModItems.ITEMS.getEntries().stream()
                .filter(holder -> !holder.getId().equals(ModItems.BAKED_APPLE.getId()))
                .forEach(holder -> reqPies.add(holder.get()));

        for (Item pie : reqPies) {
            if (stack.is(pie)) return true;
        }

        return false;
    }
}
