package io.github.jadonlotsman.jadonspies;

import com.mojang.logging.LogUtils;
import io.github.jadonlotsman.jadonspies.init.ModAttachments;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import io.github.jadonlotsman.jadonspies.init.ModStats;
import io.github.jadonlotsman.jadonspies.init.ModTriggers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(JadonsPies.MODID)
public class JadonsPies {
    public static final String MODID = "jadonspies";
    public static final Logger LOGGER = LogUtils.getLogger();

    public JadonsPies(IEventBus modEventBus, ModContainer modContainer) {
        ModAttachments.ATTACHMENTS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        ModTriggers.TRIGGERS.register(modEventBus);
        ModStats.CUSTOM_STATS.register(modEventBus);
    }
}
