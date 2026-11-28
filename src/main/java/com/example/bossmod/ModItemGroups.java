package com.example.bossmod;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class ModItemGroups {
    public static final ItemGroup SPAWN_EGGS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(BossMod.MOD_ID, "spawn_eggs"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.CONSUMED_SKELETON_SPAWN_EGG))
                    .displayName(Text.translatable("itemGroup." + BossMod.MOD_ID + ".spawn_eggs"))
                    .entries((displayContext, entries) -> {
                        // Sección creativa dedicada exclusivamente a Spawn Eggs
                        entries.add(ModItems.CONSUMED_SKELETON_SPAWN_EGG);
                        entries.add(ModItems.DARK_SKELETON_SPAWN_EGG);
                    })
                    .build()
    );

    private ModItemGroups() {
    }

    public static void initialize() {
        // Carga estática para registrar la pestaña creativa durante onInitialize()
    }
}
