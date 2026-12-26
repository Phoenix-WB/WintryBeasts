package com.pianist_wb.wintrybeasts.entity.monster;

import com.pianist_wb.wintrybeasts.registry.ParticleTypeRegistry;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.level.Level;

public class Jelly extends Slime {
	public Jelly(EntityType<? extends Slime> type, Level level) {
		super(type, level);
	}
	
	@Override
	protected void registerGoals() {
	}
	
	@Override
	protected ParticleOptions getParticleType() {
		return ParticleTypeRegistry.ITEM_JELLY.get();
	}
}
