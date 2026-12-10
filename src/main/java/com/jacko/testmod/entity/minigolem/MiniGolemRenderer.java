package com.jacko.testmod.entity.minigolem;

import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;

import com.jacko.testmod.TMCommon;
import com.jacko.testmod.entity.TMEntityModelLayers;

import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class MiniGolemRenderer extends MobRenderer<MiniGolem, LivingEntityRenderState, MiniGolemModel> {
    private static Identifier TEXTURE = TMCommon.getModelTexture("mini_golem.png");
    
    public MiniGolemRenderer(Context context) {
        super(
            context,
            new MiniGolemModel(context.bakeLayer(TMEntityModelLayers.MINI_GOLEM)),
            0.375F
        );
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

}
