package com.example.bossmod;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class ConsumedSkeletonEntity extends AbstractSkeletonEntity {
    public ConsumedSkeletonEntity(EntityType<? extends AbstractSkeletonEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected void dropEquipment(net.minecraft.server.world.ServerWorld world, net.minecraft.entity.damage.DamageSource source, boolean causedByPlayer) {
        super.dropEquipment(world, source, causedByPlayer);
    }

    @Override
    public ItemStack getPickBlockStack() {
        return new ItemStack(ModItems.CONSUMED_SKELETON_SPAWN_EGG);
    }
}
