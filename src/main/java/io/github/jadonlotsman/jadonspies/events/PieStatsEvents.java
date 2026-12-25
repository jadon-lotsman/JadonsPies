package io.github.jadonlotsman.jadonspies.events;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.init.ModStats;
import io.github.jadonlotsman.jadonspies.init.ModTags;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.Stats;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class PieStatsEvents {

    @SubscribeEvent
    public static void onCraft(PlayerEvent.ItemCraftedEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!event.getCrafting().is(ModTags.Items.PIES)) return;

        player.awardStat(Stats.CUSTOM.get(ModStats.PIES_BAKED));
    }

    @SubscribeEvent
    public static void onEat(LivingEntityUseItemEvent.Finish event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (!event.getItem().is(ModTags.Items.PIES)) return;

        player.awardStat(Stats.CUSTOM.get(ModStats.PIES_EATEN));
    }
}