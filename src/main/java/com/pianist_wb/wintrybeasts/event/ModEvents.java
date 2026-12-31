package com.pianist_wb.wintrybeasts.event;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.entity.monster.Candyman;
import com.pianist_wb.wintrybeasts.entity.monster.Gifter;
import com.pianist_wb.wintrybeasts.registry.DataComponentRegistry;
import com.pianist_wb.wintrybeasts.registry.EntityTypeRegistry;

import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.tooltip.TooltipAppender;
import net.neoforged.neoforge.common.tooltip.TooltipLocation;
import net.neoforged.neoforge.event.RegisterTooltipAppendersEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;

@EventBusSubscriber(modid = WintryBeasts.MODID)
public class ModEvents {
	@SubscribeEvent
	public static void onCreateEntityAttributes(EntityAttributeCreationEvent event) {
		event.put(EntityTypeRegistry.GIFTER.get(), Gifter.createAttributes().build());
		event.put(EntityTypeRegistry.CANDYMAN.get(), Candyman.createAttributes().build());
		event.put(EntityTypeRegistry.JELLY.get(), Monster.createMonsterAttributes().build());
	}

	@SubscribeEvent
	public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
		WintryBeasts.LOGGER.info("REGISTERING SPAWNS");

		event.register(EntityTypeRegistry.GIFTER.get(), SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, level, spawnReason, pos, random) -> {
					return Monster.checkMonsterSpawnRules(entityType, level, spawnReason, pos, random)
							&& !level.getBiome(pos).is(Tags.Biomes.NO_DEFAULT_MONSTERS);
				}, RegisterSpawnPlacementsEvent.Operation.OR);

		event.register(EntityTypeRegistry.CANDYMAN.get(), SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, level, spawnReason, pos, random) -> {
					return Monster.checkMonsterSpawnRules(entityType, level, spawnReason, pos, random)
							&& !level.getBiome(pos).is(Tags.Biomes.NO_DEFAULT_MONSTERS);
				}, RegisterSpawnPlacementsEvent.Operation.OR);

		event.register(EntityTypeRegistry.JELLY.get(), SpawnPlacementTypes.ON_GROUND,
				Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, (entityType, level, spawnReason, pos, random) -> {
					return Monster.checkMonsterSpawnRules(entityType, level, spawnReason, pos, random)
							&& !level.getBiome(pos).is(Tags.Biomes.NO_DEFAULT_MONSTERS);
				}, RegisterSpawnPlacementsEvent.Operation.OR);
	}

	@SubscribeEvent
	public static void onRegisterTooltipAppenders(RegisterTooltipAppendersEvent event) {
		event.registerAppender(TooltipLocation.HEAD,
				TooltipAppender.createComponentAppender(DataComponentRegistry.GIFT_INFO.get()));
	}
}
