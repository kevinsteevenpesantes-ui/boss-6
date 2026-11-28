package com.example.bossmod;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class DarkSkeletonEntity extends AbstractSkeletonEntity {
    public DarkSkeletonEntity(EntityType<? extends AbstractSkeletonEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    public ItemStack getPickBlockStack() {
        return new ItemStack(ModItems.DARK_SKELETON_SPAWN_EGG);
    }
}
