package com.jacko.testmod;

import com.jacko.testmod.entity.TMEntityModelLayers;
import com.jacko.testmod.entity.TMEntityTypes;
import com.jacko.testmod.entity.minigolem.MiniGolemEntityRenderer;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TMClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		TMEntityModelLayers.registerModelLayers();
		EntityRenderers.register(TMEntityTypes.MINI_GOLEM, MiniGolemEntityRenderer::new);
	}
}