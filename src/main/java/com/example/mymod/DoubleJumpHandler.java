package com.example.mymod;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.util.ObfuscationReflectionHelper;

@Mod.EventBusSubscriber(modid = MymodMod.MODID)
public class DoubleJumpHandler {

    private static boolean wasOnGround = false;
    private static boolean canDoubleJump = false;
    private static final double JUMP_POWER = 0.5; // Сила второго прыжка, можно менять

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Player player = event.player;
        if (player == null) return;

        boolean isOnGround = player.onGround();
        boolean isJumping = getJumping(player);

        // Игрок только что оторвался от земли и зажимает прыжок — разрешаем двойной прыжок
        if (wasOnGround && !isOnGround && isJumping) {
            canDoubleJump = true;
        }

        // Игрок в воздухе, зажимает прыжок и ещё не использовал второй прыжок
        if (!isOnGround && isJumping && canDoubleJump) {
            Vec3 motion = player.getDeltaMovement();
            player.setDeltaMovement(motion.x, JUMP_POWER, motion.z);
            canDoubleJump = false; // Второй прыжок использован
        }

        // При приземлении сбрасываем возможность прыжка
        if (isOnGround) {
            canDoubleJump = false;
        }

        wasOnGround = isOnGround;
    }

    // Достаём приватное поле "jumping" из LivingEntity через рефлексию Forge
    private static boolean getJumping(LivingEntity entity) {
        try {
            return ObfuscationReflectionHelper.getPrivateValue(
                    LivingEntity.class, entity, "f_20899_"
            );
        } catch (Exception e) {
            return false;
        }
    }
}