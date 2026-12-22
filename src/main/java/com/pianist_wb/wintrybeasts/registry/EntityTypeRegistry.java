package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EntityTypeRegistry {
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, WintryBeasts.MODID);
}
