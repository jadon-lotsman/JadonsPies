package io.github.jadonlotsman.jadonspies.init;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.stats.StatFormatter;
import net.minecraft.stats.Stats;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class ModStats {
    public static final DeferredRegister<ResourceLocation> CUSTOM_STATS =
            DeferredRegister.create(Registries.CUSTOM_STAT, JadonsPies.MODID);

    public static final ResourceLocation PIES_BAKED = register("pies_baked");
    public static final ResourceLocation PIES_EATEN = register("pies_eaten");

    private static ResourceLocation register(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, name);
        CUSTOM_STATS.register(name, () -> id);
        return id;
    }

    @SubscribeEvent
    public static void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            Stats.CUSTOM.get(PIES_BAKED, StatFormatter.DEFAULT);
            Stats.CUSTOM.get(PIES_EATEN, StatFormatter.DEFAULT);
        });
    }

    public static String statPath(String key) {
        return "stat." + JadonsPies.MODID + "." + key;
    }
}