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
    public static final Item CONSUMED_SKELETON_SPAWN_EGG = registerSpawnEgg("consumed_skeleton_spawn_egg", ModEntities.CONSUMED_SKELETON);
    public static final Item DARK_SKELETON_SPAWN_EGG = registerSpawnEgg("dark_skeleton_spawn_egg", ModEntities.DARK_SKELETON);

    public static final Item COBBLESTONE_ZOMBIE_SPAWN_EGG = registerSpawnEgg("cobblestone_zombie_spawn_egg", ModEntities.COBBLESTONE_ZOMBIE);
    public static final Item DARK_COBBLESTONE_ZOMBIE_SPAWN_EGG = registerSpawnEgg("dark_cobblestone_zombie_spawn_egg", ModEntities.DARK_COBBLESTONE_ZOMBIE);
    public static final Item CONSUMED_ZOMBIE_SPAWN_EGG = registerSpawnEgg("consumed_zombie_spawn_egg", ModEntities.CONSUMED_ZOMBIE);

    public static final Item COBBLESTONE_SPIDER_SPAWN_EGG = registerSpawnEgg("cobblestone_spider_spawn_egg", ModEntities.COBBLESTONE_SPIDER);
    public static final Item MINI_BOSS_OSCURO_SPAWN_EGG = registerSpawnEgg("mini_boss_oscuro_spawn_egg", ModEntities.MINI_BOSS_OSCURO);
    public static final Item SOMBRA_VORAZ_SPAWN_EGG = registerSpawnEgg("sombra_voraz_spawn_egg", ModEntities.SOMBRA_VORAZ);

    private ModItems() {
    }

    private static Item registerSpawnEgg(String name, EntityType<? extends MobEntity> entityType) {
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(BossMod.MOD_ID, name));
        return Registry.register(
                Registries.ITEM,
                key,
                new SpawnEggItem(entityType, new Item.Settings().registryKey(key))
        );
    }

    public static void initialize() {
    }
}
