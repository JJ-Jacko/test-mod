package com.jacko.testmod;

import com.jacko.testmod.entity.TMModelLayers;
import com.jacko.testmod.entity.gold_golem.GoldGolemRenderer;
import com.jacko.testmod.entity.TMEntities;
import com.jacko.testmod.entity.minigolem.MiniGolemModel;
import com.jacko.testmod.entity.minigolem.MiniGolemRenderer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.animal.golem.IronGolemModel;
import net.minecraft.client.renderer.entity.EntityRenderers;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;

public class TMClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		registerEntityRenderers();
		registerLayerDefinitions();
	}
	
	private static void registerEntityRenderers() {
		EntityRenderers.register(TMEntities.MINI_GOLEM, MiniGolemRenderer::new);
		EntityRenderers.register(TMEntities.GOLD_GOLEM, GoldGolemRenderer::new);
		EntityRenderers.register(TMEntities.HOT_TATER, ThrownItemRenderer::new);
	}

	private static void registerLayerDefinitions() {
		ModelLayerRegistry.registerModelLayer(TMModelLayers.MINI_GOLEM, MiniGolemModel::create);
		ModelLayerRegistry.registerModelLayer(TMModelLayers.GOLD_GOLEM, IronGolemModel::createBodyLayer);
	}
}