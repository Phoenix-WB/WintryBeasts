package com.pianist_wb.wintrybeasts.particle;

import org.jspecify.annotations.Nullable;

import com.pianist_wb.wintrybeasts.registry.ItemRegistry;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.BreakingItemParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStackTemplate;

public class JellyProvider extends BreakingItemParticle.ItemParticleProvider<SimpleParticleType> {
	@Override
	public @Nullable Particle createParticle(SimpleParticleType options, ClientLevel level, double x, double y,
			double z, double xAux, double yAux, double zAux, RandomSource random) {
		return new BreakingItemParticle(level, x, y, z,
				this.getSprite(new ItemStackTemplate(ItemRegistry.JELLY.get()), level, random));
	}
}
