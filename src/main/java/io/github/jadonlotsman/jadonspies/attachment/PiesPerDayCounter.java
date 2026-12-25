package io.github.jadonlotsman.jadonspies.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class PiesPerDayCounter {
    public static final Codec<PiesPerDayCounter> CODEC =
            RecordCodecBuilder.create(inst -> inst.group(
                    Codec.INT.fieldOf("count").forGetter(c -> c.count),
                    Codec.LONG.fieldOf("day_number").forGetter(c -> c.dayNumber)
            ).apply(inst, PiesPerDayCounter::new));

    public int count = 0;
    public long dayNumber = -1;

    public PiesPerDayCounter() {
    }

    public PiesPerDayCounter(int count, long dayNumber) {
        this.count = count;
        this.dayNumber = dayNumber;
    }
}