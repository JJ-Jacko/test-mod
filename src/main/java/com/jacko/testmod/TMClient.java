package com.jacko.testmod;

import com.jacko.testmod.entity.TMEntityModelLayers;
import com.jacko.testmod.entity.TMEntityTypes;
import com.jacko.testmod.entity.minigolem.MiniGolemEntityModel;
import com.jacko.testmod.entity.minigolem.MiniGolemRenderer;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TMClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		registerEntityRenderers();
		registerLayerDefinitions();
	}
	
	private static void registerEntityRenderers() {
		EntityRenderers.register(TMEntityTypes.MINI_GOLEM, MiniGolemRenderer::new);
	}

	private static void registerLayerDefinitions() {
		ModelLayerRegistry.registerModelLayer(TMEntityModelLayers.MINI_GOLEM, MiniGolemEntityModel::getTextureModelData);
	}
}