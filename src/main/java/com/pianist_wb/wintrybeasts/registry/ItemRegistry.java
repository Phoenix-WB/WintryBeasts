package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.datacomponent.GiftInfo;
import com.pianist_wb.wintrybeasts.datacomponent.GiftContent;
import com.pianist_wb.wintrybeasts.item.GiftItem;
import com.pianist_wb.wintrybeasts.item.GiftWrappingItem;
import com.pianist_wb.wintrybeasts.item.WintryConsumables;
import com.pianist_wb.wintrybeasts.item.WintryFoods;

import net.minecraft.world.food.Foods;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistry {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WintryBeasts.MODID);

	// Normal Items
	public static final DeferredItem<Item> CANDYCANE = ITEMS.registerItem("candycane",
			properties -> new Item(properties.food(WintryFoods.CANDYCANE, WintryConsumables.CANDYCANE)));

	public static final DeferredItem<Item> JELLY = ITEMS.registerItem("jelly",
			properties -> new Item(properties.food(Foods.APPLE, WintryConsumables.JELLY)));

	public static final DeferredItem<GiftWrappingItem> GIFT_WRAPPING = ITEMS.registerItem("gift_wrapping",
			properties -> new GiftWrappingItem(
					properties.component(DataComponentRegistry.GIFT_INFO, GiftWrappingItem.GIFT_WRAPPING_INFO)));

	public static final DeferredItem<GiftItem> GIFT = ITEMS.registerItem("gift",
			properties -> new GiftItem(
					properties.stacksTo(1).component(DataComponentRegistry.GIFT_INFO, GiftInfo.NONE)
							.component(DataComponentRegistry.GIFT_CONTENT, GiftContent.EMPTY)));

	// Block Items
	public static final DeferredItem<BlockItem> CANDYCANE_BLOCK = ITEMS
			.registerSimpleBlockItem(BlockRegistry.CANDYCANE_BLOCK);

	// Spawn Eggs
	public static final DeferredItem<SpawnEggItem> GIFTER_SPAWN_EGG = ITEMS.registerItem("gifter_spawn_egg",
			properties -> new SpawnEggItem(properties.spawns(EntityTypeRegistry.GIFTER.get())));

	public static final DeferredItem<SpawnEggItem> CANDYMAN_SPAWN_EGG = ITEMS.registerItem("candyman_spawn_egg",
			properties -> new SpawnEggItem(properties.spawns(EntityTypeRegistry.CANDYMAN.get())));

	public static final DeferredItem<SpawnEggItem> JELLY_SPAWN_EGG = ITEMS.registerItem("jelly_spawn_egg",
			properties -> new SpawnEggItem(properties.spawns(EntityTypeRegistry.JELLY.get())));
}
