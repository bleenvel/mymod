package com.example.mymod.item;

import com.example.mymod.MymodMod;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraftforge.event.ForgeEventFactory;

public class StandArrow extends ArrowItem {

    public StandArrow(Properties properties) {
        super(properties);
    }

    // Создаем кастомную стрелу, которая будет лететь
    @Override
    public AbstractArrow createArrow(Level level, ItemStack stack, LivingEntity shooter) {
        // Мы будем использовать обычную стрелу, но с нашей логикой позже
        // Пока просто возвращаем стандартную, чтобы не усложнять
        return super.createArrow(level, stack, shooter);
    }
}