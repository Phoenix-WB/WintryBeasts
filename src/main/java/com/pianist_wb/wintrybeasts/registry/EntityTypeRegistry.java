package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.entity.monster.Candyman;
import com.pianist_wb.wintrybeasts.entity.monster.Gifter;
import com.pianist_wb.wintrybeasts.entity.monster.Jelly;
import com.pianist_wb.wintrybeasts.entity.projectile.ArcingFireworkEntity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EntityTypeRegistry {
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE,
			WintryBeasts.MODID);

	public static final DeferredHolder<EntityType<?>, EntityType<ArcingFireworkEntity>> ARCING_FIREWORK = ENTITY_TYPES
			.register("arcing_firework",
					() -> EntityType.Builder.<ArcingFireworkEntity>of(ArcingFireworkEntity::new, MobCategory.MISC)
							.noLootTable().sized(0.25F, 0.25F).clientTrackingRange(4).updateInterval(10)
							.build(ResourceKey.create(Registries.ENTITY_TYPE,
									Identifier.fromNamespaceAndPath(WintryBeasts.MODID, "arcing_firework"))));

	public static final DeferredHolder<EntityType<?>, EntityType<Gifter>> GIFTER = ENTITY_TYPES.register("gifter",
			() -> EntityType.Builder.<Gifter>of(Gifter::new, MobCategory.MONSTER).sized(1.1F, 1.1F).eyeHeight(0.8F)
					.notInPeaceful().clientTrackingRange(8).build(ResourceKey.create(Registries.ENTITY_TYPE,
							Identifier.fromNamespaceAndPath(WintryBeasts.MODID, "gifter"))));

	public static final DeferredHolder<EntityType<?>, EntityType<Candyman>> CANDYMAN = ENTITY_TYPES.register("candyman",
			() -> EntityType.Builder.<Candyman>of(Candyman::new, MobCategory.MONSTER)
					.sized(Candyman.SCALE * 0.9F, Candyman.SCALE * 5.1F).eyeHeight(Candyman.SCALE * 4.1F)
					.notInPeaceful().clientTrackingRange(8).build(ResourceKey.create(Registries.ENTITY_TYPE,
							Identifier.fromNamespaceAndPath(WintryBeasts.MODID, "candyman"))));

	public static final DeferredHolder<EntityType<?>, EntityType<Jelly>> JELLY = ENTITY_TYPES.register("jelly",
			() -> EntityType.Builder.<Jelly>of(Jelly::new, MobCategory.MONSTER).sized(0.52F, 0.52F).eyeHeight(0.325F)
					.spawnDimensionsScale(4.0F).notInPeaceful().clientTrackingRange(10).build(ResourceKey.create(
							Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(WintryBeasts.MODID, "jelly"))));
}
