package com.pianist_wb.wintrybeasts.item;

import com.pianist_wb.wintrybeasts.datacomponent.GiftInfo;
import com.pianist_wb.wintrybeasts.datacomponent.GiftContent;
import com.pianist_wb.wintrybeasts.registry.DataComponentRegistry;
import com.pianist_wb.wintrybeasts.registry.ItemRegistry;
import com.pianist_wb.wintrybeasts.tag.WintryItemTags;

import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;

public class GiftWrappingItem extends Item {
	public static final GiftInfo GIFT_WRAPPING_INFO = new GiftInfo(
			Component.translatable("tooltip.wintrybeasts.gift_wrapping_lore").withStyle(ChatFormatting.GRAY));

	public GiftWrappingItem(Properties properties) {
		super(properties);
	}

	@Override
	public boolean overrideStackedOnOther(ItemStack self, Slot slot, ClickAction clickAction, Player player) {
		ItemStack other = slot.getItem();

		if (!(other.isEmpty() || other.is(WintryItemTags.UNWRAPPABLE))) {
			ItemStack gift = ItemRegistry.GIFT.toStack();
			DataComponentPatch components = DataComponentPatch.builder()
					.set(DataComponentRegistry.GIFT_INFO.get(),
							new GiftInfo(Component.translatable("tooltip.wintrybeasts.gift", player.getDisplayName())
									.withStyle(ChatFormatting.GRAY)))
					.set(DataComponentRegistry.GIFT_CONTENT.get(), new GiftContent(ItemStackTemplate.fromStack(other)))
					.build();
			gift.applyComponents(components);
			slot.set(gift);

			self.shrink(1);
			player.playSound(SoundEvents.BUNDLE_DROP_CONTENTS);
			return true;
		}

		return false;
	}
}
