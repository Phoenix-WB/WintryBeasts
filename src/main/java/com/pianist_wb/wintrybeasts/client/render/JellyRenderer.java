package com.pianist_wb.wintrybeasts.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.entity.monster.Jelly;

import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.slime.SlimeModel;
import net.minecraft.client.renderer.entity.AbstractCubeMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.SlimeRenderState;
import net.minecraft.resources.Identifier;


public class JellyRenderer extends AbstractCubeMobRenderer<Jelly, SlimeRenderState, SlimeModel> {
    public static final Identifier JELLY_LOCATION = Identifier.fromNamespaceAndPath(WintryBeasts.MODID, "textures/entity/jelly.png");

    public JellyRenderer(EntityRendererProvider.Context context) {
        super(context, new SlimeModel(context.bakeLayer(ModelLayers.SLIME)));
        this.addLayer(new JellyOuterLayer(this, context.getModelSet()));
    }

    @Override
    protected void scale(SlimeRenderState state, PoseStack poseStack) {
        this.downscaleSlightly(poseStack);
        super.scale(state, poseStack);
    }

    public Identifier getTextureLocation(SlimeRenderState state) {
        return JELLY_LOCATION;
    }

    public SlimeRenderState createRenderState() {
        return new SlimeRenderState();
    }
}
