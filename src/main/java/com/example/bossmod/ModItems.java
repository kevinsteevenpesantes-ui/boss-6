package com.example.bossmod;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.item.Item;
import net.minecraft.item.SpawnEggItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item CONSUMED_SKELETON_SPAWN_EGG = registerSpawnEgg("consumed_skeleton_spawn_egg", ModEntities.CONSUMED_SKELETON, 0x2D3A2E, 0x7BA05B);
    public static final Item DARK_SKELETON_SPAWN_EGG = registerSpawnEgg("dark_skeleton_spawn_egg", ModEntities.DARK_SKELETON, 0x1A1824, 0x6E3B9E);
    public static final Item COBBLESTONE_SKELETON_SPAWN_EGG = registerSpawnEgg("cobblestone_skeleton_spawn_egg", ModEntities.COBBLESTONE_SKELETON, 0x6E6E6E, 0xB8B8B8);

    public static final Item COBBLESTONE_ZOMBIE_SPAWN_EGG = registerSpawnEgg("cobblestone_zombie_spawn_egg", ModEntities.COBBLESTONE_ZOMBIE, 0x5A5A5A, 0x4E7A45);
    public static final Item DARK_COBBLESTONE_ZOMBIE_SPAWN_EGG = registerSpawnEgg("dark_cobblestone_zombie_spawn_egg", ModEntities.DARK_COBBLESTONE_ZOMBIE, 0x24222E, 0x553C7B);
    public static final Item CONSUMED_ZOMBIE_SPAWN_EGG = registerSpawnEgg("consumed_zombie_spawn_egg", ModEntities.CONSUMED_ZOMBIE, 0x3B234A, 0xA855F7);

    public static final Item COBBLESTONE_SPIDER_SPAWN_EGG = registerSpawnEgg("cobblestone_spider_spawn_egg", ModEntities.COBBLESTONE_SPIDER, 0x4A4A4A, 0xC2410C);
    public static final Item MINI_BOSS_OSCURO_SPAWN_EGG = registerSpawnEgg("mini_boss_oscuro_spawn_egg", ModEntities.MINI_BOSS_OSCURO, 0x0F172A, 0x38BDF8);
    public static final Item SOMBRA_VORAZ_SPAWN_EGG = registerSpawnEgg("sombra_voraz_spawn_egg", ModEntities.SOMBRA_VORAZ, 0x11081F, 0xE11D48);

    private ModItems() {
    }

    private static Item registerSpawnEgg(String name, EntityType<? extends MobEntity> entityType, int primaryColor, int secondaryColor) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(BossMod.MOD_ID, name));
        // No se añaden a otras pestañas creativas para mantenerlos separados en SPAWN_EGGS_GROUP
        return Registry.register(
                Registries.ITEM,
                key,
                new SpawnEggItem(entityType, primaryColor, secondaryColor, new Item.Settings().registryKey(key))
        );
    }

    public static void initialize() {
    }
}
