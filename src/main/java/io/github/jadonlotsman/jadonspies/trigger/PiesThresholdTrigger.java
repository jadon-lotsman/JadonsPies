package io.github.jadonlotsman.jadonspies.trigger;

import com.mojang.serialization.Codec;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class PiesThresholdTrigger extends SimpleCriterionTrigger<PiesThresholdTrigger.TriggerInstance> {
    @Override
    public Codec<PiesThresholdTrigger.TriggerInstance> codec() {
        return PiesThresholdTrigger.TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player) {
        this.trigger(player, instance -> true);
    }

    public record TriggerInstance() implements SimpleInstance {
        public static final Codec<PiesThresholdTrigger.TriggerInstance> CODEC = Codec.unit(new PiesThresholdTrigger.TriggerInstance());

        @Override
        public Optional<ContextAwarePredicate> player() {
            return Optional.empty();
        }
    }
}