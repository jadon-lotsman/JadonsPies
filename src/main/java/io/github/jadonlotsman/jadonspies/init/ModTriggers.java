package io.github.jadonlotsman.jadonspies.init;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.trigger.HoneyCureTrigger;
import io.github.jadonlotsman.jadonspies.trigger.PieChainDurationTrigger;
import io.github.jadonlotsman.jadonspies.trigger.PiesThresholdTrigger;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTriggers {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS =
            DeferredRegister.create(Registries.TRIGGER_TYPE, JadonsPies.MODID);

    public static final DeferredHolder<CriterionTrigger<?>, PieChainDurationTrigger> PIE_CHAIN_DURATION =
            TRIGGERS.register("pie_chain", PieChainDurationTrigger::new);

    public static final DeferredHolder<CriterionTrigger<?>, HoneyCureTrigger> HONEY_CURE =
            TRIGGERS.register("honey_cure", HoneyCureTrigger::new);

    public static final DeferredHolder<CriterionTrigger<?>, PiesThresholdTrigger> HONEY_PIES_THRESHOLD_BAKED =
            TRIGGERS.register("honey_pie_threshold_baked", PiesThresholdTrigger::new);
}