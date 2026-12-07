package com.example.mymod;

import com.example.mymod.item.ModItems;
import com.example.mymod.sound.ModSounds;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import com.mojang.logging.LogUtils;

@Mod(MymodMod.MODID)
public class MymodMod {
    public static final String MODID = "mymod";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MymodMod(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        
        // Регистрация предметов
        ModItems.ITEMS.register(modEventBus);
        
        // Регистрация звуков
        ModSounds.SOUND_EVENTS.register(modEventBus);
    }
}