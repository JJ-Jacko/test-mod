package com.jacko.testmod.entity.minigolem;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartNames;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.util.Mth;

public class MiniGolemModel extends EntityModel<LivingEntityRenderState> {
    private final ModelPart head;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;
    
    public MiniGolemModel(ModelPart root) {
        super(root);
        this.head = root.getChild(PartNames.HEAD);
        this.leftLeg = root.getChild(PartNames.LEFT_LEG);
        this.rightLeg = root.getChild(PartNames.RIGHT_LEG);
    }

    public static LayerDefinition create() {
        MeshDefinition modelData = new MeshDefinition();
        PartDefinition root = modelData.getRoot();
        root.addOrReplaceChild(
            PartNames.BODY,
            CubeListBuilder.create().addBox(-6, -6, -6, 12, 12, 12),
            PartPose.offset(0, 8, 0)
        );
        root.addOrReplaceChild(
            PartNames.HEAD,
            CubeListBuilder.create().texOffs(36, 0).addBox(-3, -6, -3, 6, 6, 6),
            PartPose.offset(0, 2, 0)
        );
        root.addOrReplaceChild(
                PartNames.LEFT_LEG,
                CubeListBuilder.create().texOffs(48, 12).addBox(-2, 0, -2, 4, 10, 4),
                PartPose.offset(-2.5f, 14, 0)
        );
        root.addOrReplaceChild(
                PartNames.RIGHT_LEG,
                CubeListBuilder.create().texOffs(48, 12).addBox(-2, 0, -2, 4, 10, 4),
                PartPose.offset(2.5f, 14, 0)
        );
        
        return LayerDefinition.create(modelData, 64, 32);
    }

    @Override
    public void setupAnim(LivingEntityRenderState state) {
        super.setupAnim(state);

        this.head.xRot = state.xRot * Mth.DEG_TO_RAD;
        this.head.yRot = state.yRot * Mth.DEG_TO_RAD;
        float limbSwingAmpliude = state.walkAnimationSpeed;
        float limbSwingAnimationProgress = state.walkAnimationPos;
        this.leftLeg.xRot = Mth.cos(limbSwingAnimationProgress * 0.2F + Mth.PI) * 1.4F * limbSwingAmpliude;
        this.rightLeg.xRot = Mth.cos(limbSwingAnimationProgress * 0.2F) * 1.4F * limbSwingAmpliude;
    }
}
