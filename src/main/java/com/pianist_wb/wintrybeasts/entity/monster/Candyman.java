package com.pianist_wb.wintrybeasts.entity.monster;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager.ControllerRegistrar;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.LoopType;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class Candyman extends Monster implements GeoEntity {
	public static final float SCALE = 0.6f;

	private static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("animation.candyman.idle");
	private static final RawAnimation WALK_ANIM = RawAnimation.begin().thenLoop("animation.candyman.walk");
	private static final RawAnimation ATTACK_ANIM = RawAnimation.begin().then("animation.candyman.attack",
			LoopType.PLAY_ONCE);
	private static final RawAnimation ROTATE_HEAD_ANIM = RawAnimation.begin()
			.thenLoop("animation.candyman.rotate_head");
	private static final RawAnimation SCALE_ADJUST_ANIM = RawAnimation.begin().thenLoop("animation.candyman.scale");

	private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

	public Candyman(EntityType<? extends Monster> type, Level level) {
		super(type, level);
	}

	@Override
	public boolean doHurtTarget(ServerLevel level, Entity target) {
		boolean wasHurt = super.doHurtTarget(level, target);

		if (wasHurt && target instanceof LivingEntity living) {
			living.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 100, 0));
		}

		return wasHurt;
	}

	@Override
	public void swingForAttack(InteractionHand hand) {
		triggerAnim("Attacking", "attack");
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.MOVEMENT_SPEED, 0.2D)
				.add(Attributes.KNOCKBACK_RESISTANCE, 0.5D);
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.0D, true));
		this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 1.0D));
		this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));

		this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
	}

	@Override
	public void registerControllers(ControllerRegistrar controllers) {
		controllers.add(new AnimationController<>("Movement", state -> {
			if (state.isMoving()) {
				return state.setAndContinue(WALK_ANIM);
			}
			return state.setAndContinue(IDLE_ANIM);
		}));

		AnimationController<Candyman> attackController = new AnimationController<>("Attacking",
				_ -> PlayState.CONTINUE);
		attackController.triggerableAnim("attack", ATTACK_ANIM);
		controllers.add(attackController);

		controllers.add(new AnimationController<>("Head_Rotation", state -> {
			return state.setAndContinue(ROTATE_HEAD_ANIM);
		}));

		controllers.add(new AnimationController<>("Scale_Adjustment", state -> {
			return state.setAndContinue(SCALE_ADJUST_ANIM);
		}));
	}

	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache() {
		return this.geoCache;
	}
}
