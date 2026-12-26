package com.pianist_wb.wintrybeasts.client.render;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.monster.slime.SlimeModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.entity.state.SlimeRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;

public class JellyOuterLayer extends RenderLayer<SlimeRenderState, SlimeModel> {
	    private final SlimeModel model;

	    public JellyOuterLayer(RenderLayerParent<SlimeRenderState, SlimeModel> renderer, EntityModelSet modelSet) {
	        super(renderer);
	        this.model = new SlimeModel(modelSet.bakeLayer(ModelLayers.SLIME_OUTER));
	    }

	    public void submit(PoseStack poseStack, SubmitNodeCollector submitNodeCollector, int lightCoords, SlimeRenderState state, float yRot, float xRot) {
	        boolean appearsGlowingWithInvisibility = state.appearsGlowing() && state.isInvisible;
	        if (!state.isInvisible || appearsGlowingWithInvisibility) {
	            int overlayCoords = LivingEntityRenderer.getOverlayCoords(state, 0.0F);
	            if (appearsGlowingWithInvisibility) {
	                submitNodeCollector.order(1)
	                    .submitModel(
	                        this.model, state, poseStack, RenderTypes.outline(JellyRenderer.JELLY_LOCATION), lightCoords, overlayCoords, state.outlineColor
	                    );
	            } else {
	                submitNodeCollector.order(1)
	                    .submitModel(
	                        this.model,
	                        state,
	                        poseStack,
	                        RenderTypes.entityTranslucent(JellyRenderer.JELLY_LOCATION),
	                        lightCoords,
	                        overlayCoords,
	                        state.outlineColor
	                    );
	            }
	        }
	    }
	}
