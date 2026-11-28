package com.example.bossmod;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public final class ModItemGroups {
    public static final ItemGroup SPAWN_EGGS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(BossMod.MOD_ID, "spawn_eggs"),
            FabricItemGroup.builder()
                    .icon(() -> new ItemStack(ModItems.SOMBRA_VORAZ_SPAWN_EGG))
                    .displayName(Text.translatable("itemGroup." + BossMod.MOD_ID + ".spawn_eggs"))
                    .entries((displayContext, entries) -> {
                        entries.add(ModItems.CONSUMED_SKELETON_SPAWN_EGG);
                        entries.add(ModItems.DARK_SKELETON_SPAWN_EGG);
                        entries.add(ModItems.COBBLESTONE_SKELETON_SPAWN_EGG);
                        entries.add(ModItems.COBBLESTONE_ZOMBIE_SPAWN_EGG);
                        entries.add(ModItems.DARK_COBBLESTONE_ZOMBIE_SPAWN_EGG);
                        entries.add(ModItems.CONSUMED_ZOMBIE_SPAWN_EGG);
                        entries.add(ModItems.COBBLESTONE_SPIDER_SPAWN_EGG);
                        entries.add(ModItems.MINI_BOSS_OSCURO_SPAWN_EGG);
                        entries.add(ModItems.SOMBRA_VORAZ_SPAWN_EGG);
                    })
                    .build()
    );

    private ModItemGroups() {
    }

    public static void initialize() {
    }
}
