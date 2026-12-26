package com.pianist_wb.wintrybeasts.entity.monster;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager.ControllerRegistrar;
import com.geckolib.util.GeckoLibUtil;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;

public class Gifter extends Monster implements GeoEntity {
	private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);
	
	public Gifter(EntityType<? extends Monster> type, Level level) {
		super(type, level);
	}
	
	@Override
	protected void registerGoals() {
	}
	
	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes().add(Attributes.MOVEMENT_SPEED, 1.0D)
				.add(Attributes.ATTACK_DAMAGE, 0D).add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
				.add(Attributes.MAX_HEALTH, 20.0D);
	}

	@Override
	public void registerControllers(ControllerRegistrar controllers) {		
	}

	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache() {
		return this.geoCache;
	}
}
