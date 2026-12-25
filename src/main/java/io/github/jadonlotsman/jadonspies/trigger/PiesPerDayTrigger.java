package io.github.jadonlotsman.jadonspies.trigger;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.server.level.ServerPlayer;

import java.util.Optional;

public class PiesPerDayTrigger extends SimpleCriterionTrigger<PiesPerDayTrigger.TriggerInstance> {
    @Override
    public Codec<TriggerInstance> codec() {
        return TriggerInstance.CODEC;
    }

    public void trigger(ServerPlayer player, int count) {
        this.trigger(player, instance -> instance.matches(count));
    }

    public record TriggerInstance(Optional<ContextAwarePredicate> player,
                                  int minCount) implements SimpleCriterionTrigger.SimpleInstance {

        public static final Codec<TriggerInstance> CODEC = RecordCodecBuilder
                .create(inst -> inst.group(
                                ContextAwarePredicate.CODEC.optionalFieldOf("player")
                                        .forGetter(TriggerInstance::player),
                                Codec.INT.optionalFieldOf("min_count", 13)
                                        .forGetter(TriggerInstance::minCount))
                        .apply(inst, TriggerInstance::new));

        public boolean matches(int count) {
            return count >= minCount;
        }
    }
}