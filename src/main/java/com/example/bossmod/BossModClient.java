package com.example.bossmod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.SpiderEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.util.Identifier;

public class BossModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityRendererRegistry.register(ModEntities.CONSUMED_SKELETON, ctx ->
                new CustomBipedRenderer(ctx, tex("consumed_skeleton.png"), 0.5F));
        EntityRendererRegistry.register(ModEntities.DARK_SKELETON, ctx ->
                new CustomBipedRenderer(ctx, tex("dark_skeleton.png"), 0.5F));

        EntityRendererRegistry.register(ModEntities.COBBLESTONE_ZOMBIE, ctx ->
                new CustomBipedRenderer(ctx, tex("cobblestone_zombie.png"), 0.5F));
        EntityRendererRegistry.register(ModEntities.DARK_COBBLESTONE_ZOMBIE, ctx ->
                new CustomBipedRenderer(ctx, tex("dark_cobblestone_zombie.png"), 0.5F));
        EntityRendererRegistry.register(ModEntities.CONSUMED_ZOMBIE, ctx ->
                new CustomBipedRenderer(ctx, tex("consumed_zombie.png"), 0.5F));

        EntityRendererRegistry.register(ModEntities.COBBLESTONE_SPIDER, ctx ->
                new CustomSpiderRenderer(ctx, tex("cobblestone_spider.png"), 0.8F));

        EntityRendererRegistry.register(ModEntities.MINI_BOSS_OSCURO, ctx ->
                new CustomBipedRenderer(ctx, tex("mini_boss_oscuro.png"), 0.7F));
        EntityRendererRegistry.register(ModEntities.SOMBRA_VORAZ, ctx ->
                new CustomBipedRenderer(ctx, tex("sombra_voraz.png"), 1.0F));
    }

    private static Identifier tex(String fileName) {
        return Identifier.of(BossMod.MOD_ID, "textures/entity/" + fileName);
    }

    private static final class CustomBipedRenderer extends MobEntityRenderer<HostileEntity, BipedEntityRenderState, BipedEntityModel<BipedEntityRenderState>> {
        private final Identifier texture;

        public CustomBipedRenderer(EntityRendererFactory.Context context, Identifier texture, float shadowRadius) {
            super(context, new BipedEntityModel<>(context.getPart(EntityModelLayers.PLAYER)), shadowRadius);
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

    private static final class CustomSpiderRenderer extends MobEntityRenderer<SpiderEntity, LivingEntityRenderState, SpiderEntityModel> {
        private final Identifier texture;

        public CustomSpiderRenderer(EntityRendererFactory.Context context, Identifier texture, float shadowRadius) {
            super(context, new SpiderEntityModel(context.getPart(EntityModelLayers.SPIDER)), shadowRadius);
            this.texture = texture;
        }

        @Override
        public LivingEntityRenderState createRenderState() {
            return new LivingEntityRenderState();
        }

        @Override
        public Identifier getTexture(LivingEntityRenderState state) {
            return this.texture;
        }
    }
}
