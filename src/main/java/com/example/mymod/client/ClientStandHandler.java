package com.example.mymod.client;

import com.example.mymod.MymodMod;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MymodMod.MODID, value = Dist.CLIENT)
public class ClientStandHandler {

    private static boolean wasFrozen = false;
    private static int freezeTicksRemaining = 0; // Сколько тиков осталось до конца стопа
    private static int cooldownTicks = 0;        // Кулдаун способности
    private static int tickSoundTimer = 0;       // Таймер для звука тиканья

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        // --- 1. Обработка кулдауна ---
        if (cooldownTicks > 0) {
            cooldownTicks--;
        }

        // --- 2. Обработка нажатия клавиши R ---
        while (KeyBindings.TIME_STOP_KEY.consumeClick()) {
            if (cooldownTicks > 0) {
                // Если кулдаун еще идет, просто сообщаем об этом
                mc.player.displayClientMessage(Component.literal("§cСпособность перезаряжается! (" + (cooldownTicks / 20) + " сек)"), true);
                continue;
            }

            if (mc.getSingleplayerServer() != null && freezeTicksRemaining == 0) {
                // Активация способности
                activateTimeStop(mc);
            }
        }

        // --- 3. Логика во время остановки времени ---
        if (freezeTicksRemaining > 0) {
            freezeTicksRemaining--;

            // Воспроизводим звук тиканья каждые 20 тиков (1 секунда)
            if (tickSoundTimer <= 0) {
                // Используем звук хэта из нотного блока, он похож на тиканье
                mc.player.playSound(SoundEvents.NOTE_BLOCK_HAT.value(), 1.0F, 1.0F);
                tickSoundTimer = 20;
            } else {
                tickSoundTimer--;
            }

            // Если время вышло — размораживаем
            if (freezeTicksRemaining == 0) {
                deactivateTimeStop(mc);
            }
        }

        // --- 4. Управление черно-белым шейдером ---
        boolean isFrozen = mc.level.tickRateManager().isFrozen();

        if (isFrozen && !wasFrozen) {
            try {
                mc.gameRenderer.loadEffect(ResourceLocation.fromNamespaceAndPath("minecraft", "shaders/post/desaturate.json"));
            } catch (Exception e) {
                MymodMod.LOGGER.error("Shader error: " + e.getMessage());
            }
            wasFrozen = true;
        } else if (!isFrozen && wasFrozen) {
            mc.gameRenderer.loadEffect(null);
            wasFrozen = false;
        }
    }

    private static void activateTimeStop(Minecraft mc) {
        // 1. Сообщение в чат
        mc.player.displayClientMessage(Component.literal("§eZA WARDOO!"), false);

        // 2. Звук крика (используем рев равейджера для мощи)
        mc.player.playSound(SoundEvents.RAVAGER_ROAR, 1.0F, 1.0F);

        // 3. Выполняем команду заморозки на сервере
        mc.getSingleplayerServer().execute(() -> {
            mc.getSingleplayerServer().getCommands().performPrefixedCommand(
                    mc.getSingleplayerServer().createCommandSourceStack().withSuppressedOutput(), "tick freeze"
            );
        });

        // 4. Устанавливаем таймеры
        freezeTicksRemaining = 180; // 9 секунд * 20 тиков
        cooldownTicks = 300;        // 15 секунд * 20 тиков
        tickSoundTimer = 0;         // Сбрасываем таймер звука, чтобы первый тик прошел сразу
    }

    private static void deactivateTimeStop(Minecraft mc) {
        // Размораживаем время
        mc.getSingleplayerServer().execute(() -> {
            mc.getSingleplayerServer().getCommands().performPrefixedCommand(
                    mc.getSingleplayerServer().createCommandSourceStack().withSuppressedOutput(), "tick unfreeze"
            );
        });
        
        // Небольшое сообщение об окончании
        mc.player.displayClientMessage(Component.literal("§7Время снова пошло..."), true);
    }
}