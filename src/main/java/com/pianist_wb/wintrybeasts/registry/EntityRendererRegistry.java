package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.client.render.ArcingFireworkEntityRenderer;
import com.pianist_wb.wintrybeasts.entity.projectile.ArcingFireworkEntity;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister.EntityRenderers;
import net.neoforged.neoforge.registries.DeferredHolder;

public class EntityRendererRegistry {
	public static final EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister
			.createEntityRenderers(WintryBeasts.MODID);

	public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<ArcingFireworkEntity>> ARCING_FIREWORK_ENTITY_RENDERER = ENTITY_RENDERERS
			.registerRenderer(EntityTypeRegistry.ARCING_FIREWORK, ArcingFireworkEntityRenderer::new);
}
