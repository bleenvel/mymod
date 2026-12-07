package com.example.mymod.sound;

import com.example.mymod.MymodMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = 
            DeferredRegister.create(Registries.SOUND_EVENT, MymodMod.MODID);

    public static final RegistryObject<SoundEvent> ZA_WARUDO = registerSound("za_warudo");
    public static final RegistryObject<SoundEvent> CLOCK_TICK = registerSound("clock_tick");

    private static RegistryObject<SoundEvent> registerSound(String name) {
        return SOUND_EVENTS.register(name, () -> SoundEvent.createVariableRangeEvent(
                ResourceLocation.fromNamespaceAndPath(MymodMod.MODID, name)
        ));
    }
}