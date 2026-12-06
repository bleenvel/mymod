package com.example.mymod.item;

import com.example.mymod.item.StandArrow; // <-- ВАЖНО: Импорт стрелы
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, "mymod");

    // Твой рубин
    public static final RegistryObject<Item> RUBY =
            ITEMS.register("ruby", () -> new Item(new Item.Properties()));

    // Твоя стрела Стенда (добавляется сюда)
    public static final RegistryObject<Item> STAND_ARROW = ITEMS.register("stand_arrow",
            () -> new StandArrow(new Item.Properties().stacksTo(1)));
}