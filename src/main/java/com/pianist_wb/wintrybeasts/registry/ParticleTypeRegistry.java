package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;

import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ParticleTypeRegistry {
	public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister
			.create(BuiltInRegistries.PARTICLE_TYPE.key(), WintryBeasts.MODID);

	public static final DeferredHolder<ParticleType<?>, SimpleParticleType> ITEM_JELLY = PARTICLE_TYPES.register("item_jelly",
			() -> new SimpleParticleType(false));
}
