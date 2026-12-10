package com.jacko.testmod.entity;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;

import com.jacko.testmod.TMCommon;

import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class MiniGolemEntityRenderer extends MobRenderer<MiniGolemEntity, MiniGolemEntityRenderState, MiniGolemEntityModel> {
    private static Identifier TEXTURE = TMCommon.id("textures/entity/mini_golem.png");
    
    public MiniGolemEntityRenderer(Context context) {
        super(
            context,
            new MiniGolemEntityModel(context.bakeLayer(TMEntityModelLayers.MINI_GOLEM)),
            0.375F
        );
    }

    @Override
    public Identifier getTextureLocation(MiniGolemEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public MiniGolemEntityRenderState createRenderState() {
        return new MiniGolemEntityRenderState();
    }

}
