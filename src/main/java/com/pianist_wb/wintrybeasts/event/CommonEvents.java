package com.pianist_wb.wintrybeasts.event;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.registry.ItemRegistry;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@EventBusSubscriber(modid = WintryBeasts.MODID)
public class CommonEvents {
	@SubscribeEvent
	public static void registerCreativeTabContent(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey().equals(CreativeModeTabs.FOOD_AND_DRINKS)) {
			event.accept(ItemRegistry.CANDYCANE);
			event.accept(ItemRegistry.JELLY);
		} else if (event.getTabKey().equals(CreativeModeTabs.TOOLS_AND_UTILITIES)) {
			event.accept(ItemRegistry.GIFT_WRAPPING);
		} else if (event.getTabKey().equals(CreativeModeTabs.BUILDING_BLOCKS)) {
			event.accept(ItemRegistry.CANDYCANE_BLOCK);
		} else if (event.getTabKey().equals(CreativeModeTabs.SPAWN_EGGS)) {
			event.accept(ItemRegistry.GIFTER_SPAWN_EGG);
			event.accept(ItemRegistry.CANDYMAN_SPAWN_EGG);
			event.accept(ItemRegistry.JELLY_SPAWN_EGG);
		}
	}
}
