package com.example.terrariaores.item;

import com.example.terrariaores.TerrariaOresMod;
import com.example.terrariaores.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TerrariaOresMod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> TERRARIA_ORES_TAB = CREATIVE_MODE_TABS.register("terraria_ores_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(ModItems.TITANIUM_INGOT.get()))
                    .title(Component.translatable("creativetab.terrariaores.main"))
                    .displayItems((params, output) -> {
                        output.accept(ModBlocks.MYTHRIL_ORE.get());
                        output.accept(ModBlocks.DEEPSLATE_MYTHRIL_ORE.get());
                        output.accept(ModBlocks.ADAMANTITE_ORE.get());

                        output.accept(ModItems.RAW_MYTHRIL.get());
                        output.accept(ModItems.MYTHRIL_INGOT.get());
                        output.accept(ModItems.RAW_ADAMANTITE.get());
                        output.accept(ModItems.ADAMANTITE_INGOT.get());
                        output.accept(ModItems.TITANIUM_INGOT.get());

                        output.accept(ModItems.MYTHRIL_SWORD.get());
                        output.accept(ModItems.MYTHRIL_PICKAXE.get());
                        output.accept(ModItems.MYTHRIL_AXE.get());
                        output.accept(ModItems.MYTHRIL_SHOVEL.get());
                        output.accept(ModItems.MYTHRIL_HOE.get());
                        output.accept(ModItems.MYTHRIL_HELMET.get());
                        output.accept(ModItems.MYTHRIL_CHESTPLATE.get());
                        output.accept(ModItems.MYTHRIL_LEGGINGS.get());
                        output.accept(ModItems.MYTHRIL_BOOTS.get());

                        output.accept(ModItems.ADAMANTITE_SWORD.get());
                        output.accept(ModItems.ADAMANTITE_PICKAXE.get());
                        output.accept(ModItems.ADAMANTITE_AXE.get());
                        output.accept(ModItems.ADAMANTITE_SHOVEL.get());
                        output.accept(ModItems.ADAMANTITE_HOE.get());
                        output.accept(ModItems.ADAMANTITE_BOW.get());
                        output.accept(ModItems.ADAMANTITE_HELMET.get());
                        output.accept(ModItems.ADAMANTITE_CHESTPLATE.get());
                        output.accept(ModItems.ADAMANTITE_LEGGINGS.get());
                        output.accept(ModItems.ADAMANTITE_BOOTS.get());

                        output.accept(ModItems.TITANIUM_SWORD.get());
                        output.accept(ModItems.TITANIUM_PICKAXE.get());
                        output.accept(ModItems.TITANIUM_AXE.get());
                        output.accept(ModItems.TITANIUM_SHOVEL.get());
                        output.accept(ModItems.TITANIUM_HOE.get());
                        output.accept(ModItems.TITANIUM_HELMET.get());
                        output.accept(ModItems.TITANIUM_CHESTPLATE.get());
                        output.accept(ModItems.TITANIUM_LEGGINGS.get());
                        output.accept(ModItems.TITANIUM_BOOTS.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
