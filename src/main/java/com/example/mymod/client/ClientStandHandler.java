package com.example.mymod.client;

import com.example.mymod.MymodMod;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MymodMod.MODID, value = Dist.CLIENT)
public class ClientStandHandler {

    private static boolean wasFrozen = false;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        // Проверяем, заморожен ли мир (по команде /tick freeze)
        boolean isFrozen = mc.level.tickRateManager().isFrozen();

        if (isFrozen && !wasFrozen) {
            // Включаем черно-белый шейдер
            mc.gameRenderer.loadEffect(net.minecraft.resources.ResourceLocation.parse("minecraft:shaders/post/desaturate.json"));
            wasFrozen = true;
            MymodMod.LOGGER.info("Включен черно-белый эффект");
        } else if (!isFrozen && wasFrozen) {
            // Выключаем шейдер (возвращаем обычный вид)
            mc.gameRenderer.loadEffect(null);
            wasFrozen = false;
            MymodMod.LOGGER.info("Черно-белый эффект выключен");
        }
    }
}