package com.pianist_wb.wintrybeasts.registry;

import com.geckolib.renderer.GeoEntityRenderer;
import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.client.render.ArcingFireworkEntityRenderer;
import com.pianist_wb.wintrybeasts.client.render.JellyRenderer;
import com.pianist_wb.wintrybeasts.entity.monster.Candyman;
import com.pianist_wb.wintrybeasts.entity.monster.Gifter;
import com.pianist_wb.wintrybeasts.entity.monster.Jelly;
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

	public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<Gifter>> GIFTER_ENTITY_RENDERER = ENTITY_RENDERERS
			.registerRenderer(EntityTypeRegistry.GIFTER,
					context -> new GeoEntityRenderer<>(context, EntityTypeRegistry.GIFTER.get()));

	public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<Candyman>> CANDYMAN_ENTITY_RENDERER = ENTITY_RENDERERS
			.registerRenderer(EntityTypeRegistry.CANDYMAN,
					context -> new GeoEntityRenderer<>(context, EntityTypeRegistry.CANDYMAN.get()));

	public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<Jelly>> JELLY_ENTITY_RENDERER = ENTITY_RENDERERS
			.registerRenderer(EntityTypeRegistry.JELLY, JellyRenderer::new);
}
