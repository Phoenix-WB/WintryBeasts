package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistry {
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(WintryBeasts.MODID);

	public static final DeferredItem<Item> CANDYCANE = ITEMS.registerItem("candycane", Item::new);

	public static final DeferredItem<Item> JELLY = ITEMS.registerItem("jelly", Item::new);
}
