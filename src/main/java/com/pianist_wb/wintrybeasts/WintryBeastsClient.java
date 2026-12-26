package com.pianist_wb.wintrybeasts;

import com.pianist_wb.wintrybeasts.registry.EntityRendererRegistry;
import com.pianist_wb.wintrybeasts.registry.ParticleProviderRegistry;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(value = WintryBeasts.MODID, dist = Dist.CLIENT)
public class WintryBeastsClient {
	public WintryBeastsClient(IEventBus clientModEventBus, ModContainer modContainer) {
		EntityRendererRegistry.ENTITY_RENDERERS.register(clientModEventBus);
		ParticleProviderRegistry.PARTICLE_PROVIDERS.register(clientModEventBus);
	}
}
