package com.example.terrariaores.event;

import com.example.terrariaores.item.ModItems;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.UUID;

public class ModEvents {
    private static final UUID TITANIUM_HEALTH_UUID = UUID.fromString("b1a2c3d4-1111-4444-8888-000000000001");
    private static final UUID TITANIUM_KNOCKBACK_UUID = UUID.fromString("b1a2c3d4-2222-4444-8888-000000000002");

    private static final AttributeModifier TITANIUM_HEALTH_MODIFIER = new AttributeModifier(
            TITANIUM_HEALTH_UUID, "Titanium full set extra hearts", 20.0D, AttributeModifier.Operation.ADDITION);
    private static final AttributeModifier TITANIUM_KNOCKBACK_MODIFIER = new AttributeModifier(
            TITANIUM_KNOCKBACK_UUID, "Titanium full set knockback immunity", 1.0D, AttributeModifier.Operation.ADDITION);

    @SubscribeEvent
    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (player.level().isClientSide()) return;
        if (event.getSlot().getType() != EquipmentSlot.Type.ARMOR) return;

        boolean hasFullSet = isWearingFullTitanium(player);

        AttributeInstance maxHealth = player.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            if (hasFullSet && maxHealth.getModifier(TITANIUM_HEALTH_UUID) == null) {
                maxHealth.addPermanentModifier(TITANIUM_HEALTH_MODIFIER);
            } else if (!hasFullSet && maxHealth.getModifier(TITANIUM_HEALTH_UUID) != null) {
                maxHealth.removeModifier(TITANIUM_HEALTH_UUID);
                if (player.getHealth() > player.getMaxHealth()) {
                    player.setHealth(player.getMaxHealth());
                }
            }
        }

        AttributeInstance knockbackRes = player.getAttribute(Attributes.KNOCKBACK_RESISTANCE);
        if (knockbackRes != null) {
            if (hasFullSet && knockbackRes.getModifier(TITANIUM_KNOCKBACK_UUID) == null) {
                knockbackRes.addPermanentModifier(TITANIUM_KNOCKBACK_MODIFIER);
            } else if (!hasFullSet && knockbackRes.getModifier(TITANIUM_KNOCKBACK_UUID) != null) {
                knockbackRes.removeModifier(TITANIUM_KNOCKBACK_UUID);
            }
        }
    }

    private static boolean isWearingFullTitanium(Player player) {
        return player.getItemBySlot(EquipmentSlot.HEAD).is(ModItems.TITANIUM_HELMET.get())
                && player.getItemBySlot(EquipmentSlot.CHEST).is(ModItems.TITANIUM_CHESTPLATE.get())
                && player.getItemBySlot(EquipmentSlot.LEGS).is(ModItems.TITANIUM_LEGGINGS.get())
                && player.getItemBySlot(EquipmentSlot.FEET).is(ModItems.TITANIUM_BOOTS.get());
    }
}
