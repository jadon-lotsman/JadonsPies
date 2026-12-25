package io.github.jadonlotsman.jadonspies.datagen;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import io.github.jadonlotsman.jadonspies.init.ModTriggers;
import io.github.jadonlotsman.jadonspies.trigger.HoneyCureTrigger;
import io.github.jadonlotsman.jadonspies.trigger.PieChainDurationTrigger;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.RecipeCraftedTrigger;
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
import java.util.Optional;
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

    public static String FIRST_PIE = "first_pie";
    public static String PIE_PER_MINUTE = "pie_per_minute";
    public static String HONEY_CURE = "honey_cure";
    public static String ALL_PIES = "all_pies";

    private static final class ModAdvancements implements AdvancementGenerator {
        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, ExistingFileHelper existingFileHelper) {
            List<Item> reqPies = new ArrayList<>();
            reqPies.add(Items.PUMPKIN_PIE);

            ModItems.ITEMS.getEntries().stream()
                    .filter(holder -> !holder.getId().equals(ModItems.BAKED_APPLE.getId()))
                    .forEach(holder -> reqPies.add(holder.get()));

            // First Pie
            Advancement.Builder breakingBreadBuilder = Advancement.Builder.advancement()
                    .display(
                            ModItems.SWEET_BERRY_PIE.get(),
                            title(FIRST_PIE),
                            description(FIRST_PIE),
                            ResourceLocation.withDefaultNamespace("textures/gui/advancements/backgrounds/husbandry.png"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR);

            for (Item pie : reqPies) {
                String pieName = BuiltInRegistries.ITEM.getKey(pie).getPath();
                breakingBreadBuilder.addCriterion(
                        "has_" + pieName,
                        InventoryChangeTrigger.TriggerInstance.hasItems(pie)
                );
            }

            AdvancementHolder root = breakingBreadBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, FIRST_PIE),
                    existingFileHelper
            );


            // Pie per Minute
            Advancement.Builder bakersDozenBuilder = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            ModItems.BEETROOT_PIE.get(),
                            title(PIE_PER_MINUTE),
                            description(PIE_PER_MINUTE),
                            null,
                            AdvancementType.CHALLENGE,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .addCriterion(
                            "baked_continuously",
                            ModTriggers.PIE_CHAIN_DURATION.get().createCriterion(
                                    new PieChainDurationTrigger.TriggerInstance(Optional.empty(), 12000)
                            )
                    );

            bakersDozenBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, PIE_PER_MINUTE),
                    existingFileHelper
            );


            // Honey Cure
            Advancement.Builder honeyCureBuilder = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            ModItems.HONEY_PIE.get(),
                            title(HONEY_CURE),
                            description(HONEY_CURE),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .addCriterion(
                            "cured_poison",
                            ModTriggers.HONEY_CURE.get().createCriterion(
                                    new HoneyCureTrigger.TriggerInstance())
                    );

            honeyCureBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, HONEY_CURE),
                    existingFileHelper
            );


            // All Pies
            Advancement.Builder allPiesBuilder = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            Items.WHEAT,
                            title(ALL_PIES),
                            description(ALL_PIES),
                            null,
                            AdvancementType.GOAL,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.AND);

            for (Item pie : reqPies) {
                String pieName = BuiltInRegistries.ITEM.getKey(pie).getPath();
                ResourceLocation recipeId = ResourceLocation.fromNamespaceAndPath(
                        BuiltInRegistries.ITEM.getKey(pie).getNamespace(),
                        pieName
                );
                allPiesBuilder.addCriterion(
                        "craft_" + pieName,
                        RecipeCraftedTrigger.TriggerInstance.craftedItem(recipeId)
                );
            }

            allPiesBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, ALL_PIES),
                    existingFileHelper
            );
        }
    }
}
