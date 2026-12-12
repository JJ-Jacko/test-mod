package com.jacko.testmod.entity.gold_golem;

import com.jacko.testmod.TMCommon;

import net.minecraft.client.model.animal.golem.IronGolemModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider.Context;
import net.minecraft.client.renderer.entity.layers.IronGolemCrackinessLayer;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.IronGolemRenderState;
import net.minecraft.resources.Identifier;

public class GoldGolemRenderer extends MobRenderer<GoldGolem, IronGolemRenderState, IronGolemModel> {
    private static Identifier TEXTURE = TMCommon.getModelTexture("gold_golem.png");
    
    public GoldGolemRenderer(Context context) {
        super(
            context,
            new IronGolemModel(context.bakeLayer(ModelLayers.IRON_GOLEM)),
            0.7F
        );
        this.addLayer(new IronGolemCrackinessLayer(this));
    }

    @Override
    public Identifier getTextureLocation(IronGolemRenderState state) {
        return TEXTURE;
    }

    @Override
    public IronGolemRenderState createRenderState() {
        return new IronGolemRenderState();
    }

    @Override
    public void extractRenderState(
            GoldGolem entity,
            IronGolemRenderState state,
            float partialTicks
    ) {
        super.extractRenderState(entity, state, partialTicks);
        state.crackiness = entity.getCrackiness();
    }
}
