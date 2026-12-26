package io.github.jadonlotsman.jadonspies.events;

import com.mojang.logging.LogUtils;
import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.attachment.PieChainState;
import io.github.jadonlotsman.jadonspies.init.ModAttachments;
import io.github.jadonlotsman.jadonspies.init.ModTags;
import io.github.jadonlotsman.jadonspies.init.ModTriggers;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.slf4j.Logger;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class PieChainEvents {
    private static final int GAP_TICKS = 2 * 60 * 20;
    public static final Logger LOGGER = LogUtils.getLogger();

    @SubscribeEvent
    public static void onCraft(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!(event.getCrafting().is(ModTags.Items.PIES))) return;

        long now = player.level().getGameTime();
        PieChainState state = player.getData(ModAttachments.PIE_CHAIN);

        boolean broken = !state.hasChain() || now - state.lastPieTime() > GAP_TICKS;
        long chainStart = broken ? now : state.chainStart();

        LOGGER.info("Chain duration: " + (now - chainStart));

        player.setData(ModAttachments.PIE_CHAIN, new PieChainState(chainStart, now));
        ModTriggers.PIE_CHAIN_DURATION.get().trigger(player, now - chainStart);
    }
}
