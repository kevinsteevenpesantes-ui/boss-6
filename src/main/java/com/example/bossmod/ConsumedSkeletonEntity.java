package com.example.bossmod;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.AbstractSkeletonEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class ConsumedSkeletonEntity extends AbstractSkeletonEntity {
    public ConsumedSkeletonEntity(EntityType<? extends AbstractSkeletonEntity> entityType, World world) {
        super(entityType, world);
    }

    @Override
    protected SoundEvent getStepSound() {
        return SoundEvents.ENTITY_SKELETON_STEP;
    }

    @Override
    public void onPlayerCollision(PlayerEntity player) {
        super.onPlayerCollision(player);
        if (!this.getWorld().isClient && this.canSee(player)) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 100, 1));
        }
    }

    @Override
    public ItemStack getPickBlockStack() {
        return new ItemStack(ModItems.CONSUMED_SKELETON_SPAWN_EGG);
    }
}
