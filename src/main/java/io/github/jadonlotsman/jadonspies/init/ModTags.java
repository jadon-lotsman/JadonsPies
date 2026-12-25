package io.github.jadonlotsman.jadonspies.init;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> PIES = TagKey.create(
                Registries.ITEM,
                ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, "pies")
        );
    }
}
