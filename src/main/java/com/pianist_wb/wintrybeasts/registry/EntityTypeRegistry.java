package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;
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
}
