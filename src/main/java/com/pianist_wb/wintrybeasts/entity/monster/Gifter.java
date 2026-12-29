package com.pianist_wb.wintrybeasts.entity.monster;

import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager.ControllerRegistrar;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import com.geckolib.animation.object.LoopType;
import com.geckolib.animation.object.PlayState;
import com.geckolib.util.GeckoLibUtil;
import com.pianist_wb.wintrybeasts.entity.projectile.ArcingFireworkEntity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.network.syncher.SynchedEntityData.Builder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class Gifter extends Monster implements GeoEntity, RangedAttackMob {
	private static final EntityDataAccessor<Boolean> SHOOTING_STATE_ID = SynchedEntityData.defineId(Gifter.class,
			EntityDataSerializers.BOOLEAN);

	private static final RawAnimation IDLE_ANIM = RawAnimation.begin().thenLoop("animation.gifter.idle");
	private static final RawAnimation WALK_ANIM = RawAnimation.begin().thenLoop("animation.gifter.walk");
	private static final RawAnimation START_SHOOTING_ANIM = RawAnimation.begin()
			.thenPlayAndHold("animation.gifter.start_shooting");
	private static final RawAnimation STOP_SHOOTING_ANIM = RawAnimation.begin().then("animation.gifter.stop_shooting",
			LoopType.PLAY_ONCE);

	private final AnimatableInstanceCache geoCache = GeckoLibUtil.createInstanceCache(this);

	public Gifter(EntityType<? extends Monster> type, Level level) {
		super(type, level);
	}

	@Override
	public void performRangedAttack(LivingEntity target, float power) {	
		ArcingFireworkEntity arcingFirework = Projectile.spawnProjectile(
				new ArcingFireworkEntity(this.level(), this.getX(), this.getEyeY(), this.getZ()),
				(ServerLevel) this.level(), ItemStack.EMPTY);
		
		float targetDistance = power * getAttackRadius();
		float launchVelocity = estimateLaunchVelocity(arcingFirework, targetDistance);

		arcingFirework.setOwner(this);
		arcingFirework.shootFromRotation(this, -arcingFirework.getLaunchAngle(), this.getYHeadRot(), 0, launchVelocity, 0);
	}
	
	// Estimating how much initial velocity is required from a launch angle and constant gravity
	// Derived this in my notebook from:
	// x_y = v_y*t + 1/2 * a*t^2 where x_y = 0 (projectile landing)
	// v_x = v*cos(theta)
	// v_y = v*sin(theta)
	// and x_x = v_x*t where x_x describes how long it takes a parabolic projectile to land on the ground after launching
	private float estimateLaunchVelocity(ArcingFireworkEntity firework, float targetDistance) {
		float num = (float) firework.getDownwardAcceleration() * targetDistance;
		float den = 2*Mth.sin(firework.getLaunchAngle() * Mth.DEG_TO_RAD)*Mth.cos(firework.getLaunchAngle() * Mth.DEG_TO_RAD);
		return Mth.sqrt(num / den);
	}
	
	public float getAttackRadius() {
		return 20f;
	}

	public void startShooting() {
		if (!Gifter.this.getShootingState()) {
			Gifter.this.setShootingState(true);
			Gifter.this.triggerAnim("Shooting", "start_shoot");
		}
	}

	public void stopShooting() {
		if (Gifter.this.getShootingState()) {
			Gifter.this.setShootingState(false);
			Gifter.this.triggerAnim("Shooting", "stop_shoot");
		}
	}

	@Override
	protected void registerGoals() {
		this.goalSelector.addGoal(1, new GifterRangedAttackGoal(1.0D, 40, getAttackRadius()));
		this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 1.0D));
		this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, Player.class, 8.0F));
		this.goalSelector.addGoal(3, new RandomLookAroundGoal(this));

		this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
		this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
		this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
	}

	public static AttributeSupplier.Builder createAttributes() {
		return Monster.createMonsterAttributes().add(Attributes.MOVEMENT_SPEED, 0.22D).add(Attributes.ATTACK_DAMAGE, 0D)
				.add(Attributes.MAX_HEALTH, 20.0D);
	}

	@Override
	public void registerControllers(ControllerRegistrar controllers) {
		controllers.add(new AnimationController<>("Movement", state -> {
			if (state.isMoving()) {
				return state.setAndContinue(WALK_ANIM);
			}

			return state.setAndContinue(IDLE_ANIM);
		}));

		AnimationController<Gifter> shootingController = new AnimationController<>("Shooting", _ -> PlayState.CONTINUE);

		shootingController.triggerableAnim("start_shoot", START_SHOOTING_ANIM);
		shootingController.triggerableAnim("stop_shoot", STOP_SHOOTING_ANIM);

		controllers.add(shootingController);
	}

	public void setShootingState(boolean shootingState) {
		this.entityData.set(SHOOTING_STATE_ID, shootingState);
	}

	public boolean getShootingState() {
		return this.entityData.get(SHOOTING_STATE_ID);
	}

	@Override
	protected void defineSynchedData(Builder builder) {
		super.defineSynchedData(builder);
		builder.define(SHOOTING_STATE_ID, false);
	}

	@Override
	public AnimatableInstanceCache getAnimatableInstanceCache() {
		return this.geoCache;
	}

	class GifterRangedAttackGoal extends RangedAttackGoal {
		public GifterRangedAttackGoal(double speedModifier, int attackInterval, float attackRadius) {
			super(Gifter.this, speedModifier, attackInterval, attackRadius);
		}

		@Override
		public void tick() {
			double targetDistSqr = this.mob.distanceToSqr(this.target.getX(), this.target.getY(), this.target.getZ());
			boolean hasLineOfSight = this.mob.getSensing().hasLineOfSight(this.target);
			if (hasLineOfSight) {
				this.seeTime++;
			} else {
				this.seeTime = 0;
			}

			if (!(targetDistSqr > this.attackRadiusSqr) && this.seeTime >= 5 && this.stopWhenInRange()) {
				this.mob.getNavigation().stop();

				// Start shooting animation if not already active
				Gifter.this.startShooting();
			} else {
				this.mob.getNavigation().moveTo(this.target, this.speedModifier);

				// Stop shooting animation if active
				Gifter.this.stopShooting();
				resetAttackTime(targetDistSqr);
			}

			this.mob.getLookControl().setLookAt(this.target, 30.0F, 30.0F);
			if (--this.attackTime == 0) {
				if (!hasLineOfSight) {
					return;
				}

				float dist = (float) Math.sqrt(targetDistSqr) / this.attackRadius;
				float power = Math.clamp(dist, 0.1F, 1.0F);
				this.rangedAttackMob.performRangedAttack(this.target, power);
				this.attackTime = Mth
						.floor(dist * (this.attackIntervalMax.getAsInt() - this.attackIntervalMin.getAsInt())
								+ this.attackIntervalMin.getAsInt());
			} else if (this.attackTime < 0) {
				resetAttackTime(targetDistSqr);
			}
		}

		@Override
		public void stop() {
			super.stop();
			// Stop shooting animation if active
			Gifter.this.stopShooting();
		}

		private void resetAttackTime(double targetDistSqr) {
			this.attackTime = Mth.floor(Mth.lerp(Math.sqrt(targetDistSqr) / this.attackRadius,
					this.attackIntervalMin.getAsInt(), this.attackIntervalMax.getAsInt()));
		}
	}
}
