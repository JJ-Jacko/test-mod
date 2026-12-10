package com.jacko.testmod.entity;

import com.jacko.testmod.TMCommon;

import net.minecraft.client.model.geom.ModelLayerLocation;

public class TMEntityModelLayers {
    public static final ModelLayerLocation MINI_GOLEM = createMain("mini_golem");
    
    private static ModelLayerLocation createMain(String name) {
        return new ModelLayerLocation(TMCommon.id(name), "main");
    }
}
