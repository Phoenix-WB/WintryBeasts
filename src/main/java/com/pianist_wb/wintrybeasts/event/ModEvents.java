package com.pianist_wb.wintrybeasts.event;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.entity.monster.Gifter;
import com.pianist_wb.wintrybeasts.registry.EntityTypeRegistry;

import net.minecraft.world.entity.monster.Monster;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = WintryBeasts.MODID)
public class ModEvents {
	@SubscribeEvent
	public static void onCreateEntityAttributes(EntityAttributeCreationEvent event) {
		event.put(EntityTypeRegistry.GIFTER.get(), Gifter.createAttributes().build());
		event.put(EntityTypeRegistry.CANDYMAN.get(), Monster.createMonsterAttributes().build());
		event.put(EntityTypeRegistry.JELLY.get(), Monster.createMonsterAttributes().build());
	}
}
