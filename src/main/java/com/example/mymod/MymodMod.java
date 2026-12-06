package com.example.mymod;

import com.example.mymod.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;

@Mod(MymodMod.MODID)
public class MymodMod {
    public static final String MODID = "mymod";

    public MymodMod(IEventBus modEventBus) {
        ModItems.ITEMS.register(modEventBus);
    }
}
