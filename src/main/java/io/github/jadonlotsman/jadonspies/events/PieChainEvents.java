package io.github.jadonlotsman.jadonspies.events;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.attachment.PieChainState;
import io.github.jadonlotsman.jadonspies.init.ModAttachments;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import io.github.jadonlotsman.jadonspies.init.ModTriggers;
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
public class PieChainEvents {
    private static final int GAP_TICKS = 2 * 60 * 20;

    @SubscribeEvent
    public static void onCraft(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!isPie(event.getCrafting())) return;

        long now = player.level().getGameTime();
        PieChainState state = player.getData(ModAttachments.PIE_CHAIN);

        boolean broken = !state.hasChain() || now - state.lastPieTime > GAP_TICKS;
        long chainStart = broken ? now : state.chainStart;

        player.setData(ModAttachments.PIE_CHAIN, new PieChainState(chainStart, now));

        ModTriggers.PIE_CHAIN_DURATION.get().trigger(player, now - chainStart);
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
