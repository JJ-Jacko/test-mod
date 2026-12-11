package com.jacko.testmod.entity;

import com.jacko.testmod.TMCommon;

import net.minecraft.client.model.geom.ModelLayerLocation;

public class TMModelLayers {
    public static final ModelLayerLocation MINI_GOLEM = register("mini_golem");
    public static final ModelLayerLocation GOLD_GOLEM = register("gold_golem");
    
    private static ModelLayerLocation register(final String model) {
        return new ModelLayerLocation(TMCommon.id(model), "main");
    }
}
