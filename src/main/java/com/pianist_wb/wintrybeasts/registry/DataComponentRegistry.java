package com.pianist_wb.wintrybeasts.registry;

import java.util.function.Supplier;

import com.pianist_wb.wintrybeasts.WintryBeasts;
import com.pianist_wb.wintrybeasts.datacomponent.GiftInfo;
import com.pianist_wb.wintrybeasts.datacomponent.GiftContent;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.neoforged.neoforge.registries.DeferredRegister;

public class DataComponentRegistry {
	public static final DeferredRegister.DataComponents DATA_COMPONENTS = DeferredRegister
			.createDataComponents(Registries.DATA_COMPONENT_TYPE, WintryBeasts.MODID);

	public static final Supplier<DataComponentType<GiftInfo>> GIFT_INFO = DATA_COMPONENTS.registerComponentType(
			"gift_info", b -> b.persistent(GiftInfo.CODEC).networkSynchronized(GiftInfo.STREAM_CODEC));

	public static final Supplier<DataComponentType<GiftContent>> GIFT_CONTENT = DATA_COMPONENTS.registerComponentType(
			"gift_content", b -> b.persistent(GiftContent.CODEC).networkSynchronized(GiftContent.STREAM_CODEC));
}
