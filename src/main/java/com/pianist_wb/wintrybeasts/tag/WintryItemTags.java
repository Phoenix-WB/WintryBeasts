package com.pianist_wb.wintrybeasts.tag;

import com.pianist_wb.wintrybeasts.WintryBeasts;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class WintryItemTags {
	public static final TagKey<Item> UNWRAPPABLE = bind("unwrappable");

	private WintryItemTags() {
	}

	private static TagKey<Item> bind(String name) {
		return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(WintryBeasts.MODID, name));
	}
}
