package io.github.jadonlotsman.jadonspies.datagen;

import io.github.jadonlotsman.jadonspies.JadonsPies;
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
        if (locale.equals("en_us")) {
            addItem(ModItems.APPLE_PIE, "Apple Pie");
            addItem(ModItems.BAKED_APPLE, "Baked Apple");
            addItem(ModItems.BEETROOT_PIE, "Beetroot Pie");
            addItem(ModItems.CARROT_PIE, "Carrot Pie");
            addItem(ModItems.CHICKEN_PIE, "Chicken Pie");
            addItem(ModItems.COCOA_PIE, "Cocoa Pie");
            addItem(ModItems.HONEY_PIE, "Honey Pie");
            addItem(ModItems.MUSHROOM_PIE, "Mushroom Pie");
            addItem(ModItems.POTATO_PIE, "Potato Pie");
            addItem(ModItems.SWEET_BERRY_PIE, "Sweet Berry Pie");
            addAdvancement("first_pie", "Bakery", "Get your first pie!");
            addAdvancement("honey_cure", "A Spoonful of Honey", "Cure poison by eating a Honey Pie");
            addAdvancement("bakers_dozen", "Baker's Dozen", "Bake 13 pies in a single day");
            addAdvancement("all_pies", "That's the Way the Pie Crumbles", "Bake every type of pie, including the pumpkin one");
        } else if (locale.equals("ru_ru")) {
            addItem(ModItems.APPLE_PIE, "Шарлотка");
            addItem(ModItems.BAKED_APPLE, "Печёное яблоко");
            addItem(ModItems.BEETROOT_PIE, "Свекольный пирог");
            addItem(ModItems.CARROT_PIE, "Морковный пирог");
            addItem(ModItems.CHICKEN_PIE, "Курник");
            addItem(ModItems.COCOA_PIE, "Брауни");
            addItem(ModItems.HONEY_PIE, "Медовик");
            addItem(ModItems.MUSHROOM_PIE, "Пирог с грибами");
            addItem(ModItems.POTATO_PIE, "Картофельный пирог");
            addItem(ModItems.SWEET_BERRY_PIE, "Пирог со сладкими ягодами");
            addAdvancement("first_pie", "Пекарное дело", "Получите свой первый пирог!");
            addAdvancement("honey_cure", "Ложка мёда", "Снимите отравление, скушав медовик");
            addAdvancement("bakers_dozen", "Чёртова дюжина", "Испеките 13 пирогов за один игровой день");
            addAdvancement("all_pies", "Вот такие пироги", "Испеките все пироги, включая тыквенный");
        }
    }

    private void addAdvancement(String key, String title, String description) {
        add(ModAdvancementProvider.advancementKey(key, "title"), title);
        add(ModAdvancementProvider.advancementKey(key, "description"), description);
    }
}
