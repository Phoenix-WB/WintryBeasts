package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.particle.JellyProvider;

import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.core.particles.SimpleParticleType;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister.ParticleProviders;
import net.neoforged.neoforge.registries.DeferredHolder;

public class ParticleProviderRegistry {
	public static final ParticleProviders PARTICLE_PROVIDERS = DependentDeferredRegister
			.createParticleProviders(WintryBeasts.MODID);

	public static final DeferredHolder<ParticleProvider<?>, ParticleProvider<SimpleParticleType>> JELLY_PARTICLE_PROVIDER = PARTICLE_PROVIDERS
			.registerProvider(ParticleTypeRegistry.ITEM_JELLY, () -> new JellyProvider());
}
