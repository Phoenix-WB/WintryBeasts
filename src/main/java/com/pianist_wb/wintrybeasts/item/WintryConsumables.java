package com.pianist_wb.wintrybeasts.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.item.consume_effects.ApplyStatusEffectsConsumeEffect;

public class WintryConsumables {
	public static final Consumable CANDYCANE = Consumable.builder().consumeSeconds(4F).animation(ItemUseAnimation.EAT)
			.sound(SoundEvents.GENERIC_EAT).hasConsumeParticles(true)
			.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.SPEED, 300, 0), 1.0F))
			.build();

	public static final Consumable JELLY = Consumables.defaultFood()
			.onConsume(new ApplyStatusEffectsConsumeEffect(new MobEffectInstance(MobEffects.JUMP_BOOST, 200, 1), 1.0F))
			.build();
}
