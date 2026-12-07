package com.example.mymod.client;

import com.example.mymod.MymodMod;
import com.example.mymod.sound.ModSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MymodMod.MODID, value = Dist.CLIENT)
public class ClientStandHandler {

    private static boolean wasFrozen = false;
    private static int freezeTicksRemaining = 0;
    private static int cooldownTicks = 0;
    private static int tickSoundTimer = 0;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        if (cooldownTicks > 0) {
            cooldownTicks--;
        }

        while (KeyBindings.TIME_STOP_KEY.consumeClick()) {
            if (cooldownTicks > 0) {
                mc.player.displayClientMessage(Component.literal("§cСпособность перезаряжается! (" + (cooldownTicks / 20) + " сек)"), true);
                continue;
            }

            // Если время уже остановлено, не даем активировать снова
            if (freezeTicksRemaining == 0) {
                activateTimeStop(mc);
            }
        }

        if (freezeTicksRemaining > 0) {
            freezeTicksRemaining--;

            if (tickSoundTimer <= 0) {
                mc.player.playSound(ModSounds.CLOCK_TICK.get(), 1.0F, 1.0F);
                tickSoundTimer = 20;
            } else {
                tickSoundTimer--;
            }

            if (freezeTicksRemaining == 0) {
                deactivateTimeStop(mc);
            }
        }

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
        mc.player.displayClientMessage(Component.literal("§eZA WARDOO!"), false);
        mc.player.playSound(ModSounds.ZA_WARUDO.get(), 1.0F, 1.0F);

        // Отправляем команду через сетевой пакет игрока (безопасно для 1.21.1)
        if (mc.player.connection != null) {
            mc.player.connection.sendUnsignedCommand("tick freeze");
        }

        freezeTicksRemaining = 180; // 9 секунд
        cooldownTicks = 300;        // 15 секунд
        tickSoundTimer = 0;
    }

    private static void deactivateTimeStop(Minecraft mc) {
        if (mc.player.connection != null) {
            mc.player.connection.sendUnsignedCommand("tick unfreeze");
        }
        
        mc.player.displayClientMessage(Component.literal("§7Время снова пошло..."), true);
    }
}