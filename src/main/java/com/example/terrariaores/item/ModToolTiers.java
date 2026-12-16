package com.example.terrariaores.item;

import com.example.terrariaores.TerrariaOresMod;
import com.example.terrariaores.util.ModTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

public class ModToolTiers {
    // Mythril: Diamond stats + 3% durability (1561 * 1.03 = 1608), level 4 to mine Adamantite
    public static final Tier MYTHRIL = TierSortingRegistry.registerTier(
            new ForgeTier(4, 1608, 8.0F, 3.0F, 10,
                    ModTags.Blocks.NEEDS_MYTHRIL_TOOL, () -> Ingredient.of(ModItems.MYTHRIL_INGOT.get())),
            new ResourceLocation(TerrariaOresMod.MOD_ID, "mythril"),
            List.of(Tiers.DIAMOND), List.of(Tiers.NETHERITE)
    );

    // Adamantite: Netherite + 3% durability (2031 * 1.03 = 2092), faster than diamond (9.5F), +3 damage over Netherite (4.0F + 3.0F = 7.0F)
    public static final Tier ADAMANTITE = TierSortingRegistry.registerTier(
            new ForgeTier(5, 2092, 9.5F, 7.0F, 15,
                    ModTags.Blocks.NEEDS_ADAMANTITE_TOOL, () -> Ingredient.of(ModItems.ADAMANTITE_INGOT.get())),
            new ResourceLocation(TerrariaOresMod.MOD_ID, "adamantite"),
            List.of(Tiers.NETHERITE), List.of()
    );

    // Titanium: Adamantite durability (2092), faster than Adamantite (12.0F), +4 damage over Adamantite (7.0F + 4.0F = 11.0F)
    public static final Tier TITANIUM = TierSortingRegistry.registerTier(
            new ForgeTier(6, 2092, 12.0F, 11.0F, 18,
                    ModTags.Blocks.NEEDS_TITANIUM_TOOL, () -> Ingredient.of(ModItems.TITANIUM_INGOT.get())),
            new ResourceLocation(TerrariaOresMod.MOD_ID, "titanium"),
            List.of(ADAMANTITE), List.of()
    );
}
