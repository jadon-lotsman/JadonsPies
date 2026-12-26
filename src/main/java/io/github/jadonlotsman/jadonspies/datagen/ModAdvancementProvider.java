package io.github.jadonlotsman.jadonspies.datagen;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.datagen.lang.ModTranslationKeys;
import io.github.jadonlotsman.jadonspies.events.PiesThresholdEvents;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import io.github.jadonlotsman.jadonspies.init.ModTriggers;
import io.github.jadonlotsman.jadonspies.trigger.HoneyCureTrigger;
import io.github.jadonlotsman.jadonspies.trigger.PieChainDurationTrigger;
import io.github.jadonlotsman.jadonspies.trigger.PiesThresholdTrigger;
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

    public static final String PIE_BEGINNINGS = "pie_beginnings";
    public static final String BAKE_UNTIL_DONE = "bake_until_done";
    public static final String HONEY_CURE = "honey_cure";
    public static final String BAD_FOR_BEES = "bad_for_bees";
    public static final String ALL_PIES = "all_pies";

    private static final class ModAdvancements implements AdvancementGenerator {
        @Override
        public void generate(HolderLookup.Provider registries, Consumer<AdvancementHolder> saver, ExistingFileHelper existingFileHelper) {
            List<Item> allPies = new ArrayList<>();
            ModItems.PIES.forEach(pie -> allPies.add(pie.get()));
            allPies.add(Items.PUMPKIN_PIE);

            // Pie Beginnings
            Advancement.Builder breakingBreadBuilder = Advancement.Builder.advancement()
                    .display(
                            ModItems.SWEET_BERRY_PIE.get(),
                            title(PIE_BEGINNINGS),
                            description(PIE_BEGINNINGS),
                            ResourceLocation.withDefaultNamespace("textures/gui/advancements/backgrounds/husbandry.png"),
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.OR);

            for (Item pie : allPies) {
                String pieName = BuiltInRegistries.ITEM.getKey(pie).getPath();
                breakingBreadBuilder.addCriterion(
                        "has_" + pieName,
                        InventoryChangeTrigger.TriggerInstance.hasItems(pie)
                );
            }

            AdvancementHolder root = breakingBreadBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, PIE_BEGINNINGS),
                    existingFileHelper
            );


            // Bake Until Done
            Advancement.Builder bakeUntilDoneBuilder = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            ModItems.BEETROOT_PIE.get(),
                            title(BAKE_UNTIL_DONE),
                            description(BAKE_UNTIL_DONE),
                            null,
                            AdvancementType.CHALLENGE,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .addCriterion(
                            "baked_pies_continuously",
                            ModTriggers.PIE_CHAIN_DURATION.get().createCriterion(
                                    new PieChainDurationTrigger.TriggerInstance(Optional.empty(), 12000)
                            )
                    );

            bakeUntilDoneBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, BAKE_UNTIL_DONE),
                    existingFileHelper
            );


            // Honey Cure
            Advancement.Builder honeyCureBuilder = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            Items.HONEY_BOTTLE,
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


            // Bad for bees
            Advancement.Builder honeyBakingBuilder = Advancement.Builder.advancement()
                    .parent(root)
                    .display(
                            ModItems.HONEY_PIE.get(),
                            title(BAD_FOR_BEES),
                            description(BAD_FOR_BEES, PiesThresholdEvents.HONEY_PIE_THRESHOLD),
                            null,
                            AdvancementType.TASK,
                            true,
                            true,
                            false
                    )
                    .requirements(AdvancementRequirements.Strategy.AND)
                    .addCriterion(
                            "baked_honey_pie_threshold",
                            ModTriggers.HONEY_PIES_THRESHOLD_BAKED.get().createCriterion(
                                    new PiesThresholdTrigger.TriggerInstance())
                    );

            honeyBakingBuilder.save(
                    saver,
                    ResourceLocation.fromNamespaceAndPath(JadonsPies.MODID, BAD_FOR_BEES),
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

            for (Item pie : allPies) {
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

    private static Component title(String key) {
        return Component.translatable(ModTranslationKeys.advancement(key, "title"));
    }

    private static Component description(String key) {
        return Component.translatable(ModTranslationKeys.advancement(key, "description"));
    }

    private static Component description(String key, int threshold) {
        return Component.translatable(ModTranslationKeys.advancement(key, "description"), threshold);
    }
}
