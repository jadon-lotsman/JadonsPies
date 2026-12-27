package io.github.jadonlotsman.jadonspies.init;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.EffectCures;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(JadonsPies.MODID);
    public static final List<DeferredItem<Item>> PIES = new ArrayList<>();

    public static final DeferredItem<Item> APPLE_PIE
            = registerPie("apple_pie", 10, 0.6F);

    public static final DeferredItem<Item> BAKED_APPLE
            = registerFood("baked_apple", 5, 0.35F, 16);

    public static final DeferredItem<Item> BEETROOT_PIE
            = registerPie("beetroot_pie", 6, 0.55F);

    public static final DeferredItem<Item> CARROT_PIE
            = registerPie("carrot_pie", 8, 0.48F);

    public static final DeferredItem<Item> CHICKEN_PIE
            = registerPie("chicken_pie", 10, 0.65F);

    public static final DeferredItem<Item> COCOA_PIE
            = registerPie("cocoa_pie", 8, 0.7F);

    public static final DeferredItem<Item> HONEY_PIE
            = registerPie("honey_pie", 7, 0.65F, true,
            livingEntity ->
            {
                boolean hadPoison = livingEntity.hasEffect(MobEffects.POISON);
                if (hadPoison && livingEntity instanceof ServerPlayer sp) ModTriggers.HONEY_CURE.get().trigger(sp);

                livingEntity.removeEffectsCuredBy(EffectCures.HONEY);
                livingEntity.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 100));
            });

    public static final DeferredItem<Item> MUSHROOM_PIE
            = registerPie("mushroom_pie", 6, 0.55F);

    public static final DeferredItem<Item> POPPY_PIE
            = registerPie("poppy_pie", 5, 0.55F);

    public static final DeferredItem<Item> POTATO_PIE
            = registerPie("potato_pie", 6, 0.6F);

    public static final DeferredItem<Item> SWEET_BERRY_PIE
            = registerPie("sweet_berry_pie", 6, 0.55F);


    private static DeferredItem<Item> registerPie(String name, int nutrition, float saturation) {
        DeferredItem<Item> item = registerFood(name, nutrition, saturation);
        PIES.add(item);
        return item;
    }

    private static DeferredItem<Item> registerPie(String name, int nutrition, float saturation, boolean alwaysEdible, @Nullable Consumer<LivingEntity> onEaten) {
        DeferredItem<Item> item = registerFood(name, nutrition, saturation, alwaysEdible, onEaten);
        PIES.add(item);
        return item;
    }


    private static DeferredItem<Item> registerFood(String name, int nutrition, float saturation) {
        return registerFood(name, nutrition, saturation, 64);
    }

    private static DeferredItem<Item> registerFood(String name, int nutrition, float saturation, int maxStackSize) {
        return registerFood(name, nutrition, saturation, maxStackSize, false, null);
    }

    private static DeferredItem<Item> registerFood(String name, int nutrition, float saturation, boolean alwaysEdible, @Nullable Consumer<LivingEntity> onEaten) {
        return registerFood(name, nutrition, saturation, 64, alwaysEdible, onEaten);
    }

    private static DeferredItem<Item> registerFood(String name, int nutrition, float saturation, int maxStackSize, boolean alwaysEdible, @Nullable Consumer<LivingEntity> onEaten) {
        var food = new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationModifier(saturation);

        if (alwaysEdible)
            food.alwaysEdible();

        FoodProperties foodProps = food.build();

        if (onEaten == null) {
            return ITEMS.registerSimpleItem(name, new Item.Properties().stacksTo(maxStackSize).food(foodProps));
        } else {
            return ITEMS.registerItem(name, properties -> new Item(properties) {
                @Override
                public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
                    ItemStack result = super.finishUsingItem(stack, level, entity);
                    if (!level.isClientSide) {
                        onEaten.accept(entity);
                    }
                    return result;
                }
            }, new Item.Properties().stacksTo(maxStackSize).food(foodProps));
        }
    }
}
