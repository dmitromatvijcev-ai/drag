package com.example.terrariaores.item.custom;

import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.BowItem;

public class AdamantiteBowItem extends BowItem {
    public AdamantiteBowItem(Properties properties) {
        super(properties);
    }

    @Override
    public AbstractArrow customArrow(AbstractArrow arrow) {
        arrow.setSecondsOnFire(100);
        return super.customArrow(arrow);
    }
}
