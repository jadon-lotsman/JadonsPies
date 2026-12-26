package io.github.jadonlotsman.jadonspies.init;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.attachment.PieChainState;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENTS =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, JadonsPies.MODID);

    public static final Supplier<AttachmentType<PieChainState>> PIE_CHAIN =
            ATTACHMENTS.register("pie_chain", () ->
                    AttachmentType.builder(() -> PieChainState.EMPTY)
                            .serialize(PieChainState.CODEC)
                            .copyOnDeath()
                            .build()
            );
}