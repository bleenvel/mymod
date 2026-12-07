package com.example.mymod.client;

import com.example.mymod.MymodMod;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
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

        // 1. Обработка нажатия клавиши R (Вкл/Выкл)
        while (KeyBindings.TIME_STOP_KEY.consumeClick()) {
            if (mc.getSingleplayerServer() != null) {
                // Выполняем команду в потоке сервера от имени сервера, чтобы не было краша
                mc.getSingleplayerServer().execute(() -> {
                    boolean isFrozen = mc.getSingleplayerServer().tickRateManager().isFrozen();
                    String cmd = isFrozen ? "tick unfreeze" : "tick freeze";
                    
                    mc.getSingleplayerServer().getCommands().performPrefixedCommand(
                            mc.getSingleplayerServer().createCommandSourceStack().withSuppressedOutput(), cmd
                    );
                });
            }
        }

        // 2. Проверка на заморозку и черно-белый шейдер (это остается на клиенте)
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
}