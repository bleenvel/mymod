package com.example.mymod;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = MymodMod.MODID, value = Dist.CLIENT)
public class DoubleJumpHandler {

    private static boolean wasOnGround = false;
    private static boolean canDoubleJump = false;
    private static boolean releasedJump = false;
    private static final double JUMP_POWER = 0.5; // Сила второго прыжка

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (!(event.player instanceof LocalPlayer player)) return;

        boolean isOnGround = player.onGround();
        boolean isJumping = player.input.jumping;

        if (isOnGround) {
            canDoubleJump = false;
            releasedJump = false;
        } else {
            // Если мы в воздухе и отпустили кнопку — можем прыгать
            if (!isJumping) {
                releasedJump = true;
            }

            // Только что оторвались от земли
            if (wasOnGround && !isOnGround) {
                canDoubleJump = true;
            }

            // В воздухе, нажимаем прыжок, до этого его отпустили, и нам разрешен двойной прыжок
            if (isJumping && releasedJump && canDoubleJump) {
                Vec3 motion = player.getDeltaMovement();
                player.setDeltaMovement(motion.x, JUMP_POWER, motion.z);
                canDoubleJump = false;
                releasedJump = false;
            }
        }
        wasOnGround = isOnGround;
    }
}