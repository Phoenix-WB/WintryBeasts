package com.pianist_wb.wintrybeasts.item;

import com.pianist_wb.wintrybeasts.datacomponent.GiftContent;
import com.pianist_wb.wintrybeasts.registry.DataComponentRegistry;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class GiftItem extends Item {
	public GiftItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult use(Level level, Player player, InteractionHand hand) {
		ItemStack stack = player.getItemInHand(hand);
		ItemStack storedItem = stack.getOrDefault(DataComponentRegistry.GIFT_CONTENT, GiftContent.EMPTY).getItem();

		player.setItemInHand(hand, storedItem); // Open gift

		if (!player.isSilent()) {
			player.playSound(SoundEvents.VILLAGER_WORK_CARTOGRAPHER, 1.0F, 0.9F);
		}

		return InteractionResult.SUCCESS;
	}

	@Override
	public boolean canFitInsideContainerItems(ItemStack stack) {
		ItemStack storedItem = stack.getOrDefault(DataComponentRegistry.GIFT_CONTENT, GiftContent.EMPTY).getItem();
		return storedItem.canFitInsideContainerItems();
	}
}
