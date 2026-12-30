package com.pianist_wb.wintrybeasts.datacomponent;

import java.util.function.Consumer;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item.TooltipContext;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;

public record GiftAuthor(Component authorName) implements TooltipProvider {
	public static final GiftAuthor NONE = new GiftAuthor(Component.empty());

	public static final Codec<GiftAuthor> CODEC = RecordCodecBuilder.create(instance -> instance
			.group(ComponentSerialization.CODEC.fieldOf("authorName").forGetter(GiftAuthor::authorName))
			.apply(instance, GiftAuthor::new));

	public static final StreamCodec<RegistryFriendlyByteBuf, GiftAuthor> STREAM_CODEC = StreamCodec
			.composite(ComponentSerialization.STREAM_CODEC, GiftAuthor::authorName, GiftAuthor::new);

	@Override
	public void addToTooltip(TooltipContext context, Consumer<Component> consumer, TooltipFlag flag,
			DataComponentGetter components) {
		consumer.accept(Component.translatable("tooltip.wintrybeasts.gift", authorName).withStyle(ChatFormatting.GRAY));
	}
}
