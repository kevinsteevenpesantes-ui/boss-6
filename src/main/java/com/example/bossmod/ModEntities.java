package com.example.bossmod;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.mob.WardenEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModEntities {
    public static final RegistryKey<EntityType<?>> CONSUMED_SKELETON_KEY = keyOf("consumed_skeleton");
    public static final RegistryKey<EntityType<?>> DARK_SKELETON_KEY = keyOf("dark_skeleton");
    public static final RegistryKey<EntityType<?>> COBBLESTONE_SKELETON_KEY = keyOf("cobblestone_skeleton");
    public static final RegistryKey<EntityType<?>> COBBLESTONE_ZOMBIE_KEY = keyOf("cobblestone_zombie");
    public static final RegistryKey<EntityType<?>> DARK_COBBLESTONE_ZOMBIE_KEY = keyOf("dark_cobblestone_zombie");
    public static final RegistryKey<EntityType<?>> CONSUMED_ZOMBIE_KEY = keyOf("consumed_zombie");
    public static final RegistryKey<EntityType<?>> COBBLESTONE_SPIDER_KEY = keyOf("cobblestone_spider");
    public static final RegistryKey<EntityType<?>> MINI_BOSS_OSCURO_KEY = keyOf("mini_boss_oscuro");
    public static final RegistryKey<EntityType<?>> SOMBRA_VORAZ_KEY = keyOf("sombra_voraz");

    public static final EntityType<ConsumedSkeletonEntity> CONSUMED_SKELETON = register(
            CONSUMED_SKELETON_KEY,
            EntityType.Builder.create(ConsumedSkeletonEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.99F)
    );
    public static final EntityType<DarkSkeletonEntity> DARK_SKELETON = register(
            DARK_SKELETON_KEY,
            EntityType.Builder.create(DarkSkeletonEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.99F)
    );
    public static final EntityType<CobblestoneSkeletonEntity> COBBLESTONE_SKELETON = register(
            COBBLESTONE_SKELETON_KEY,
            EntityType.Builder.create(CobblestoneSkeletonEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.99F)
    );
    public static final EntityType<CobblestoneZombieEntity> COBBLESTONE_ZOMBIE = register(
            COBBLESTONE_ZOMBIE_KEY,
            EntityType.Builder.create(CobblestoneZombieEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F)
    );
    public static final EntityType<DarkCobblestoneZombieEntity> DARK_COBBLESTONE_ZOMBIE = register(
            DARK_COBBLESTONE_ZOMBIE_KEY,
            EntityType.Builder.create(DarkCobblestoneZombieEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F)
    );
    public static final EntityType<ConsumedZombieEntity> CONSUMED_ZOMBIE = register(
            CONSUMED_ZOMBIE_KEY,
            EntityType.Builder.create(ConsumedZombieEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F)
    );
    public static final EntityType<CobblestoneSpiderEntity> COBBLESTONE_SPIDER = register(
            COBBLESTONE_SPIDER_KEY,
            EntityType.Builder.create(CobblestoneSpiderEntity::new, SpawnGroup.MONSTER).dimensions(1.4F, 0.9F)
    );
    public static final EntityType<MiniBossOscuroEntity> MINI_BOSS_OSCURO = register(
            MINI_BOSS_OSCURO_KEY,
            EntityType.Builder.create(MiniBossOscuroEntity::new, SpawnGroup.MONSTER).dimensions(0.9F, 2.9F)
    );
    public static final EntityType<SombraVorazEntity> SOMBRA_VORAZ = register(
            SOMBRA_VORAZ_KEY,
            EntityType.Builder.create(SombraVorazEntity::new, SpawnGroup.MONSTER).dimensions(1.8F, 3.6F)
    );

    private ModEntities() {
    }

    private static RegistryKey<EntityType<?>> keyOf(String path) {
        return RegistryKey.of(RegistryKeys.ENTITY_TYPE, Identifier.of(BossMod.MOD_ID, path));
    }

    private static <T extends net.minecraft.entity.Entity> EntityType<T> register(
            RegistryKey<EntityType<?>> key,
            EntityType.Builder<T> builder
    ) {
        return Registry.register(Registries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(
                CONSUMED_SKELETON,
                HostileEntity.createHostileAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 40.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.27)
                        .add(EntityAttributes.ATTACK_DAMAGE, 5.0 * SombraVorazEntity.DAMAGE_MULTIPLIER)
        );
        FabricDefaultAttributeRegistry.register(
                DARK_SKELETON,
                HostileEntity.createHostileAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 50.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.28)
                        .add(EntityAttributes.ATTACK_DAMAGE, 6.0 * SombraVorazEntity.DAMAGE_MULTIPLIER)
        );
        FabricDefaultAttributeRegistry.register(
                COBBLESTONE_SKELETON,
                HostileEntity.createHostileAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 55.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.25)
                        .add(EntityAttributes.ATTACK_DAMAGE, 5.5 * SombraVorazEntity.DAMAGE_MULTIPLIER)
        );

        FabricDefaultAttributeRegistry.register(
                COBBLESTONE_ZOMBIE,
                ZombieEntity.createZombieAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 45.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.24)
                        .add(EntityAttributes.ATTACK_DAMAGE, 5.0 * SombraVorazEntity.DAMAGE_MULTIPLIER)
        );
        FabricDefaultAttributeRegistry.register(
                DARK_COBBLESTONE_ZOMBIE,
                ZombieEntity.createZombieAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 60.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.26)
                        .add(EntityAttributes.ATTACK_DAMAGE, 6.5 * SombraVorazEntity.DAMAGE_MULTIPLIER)
        );
        FabricDefaultAttributeRegistry.register(
                CONSUMED_ZOMBIE,
                ZombieEntity.createZombieAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 55.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.27)
                        .add(EntityAttributes.ATTACK_DAMAGE, 6.0 * SombraVorazEntity.DAMAGE_MULTIPLIER)
        );

        FabricDefaultAttributeRegistry.register(
                COBBLESTONE_SPIDER,
                SpiderEntity.createSpiderAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 42.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.32)
                        .add(EntityAttributes.ATTACK_DAMAGE, 5.0 * SombraVorazEntity.DAMAGE_MULTIPLIER)
        );

        FabricDefaultAttributeRegistry.register(
                MINI_BOSS_OSCURO,
                WardenEntity.createWardenAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 800.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.33)
                        .add(EntityAttributes.ATTACK_DAMAGE, 24.0 * SombraVorazEntity.DAMAGE_MULTIPLIER)
        );

        FabricDefaultAttributeRegistry.register(
                SOMBRA_VORAZ,
                HostileEntity.createHostileAttributes()
                        .add(EntityAttributes.MAX_HEALTH, SombraVorazEntity.PHASE_1_MAX_HEALTH)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.34)
                        .add(EntityAttributes.ATTACK_DAMAGE, 18.0 * SombraVorazEntity.DAMAGE_MULTIPLIER)
                        .add(EntityAttributes.KNOCKBACK_RESISTANCE, 0.9)
        );
    }
}
