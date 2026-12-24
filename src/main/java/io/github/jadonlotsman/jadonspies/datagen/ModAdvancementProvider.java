package io.github.jadonlotsman.jadonspies.datagen;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.data.AdvancementProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends AdvancementProvider {
    public ModAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries, ExistingFileHelper existingFileHelper) {
        super(output, registries, existingFileHelper, List.of(new ModAdvancements()));
    }

    public static String advancementKey(String key, String type) {
        return "advancements." + JadonsPies.MODID + "." + key + "." + type;
    }

    private static Component title(String key) {
        return Component.translatable(advancementKey(key, "title"));
    }

    private static Component description(String key) {
        return Component.translatable(advancementKey(key, "description"));
    }

    private static final class ModAdvancements implements AdvancementGenerator {
        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, ExistingFileHelper existingFileHelper) {
            List<Item> allPies = new ArrayList<>();
            allPies.add(Items.PUMPKIN_PIE);

            ModItems.ITEMS.getEntries().stream()
                    .filter(holder -> !holder.getId().equals(ModItems.BAKED_APPLE.getId()))
                    .forEach(holder -> allPies.add(holder.get()));

            // First Pie
            Advancement.Builder firstPieBuilder = Advancement.Builder.advancement()
                    .display(
                            ModItems.SWEET_BERRY_PIE.get(),
                            title("first_pie"),
                            description("first_pie"),
                            ResourceLocation.withDefaultNamespace("textures/gui/advancements/backgrounds/husbandry.png"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR);

            for (Item pie : allPies) {
                String pieName = BuiltInRegistries.ITEM.getKey(pie).getPath();
                firstPieBuilder.addCriterion(
                        "has_" + pieName,
                        InventoryChangeTrigger.TriggerInstance.hasItems(pie)
                );
            }

            AdvancementHolder firstPie = firstPieBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, "first_pie"),
                    existingFileHelper
            );

            // All Pies
            Advancement.Builder allPiesBuilder = Advancement.Builder.advancement()
                    .parent(firstPie)
                    .display(
                            Items.WHEAT,
                            title("all_pies"),
                            description("all_pies"),
                            null,
                            AdvancementType.GOAL,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.AND);

            for (Item pie : allPies) {
                String pieName = BuiltInRegistries.ITEM.getKey(pie).getPath();
                allPiesBuilder.addCriterion(
                        "has_" + pieName,
                        InventoryChangeTrigger.TriggerInstance.hasItems(pie)
                );
            }

            allPiesBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, "all_pies"),
                    existingFileHelper
            );
        }
    }
}
