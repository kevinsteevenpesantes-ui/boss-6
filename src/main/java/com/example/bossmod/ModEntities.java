package com.example.bossmod;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModEntities {
    public static final RegistryKey<EntityType<?>> CONSUMED_SKELETON_KEY = RegistryKey.of(
            RegistryKeys.ENTITY_TYPE,
            Identifier.of(BossMod.MOD_ID, "consumed_skeleton")
    );

    public static final RegistryKey<EntityType<?>> DARK_SKELETON_KEY = RegistryKey.of(
            RegistryKeys.ENTITY_TYPE,
            Identifier.of(BossMod.MOD_ID, "dark_skeleton")
    );

    public static final EntityType<ConsumedSkeletonEntity> CONSUMED_SKELETON = Registry.register(
            Registries.ENTITY_TYPE,
            CONSUMED_SKELETON_KEY,
            EntityType.Builder.create(ConsumedSkeletonEntity::new, SpawnGroup.MONSTER)
                    .dimensions(0.6F, 1.99F)
                    .build(CONSUMED_SKELETON_KEY)
    );

    public static final EntityType<DarkSkeletonEntity> DARK_SKELETON = Registry.register(
            Registries.ENTITY_TYPE,
            DARK_SKELETON_KEY,
            EntityType.Builder.create(DarkSkeletonEntity::new, SpawnGroup.MONSTER)
                    .dimensions(0.6F, 1.99F)
                    .build(DARK_SKELETON_KEY)
    );

    private ModEntities() {
    }

    public static void initialize() {
        FabricDefaultAttributeRegistry.register(
                CONSUMED_SKELETON,
                HostileEntity.createHostileAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 40.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.27)
                        .add(EntityAttributes.ATTACK_DAMAGE, 5.0)
        );

        FabricDefaultAttributeRegistry.register(
                DARK_SKELETON,
                HostileEntity.createHostileAttributes()
                        .add(EntityAttributes.MAX_HEALTH, 50.0)
                        .add(EntityAttributes.MOVEMENT_SPEED, 0.28)
                        .add(EntityAttributes.ATTACK_DAMAGE, 6.0)
        );
    }
}
