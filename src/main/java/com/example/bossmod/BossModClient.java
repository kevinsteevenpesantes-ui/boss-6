package com.example.bossmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.SkeletonEntityRenderer;
import net.minecraft.client.render.entity.SpiderEntityRenderer;
import net.minecraft.client.render.entity.ZombieEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.Identifier;

public class BossModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.CONSUMED_SKELETON, SkeletonEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.DARK_SKELETON, SkeletonEntityRenderer::new);

        EntityRendererRegistry.register(ModEntities.COBBLESTONE_ZOMBIE, ZombieEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.DARK_COBBLESTONE_ZOMBIE, ZombieEntityRenderer::new);
        EntityRendererRegistry.register(ModEntities.CONSUMED_ZOMBIE, ZombieEntityRenderer::new);

        EntityRendererRegistry.register(ModEntities.COBBLESTONE_SPIDER, SpiderEntityRenderer::new);

        EntityRendererRegistry.register(ModEntities.MINI_BOSS_OSCURO, ctx ->
                new SimpleHostileRenderer(ctx, Identifier.of(BossMod.MOD_ID, "textures/entity/mini_boss_oscuro.png")));
        EntityRendererRegistry.register(ModEntities.SOMBRA_VORAZ, ctx ->
                new SimpleHostileRenderer(ctx, Identifier.of(BossMod.MOD_ID, "textures/entity/sombra_voraz.png")));
    }

    private static final class SimpleHostileRenderer extends MobEntityRenderer<HostileEntity, BipedEntityRenderState, BipedEntityModel<BipedEntityRenderState>> {
        private final Identifier texture;

        public SimpleHostileRenderer(EntityRendererFactory.Context context, Identifier texture) {
            super(context, new BipedEntityModel<>(context.getPart(EntityModelLayers.PLAYER)), 0.6F);
            this.texture = texture;
        }

        @Override
        public BipedEntityRenderState createRenderState() {
            return new BipedEntityRenderState();
        }

        @Override
        public Identifier getTexture(BipedEntityRenderState state) {
            return this.texture;
        }
    }
}
