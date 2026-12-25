package io.github.jadonlotsman.jadonspies.init;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.trigger.HoneyCureTrigger;
import io.github.jadonlotsman.jadonspies.trigger.PiesPerDayTrigger;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTriggers {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS =
            DeferredRegister.create(Registries.TRIGGER_TYPE, JadonsPies.MODID);

    public static final DeferredHolder<CriterionTrigger<?>, PiesPerDayTrigger> PIES_PER_DAY_TRIGGER =
            TRIGGERS.register("bakers_dozen", PiesPerDayTrigger::new);

    public static final DeferredHolder<CriterionTrigger<?>, HoneyCureTrigger> HONEY_CURE =
            TRIGGERS.register("honey_cure", HoneyCureTrigger::new);
}