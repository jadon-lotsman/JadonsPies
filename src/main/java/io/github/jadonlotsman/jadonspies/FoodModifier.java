package io.github.jadonlotsman.jadonspies;

import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.CustomModelData;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class FoodModifier {
    @SubscribeEvent
    public static void onModifyComponents(ModifyDefaultComponentsEvent event) {
        event.modify(Items.PUMPKIN_PIE, builder -> {
            FoodProperties newFood = new FoodProperties.Builder()
                    .nutrition(8)
                    .saturationModifier(0.7F)
                    .build();

            builder.set(DataComponents.FOOD, newFood);
        });
    }
}
