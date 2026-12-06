package com.example.mymod.item;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ArrowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public class StandArrow extends ArrowItem {

    public StandArrow(Properties properties) {
        super(properties);
    }

    // Вот здесь мы добавили 4-й параметр (weapon) для версии 1.21.1
    @Override
    public AbstractArrow createArrow(Level level, ItemStack ammo, LivingEntity shooter, @Nullable ItemStack weapon) {
        return super.createArrow(level, ammo, shooter, weapon);
    }
}