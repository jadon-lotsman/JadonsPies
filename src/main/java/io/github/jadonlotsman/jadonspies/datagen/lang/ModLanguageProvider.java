package io.github.jadonlotsman.jadonspies.datagen.lang;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import io.github.jadonlotsman.jadonspies.datagen.ModAdvancementProvider;
import io.github.jadonlotsman.jadonspies.init.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguageProvider extends LanguageProvider {
    private final String locale;

    public ModLanguageProvider(PackOutput output, String locale) {
        super(output, JadonsPies.MODID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        switch (locale) {
            case "en_us" -> addEnglish();
            case "ru_ru" -> addRussian();
        }
    }

    private void addEnglish() {
        addItem(ModItems.APPLE_PIE, "Apple Pie");
        addItem(ModItems.BAKED_APPLE, "Baked Apple");
        addItem(ModItems.BEETROOT_PIE, "Beetroot Pie");
        addItem(ModItems.CARROT_PIE, "Carrot Pie");
        addItem(ModItems.CHICKEN_PIE, "Chicken Pie");
        addItem(ModItems.COCOA_PIE, "Cocoa Pie");
        addItem(ModItems.HONEY_PIE, "Honey Pie");
        addItem(ModItems.MUSHROOM_PIE, "Mushroom Pie");
        addItem(ModItems.POPPY_PIE, "Poppy Pie");
        addItem(ModItems.POTATO_PIE, "Potato Pie");
        addItem(ModItems.SWEET_BERRY_PIE, "Sweet Berry Pie");

        addStat("pies_baked", "Pies Baked");
        addStat("pies_eaten", "Pies Eaten");

        addAdvancement(
                ModAdvancementProvider.PIE_BEGINNINGS,
                "Pie Beginnings",
                "Find or bake your first pie");
        addAdvancement(
                ModAdvancementProvider.HONEY_CURE,
                "A Spoonful of Honey",
                "Cure poison by eating a Honey Pie");
        addAdvancement(
                ModAdvancementProvider.BAKE_UNTIL_DONE,
                "Bake Until Done",
                "Bake pies without a break longer than 2 minutes until you earn the advancement");
        addAdvancement(
                ModAdvancementProvider.BAD_FOR_BEES,
                "Sweet for Me, Bad for Bees",
                "Bake %d Honey Pies. The bees are not amused");
        addAdvancement(
                ModAdvancementProvider.ALL_PIES,
                "Way the Pie Crumbles",
                "Bake every type of pie, including pumpkin pie");
    }

    private void addRussian() {
        addItem(ModItems.APPLE_PIE, "Шарлотка");
        addItem(ModItems.BAKED_APPLE, "Печёное яблоко");
        addItem(ModItems.BEETROOT_PIE, "Свекольный пирог");
        addItem(ModItems.CARROT_PIE, "Морковный пирог");
        addItem(ModItems.CHICKEN_PIE, "Курник");
        addItem(ModItems.COCOA_PIE, "Шоколадный пирог");
        addItem(ModItems.HONEY_PIE, "Медовик");
        addItem(ModItems.MUSHROOM_PIE, "Пирог с грибами");
        addItem(ModItems.POPPY_PIE, "Пирог с маком");
        addItem(ModItems.POTATO_PIE, "Картофельный пирог");
        addItem(ModItems.SWEET_BERRY_PIE, "Пирог со сладкими ягодами");

        addStat("pies_baked", "Пирогов испечено");
        addStat("pies_eaten", "Пирогов съедено");

        addAdvancement(
                ModAdvancementProvider.PIE_BEGINNINGS,
                "И появились пироги",
                "Найдите или испеките свой первый пирог");
        addAdvancement(
                ModAdvancementProvider.HONEY_CURE,
                "Ложка мёда лечит",
                "Снимите отравление, скушав медовик");
        addAdvancement(
                ModAdvancementProvider.BAKE_UNTIL_DONE,
                "Держать до готовности",
                "Пеките пироги, не прерываясь дольше чем на 2 минуты, пока не получите достижение");
        addAdvancement(
                ModAdvancementProvider.BAD_FOR_BEES,
                "Но мне же было вкусно...",
                "Испеките %d медовиков. Пчёлы не в восторге");
        addAdvancement(
                ModAdvancementProvider.ALL_PIES,
                "Вот такие пироги",
                "Испеките все виды пирогов, включая тыквенный");
    }

    private void addAdvancement(String key, String title, String description) {
        add(ModTranslationKeys.advancement(key, "title"), title);
        add(ModTranslationKeys.advancement(key, "description"), description);
    }

    private void addStat(String key, String title) {
        add(ModTranslationKeys.stat(key), title);
    }
}
