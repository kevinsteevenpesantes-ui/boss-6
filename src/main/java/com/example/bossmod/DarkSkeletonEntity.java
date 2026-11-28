package com.example.bossmod;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.SkeletonEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class DarkSkeletonEntity extends SkeletonEntity {
    public DarkSkeletonEntity(EntityType<? extends SkeletonEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    public void onPlayerCollision(PlayerEntity player) {
        if (!this.getWorld().isClient && this.canSee(player)) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 100, 0));
        }
    }

    @Override
    public ItemStack getPickBlockStack() {
        return new ItemStack(ModItems.DARK_SKELETON_SPAWN_EGG);
    }
}
