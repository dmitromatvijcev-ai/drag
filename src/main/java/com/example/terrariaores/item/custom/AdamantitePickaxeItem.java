package com.example.terrariaores.item.custom;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;

public class AdamantitePickaxeItem extends PickaxeItem {
    public AdamantitePickaxeItem(Tier tier, int attackDamage, float attackSpeed, Properties properties) {
        super(tier, attackDamage, attackSpeed, properties);
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.setSecondsOnFire(4);
        target.invulnerableTime = 0;
        target.hurt(attacker.level().damageSources().onFire(), 2.0F);
        return super.hurtEnemy(stack, target, attacker);
    }
}
