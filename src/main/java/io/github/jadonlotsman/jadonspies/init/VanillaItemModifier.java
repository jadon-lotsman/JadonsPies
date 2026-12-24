package io.github.jadonlotsman.jadonspies.init;

import io.github.jadonlotsman.jadonspies.JadonsPies;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

@EventBusSubscriber(modid = JadonsPies.MODID)
public class VanillaItemModifier {
    @SubscribeEvent
    public static void onModifyComponents(ModifyDefaultComponentsEvent event) {
        event.modify(Items.PUMPKIN_PIE, builder -> {
            FoodProperties newFood = new FoodProperties.Builder()
                    .nutrition(8)
                    .saturationModifier(0.55F)
                    .build();

            builder.set(DataComponents.FOOD, newFood);
        });
    }
}
