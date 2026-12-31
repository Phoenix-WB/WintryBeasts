package com.pianist_wb.wintrybeasts.datacomponent;

import java.util.function.Consumer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

public record GiftInfo(Component authorName) implements TooltipProvider {
	public static final GiftInfo NONE = new GiftInfo(Component.empty());

	public static final Codec<GiftInfo> CODEC = RecordCodecBuilder.create(instance -> instance
			.group(ComponentSerialization.CODEC.fieldOf("authorName").forGetter(GiftInfo::authorName))
			.apply(instance, GiftInfo::new));

	public static final StreamCodec<RegistryFriendlyByteBuf, GiftInfo> STREAM_CODEC = StreamCodec
			.composite(ComponentSerialization.STREAM_CODEC, GiftInfo::authorName, GiftInfo::new);

	@Override
	public void addToTooltip(TooltipContext context, Consumer<Component> consumer, TooltipFlag flag,
			DataComponentGetter components) {
		consumer.accept(authorName);
	}
}
