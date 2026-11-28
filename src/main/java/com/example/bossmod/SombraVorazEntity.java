package com.example.bossmod;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAroundGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;

public class SombraVorazEntity extends HostileEntity {
    public static final float PHASE_1_MAX_HEALTH = 6000.0F;   // 3,000 corazones
    public static final float PHASE_2_MAX_HEALTH = 14000.0F;  // 7,000 corazones
    public static final float PHASE_3_MAX_HEALTH = 36000.0F;  // 18,000 corazones
    public static final float DAMAGE_MULTIPLIER = 3.0F;
    public static final int SUMMON_PER_TYPE = 30;

    private final ServerBossBar bossBar = new ServerBossBar(
            Text.translatable("entity.bossmod.sombra_voraz"),
            BossBar.Color.PURPLE,
            BossBar.Style.PROGRESS
    );

    private int phase = 1;
    private int exhaustedTicks = 0;
    private int summonCooldown = 200;
    private boolean chunkForced = false;
    private ChunkPos forcedChunkPos = null;

    public SombraVorazEntity(EntityType<? extends HostileEntity> entityType, World world) {
        super(entityType, world);
        this.experiencePoints = 500;
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.25D, false));
        this.goalSelector.add(5, new WanderAroundFarGoal(this, 0.9D));
        this.goalSelector.add(6, new LookAtEntityGoal(this, PlayerEntity.class, 16.0F));
        this.goalSelector.add(7, new LookAroundGoal(this));

        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    @Override
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.getWorld().isClient && this.getWorld() instanceof ServerWorld serverWorld) {
            maintainChunkPersistence(serverWorld);
            updatePhaseProgression();

            if (this.exhaustedTicks > 0) {
                this.exhaustedTicks--;
                this.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 25, 1, false, false));
            } else {
                this.summonCooldown--;
                if (this.summonCooldown <= 0) {
                    summonMinionWave(serverWorld);
                    this.summonCooldown = 360;
                }
            }

            this.bossBar.setPercent(Math.max(0.0F, Math.min(1.0F, this.getHealth() / this.getMaxHealth())));
        }
    }

    private void maintainChunkPersistence(ServerWorld world) {
        ChunkPos current = this.getChunkPos();
        if (!this.chunkForced || !current.equals(this.forcedChunkPos)) {
            if (this.forcedChunkPos != null && !this.forcedChunkPos.equals(current)) {
                world.setChunkForced(this.forcedChunkPos.x, this.forcedChunkPos.z, false);
            }
            world.setChunkForced(current.x, current.z, true);
            this.forcedChunkPos = current;
            this.chunkForced = true;
        }
    }

    private void releaseChunkPersistence(ServerWorld world) {
        if (this.chunkForced && this.forcedChunkPos != null) {
            world.setChunkForced(this.forcedChunkPos.x, this.forcedChunkPos.z, false);
            this.chunkForced = false;
            this.forcedChunkPos = null;
        }
    }

    private void updatePhaseProgression() {
        if (this.phase == 1 && this.getHealth() <= 1.0F) {
            this.phase = 2;
            this.exhaustedTicks = 120;
            this.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.MAX_HEALTH).setBaseValue(PHASE_2_MAX_HEALTH);
            this.setHealth(PHASE_2_MAX_HEALTH);
        } else if (this.phase == 2 && this.getHealth() <= 1.0F) {
            this.phase = 3;
            this.exhaustedTicks = 160;
            this.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.MAX_HEALTH).setBaseValue(PHASE_3_MAX_HEALTH);
            this.setHealth(PHASE_3_MAX_HEALTH);
        } else if (this.phase == 3 && this.exhaustedTicks == 0 && this.getHealth() < PHASE_3_MAX_HEALTH * 0.25F && this.random.nextInt(300) == 0) {
            this.exhaustedTicks = 80;
        }
    }

    private void summonMinionWave(ServerWorld world) {
        EntityType<?>[] minionTypes = {
                ModEntities.CONSUMED_SKELETON,
                ModEntities.DARK_SKELETON,
                ModEntities.COBBLESTONE_SKELETON,
                ModEntities.COBBLESTONE_ZOMBIE,
                ModEntities.DARK_COBBLESTONE_ZOMBIE,
                ModEntities.CONSUMED_ZOMBIE,
                ModEntities.COBBLESTONE_SPIDER
        };

        for (EntityType<?> type : minionTypes) {
            for (int i = 0; i < SUMMON_PER_TYPE; i++) {
                double offsetX = (this.random.nextDouble() - 0.5) * 14.0;
                double offsetZ = (this.random.nextDouble() - 0.5) * 14.0;
                Entity spawned = type.spawn(
                        world,
                        this.getBlockPos().add((int) offsetX, 0, (int) offsetZ),
                        SpawnReason.EVENT
                );
                if (spawned instanceof LivingEntity living && this.getTarget() != null && living instanceof HostileEntity hostile) {
                    hostile.setTarget(this.getTarget());
                }
            }
        }
    }

    @Override
    public boolean tryAttack(ServerWorld world, Entity target) {
        if (this.exhaustedTicks > 0) {
            return false;
        }
        boolean hit = super.tryAttack(world, target);
        if (hit && target instanceof LivingEntity living) {
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 140, 0));
            living.addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, 100, 1));
        }
        return hit;
    }

    @Override
    public boolean damage(ServerWorld world, DamageSource source, float amount) {
        float adjustedAmount = this.exhaustedTicks > 0 ? amount * 1.5F : amount;
        return super.damage(world, source, adjustedAmount);
    }

    @Override
    public void onDeath(DamageSource damageSource) {
        if (this.getWorld() instanceof ServerWorld serverWorld) {
            releaseChunkPersistence(serverWorld);
        }
        this.bossBar.clearPlayers();
        super.onDeath(damageSource);
    }

    @Override
    public void remove(RemovalReason reason) {
        if (!this.getWorld().isClient && this.getWorld() instanceof ServerWorld serverWorld) {
            releaseChunkPersistence(serverWorld);
        }
        this.bossBar.clearPlayers();
        super.remove(reason);
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putInt("Phase", this.phase);
        nbt.putInt("ExhaustedTicks", this.exhaustedTicks);
        nbt.putInt("SummonCooldown", this.summonCooldown);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        this.phase = Math.max(1, nbt.getInt("Phase"));
        this.exhaustedTicks = nbt.getInt("ExhaustedTicks");
        this.summonCooldown = nbt.getInt("SummonCooldown");
    }

    @Override
    public ItemStack getPickBlockStack() {
        return new ItemStack(ModItems.SOMBRA_VORAZ_SPAWN_EGG);
    }
}
