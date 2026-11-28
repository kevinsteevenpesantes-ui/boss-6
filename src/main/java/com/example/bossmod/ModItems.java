package com.example.bossmod;

import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final RegistryKey<Item> CONSUMED_SKELETON_SPAWN_EGG_KEY = RegistryKey.of(
            RegistryKeys.ITEM,
            Identifier.of(BossMod.MOD_ID, "consumed_skeleton_spawn_egg")
    );

    public static final RegistryKey<Item> DARK_SKELETON_SPAWN_EGG_KEY = RegistryKey.of(
            RegistryKeys.ITEM,
            Identifier.of(BossMod.MOD_ID, "dark_skeleton_spawn_egg")
    );

    // No se añaden a otras pestañas creativas para mantenerlos separados en SPAWN_EGGS_GROUP
    public static final Item CONSUMED_SKELETON_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            CONSUMED_SKELETON_SPAWN_EGG_KEY,
            new SpawnEggItem(
                    ModEntities.CONSUMED_SKELETON,
                    0x2D3A2E,
                    0x7BA05B,
                    new Item.Settings().registryKey(CONSUMED_SKELETON_SPAWN_EGG_KEY)
            )
    );

    public static final Item DARK_SKELETON_SPAWN_EGG = Registry.register(
            Registries.ITEM,
            DARK_SKELETON_SPAWN_EGG_KEY,
            new SpawnEggItem(
                    ModEntities.DARK_SKELETON,
                    0x1A1824,
                    0x6E3B9E,
                    new Item.Settings().registryKey(DARK_SKELETON_SPAWN_EGG_KEY)
            )
    );

    private ModItems() {
    }

    public static void initialize() {
        // Carga estática para registrar los ítems durante onInitialize()
    }
}
