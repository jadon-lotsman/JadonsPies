package io.github.jadonlotsman.jadonspies.trigger;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class PieChainDurationTrigger extends SimpleCriterionTrigger<PieChainDurationTrigger.TriggerInstance> {
    @Override
    public Codec<PieChainDurationTrigger.TriggerInstance> codec() {
        return PieChainDurationTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, long chainDuration) {
        this.trigger(player, instance -> instance.matches(chainDuration));
    }

    public static record TriggerInstance(Optional<ContextAwarePredicate> player, int duration)
            implements SimpleCriterionTrigger.SimpleInstance {

        public static final Codec<TriggerInstance> CODEC = RecordCodecBuilder.create(inst -> inst.group(
                EntityPredicate.ADVANCEMENT_CODEC.optionalFieldOf("player")
                        .forGetter(TriggerInstance::player),
                Codec.INT.fieldOf("duration")
                        .forGetter(TriggerInstance::duration)
        ).apply(inst, TriggerInstance::new));

        public boolean matches(long actual) {
            System.out.println(actual + " <? " + duration);
            return actual >= duration;
        }
    }
}