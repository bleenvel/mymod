package com.example.mymod.item;

import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, "mymod");

    public static final RegistryObject<Item> Ruby =
            ITEMS.register("ruby", () -> new Item(new Item.Properties()));

    // Добавляй сюда новые предметы по аналогии.
}
