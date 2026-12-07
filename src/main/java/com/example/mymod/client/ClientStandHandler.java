package com.example.mymod.client;

import com.example.mymod.MymodMod;
import com.example.mymod.network.TimeStopPacket;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.network.PacketDistributor; // Если нужно, заменим на ваш канал

@Mod.EventBusSubscriber(modid = MymodMod.MODID, value = Dist.CLIENT)
public class ClientStandHandler {

    private static boolean wasFrozen = false;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        // 1. Обработка нажатия клавиши R
        while (KeyBindings.TIME_STOP_KEY.consumeClick()) {
            // Отправляем пакет на сервер
            // (Для простоты используем прямой вызов, если это одиночная игра)
            if (mc.getSingleplayerServer() != null) {
                mc.getSingleplayerServer().getCommands().performPrefixedCommand(
                        mc.player.createCommandSourceStack().withSuppressedOutput(), 
                        "tick freeze"
                );
            }
            // Примечание: Для мультиплеера здесь нужен код отправки пакета.
            // Мы добавим его чуть позже, если будете играть на сервере.
        }

        // 2. Проверка на заморозку и шейдер
        boolean isFrozen = mc.level.tickRateManager().isFrozen();

        if (isFrozen && !wasFrozen) {
            // Включаем черно-белый шейдер
            try {
                mc.gameRenderer.loadEffect(ResourceLocation.parse("minecraft:shaders/post/desaturate.json"));
            } catch (Exception e) {
                MymodMod.LOGGER.error("Ошибка шейдера: " + e.getMessage());
            }
            wasFrozen = true;
        } else if (!isFrozen && wasFrozen) {
            mc.gameRenderer.loadEffect(null);
            wasFrozen = false;
        }
    }
}