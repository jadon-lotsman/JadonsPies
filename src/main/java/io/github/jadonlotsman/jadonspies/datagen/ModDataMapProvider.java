package io.github.jadonlotsman.jadonspies.datagen;

import io.github.jadonlotsman.jadonspies.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class ModDataMapProvider extends DataMapProvider {

    public ModDataMapProvider(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        var compostables = this.builder(NeoForgeDataMaps.COMPOSTABLES);

        // Add baked apple compostable
        compostables.add(ModItems.BAKED_APPLE.getId(), new Compostable(0.85f), false);
        
        // Add pie compostables (other items)
        for (DeferredHolder<Item, ? extends Item> holder : ModItems.ITEMS.getEntries()) {
            if (holder.getId().equals(ModItems.BAKED_APPLE.getId())) continue;

            compostables.add(holder.getId(), new Compostable(1.0f), false);
        }
    }
}
