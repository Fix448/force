package io.github.fix448.force.item;

import io.github.fix448.force.Main;
import io.github.fix448.force.item.forces.ForceOfWaterItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.function.Function;

public class ItemManager {

    public static final Item FORCE_OF_WATER_ITEM = registerItem("force_of_water", ForceOfWaterItem::new, new Item.Properties());

    public static Item registerItem(String name, Function<Item.Properties, Item> function, Item.Properties properties) {
        ResourceKey<Item> resourceKey = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Main.MOD_ID, name));
        return Items.registerItem(resourceKey, function, properties);
    }

    @SuppressWarnings("unused")
    public static void initialise(){}
}
