package com.pianist_wb.wintrybeasts.datacomponent;

import com.mojang.serialization.Codec;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;

public record GiftContent(ItemStackTemplate giftItem) {
	public static final GiftContent EMPTY = new GiftContent(null);
	
	public static final Codec<GiftContent> CODEC = ItemStackTemplate.CODEC.xmap(GiftContent::new,
			GiftContent::giftItem);
	public static final StreamCodec<RegistryFriendlyByteBuf, GiftContent> STREAM_CODEC = ItemStackTemplate.STREAM_CODEC
			.map(GiftContent::new, GiftContent::giftItem);
	
	public ItemStack getItem() {
		if(this.isEmpty()) {
			return ItemStack.EMPTY;
		}
		
		return giftItem.create();
	}
	
	public boolean isEmpty() {
		return giftItem == null;
	}
}