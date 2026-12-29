package com.pianist_wb.wintrybeasts.entity.monster;

import com.pianist_wb.wintrybeasts.registry.ParticleTypeRegistry;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.cubemob.Slime;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;

public class Jelly extends Slime {
	public Jelly(EntityType<? extends Slime> type, Level level) {
		super(type, level);
	}
	
	@Override
	protected void setSpawnSize(ServerLevelAccessor level, DifficultyInstance difficulty) {
        RandomSource random = level.getRandom();
        int sizeScale = random.nextInt(2);
        if (sizeScale < 1 && random.nextFloat() < 0.5F * difficulty.getSpecialMultiplier()) {
            sizeScale++;
        }

        int size = 1 << sizeScale;
        this.setSize(size, true);
	}
	
	@Override
	protected ParticleOptions getParticleType() {
		return ParticleTypeRegistry.ITEM_JELLY.get();
	}
}
