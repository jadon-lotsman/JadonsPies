package io.github.jadonlotsman.jadonspies.attachment;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record PieChainState(long chainStart, long lastPieTime) {
    public static final PieChainState EMPTY = new PieChainState(-1L, -1L);

    public static final Codec<PieChainState> CODEC = RecordCodecBuilder.create(inst -> inst.group(
            Codec.LONG.fieldOf("chain_start").forGetter(PieChainState::chainStart),
            Codec.LONG.fieldOf("last_pie_time").forGetter(PieChainState::lastPieTime)
    ).apply(inst, PieChainState::new));

    public boolean hasChain() {
        return chainStart >= 0L;
    }
}