package io.github.jadonlotsman.jadonspies.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class PieChainState {
    public static final Codec<PieChainState> CODEC =
            RecordCodecBuilder.create(inst -> inst.group(
                    Codec.LONG.fieldOf("chain_start").forGetter(c -> c.chainStart),
                    Codec.LONG.fieldOf("last_pie_time").forGetter(c -> c.lastPieTime)
            ).apply(inst, PieChainState::new));

    public long chainStart = -1;
    public long lastPieTime = -1;

    public PieChainState() {
    }

    public PieChainState(long chainStart, long lastPieTime) {
        this.chainStart = chainStart;
        this.lastPieTime = lastPieTime;
    }

    public boolean hasChain() {
        return chainStart != 0L;
    }
}