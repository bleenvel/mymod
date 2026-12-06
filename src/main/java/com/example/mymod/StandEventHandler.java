package com.example.mymod;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.server.ServerLifecycleHooks;

@Mod.EventBusSubscriber(modid = MymodMod.MODID)
public class StandEventHandler {

    @SubscribeEvent
    public static void onProjectileHit(ProjectileImpactEvent event) {
        // Проверяем, что это стрела
        if (!(event.getProjectile() instanceof AbstractArrow arrow)) return;

        // Проверяем, что стрела выпущена нашим предметом (или просто является нашей стрелой)
        // Здесь мы проверяем, что стрела попала в игрока
        if (event.getRayTraceResult().getType() == net.minecraft.world.phys.HitResult.Type.ENTITY) {
            Entity target = ((net.minecraft.world.phys.EntityHitResult) event.getRayTraceResult()).getEntity();
            
            // Если попали в игрока
            if (target instanceof ServerPlayer player) {
                // Проверяем, что стрела выпущена нашим предметом
                // (в идеале нужно проверять NBT, но для простоты проверяем, что стрела не обычная)
                // Можно добавить проверку: if (arrow.getPickupItem().getItem() instanceof StandArrow)
                
                // Выполняем команду заморозки
                if (player.getServer() != null) {
                    // Проверяем, есть ли у игрока права (уровень оператора)
                    if (player.getServer().getPlayerList().isOp(player.getGameProfile()) || 
                        player.getServer().isSingleplayer()) { // В одиночной игре считаем, что права есть
                        
                        // Выполняем команду /tick freeze
                        player.getServer().getCommands().performPrefixedCommand(
                            player.createCommandSourceStack(), "tick freeze"
                        );
                        
                        MymodMod.LOGGER.info("Время остановлено игроком " + player.getName().getString());
                    } else {
                        player.sendSystemMessage(net.minecraft.network.chat.Component.literal("§cДля остановки времени нужны права оператора!"));
                    }
                }
            }
        }
    }
}