package com.example.mymod;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MymodMod.MODID)
public class StandEventHandler {

    @SubscribeEvent
    public static void onProjectileHit(ProjectileImpactEvent event) {
        if (!(event.getProjectile() instanceof AbstractArrow)) return;

        if (event.getRayTraceResult() instanceof EntityHitResult hitResult) {
            Entity target = hitResult.getEntity();
            
            if (target instanceof ServerPlayer player) {
                if (player.getServer() != null) {
                    // Проверка на опку или одиночную игру
                    if (player.getServer().getPlayerList().isOp(player.getGameProfile()) || player.getServer().isSingleplayer()) {
                        player.getServer().getCommands().performPrefixedCommand(
                            player.createCommandSourceStack().withSuppressedOutput(), "tick freeze"
                        );
                        MymodMod.LOGGER.info("Время остановлено стрелой!");
                    }
                }
            }
        }
    }
}