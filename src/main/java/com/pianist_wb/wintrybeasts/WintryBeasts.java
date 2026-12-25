package com.pianist_wb.wintrybeasts;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.pianist_wb.wintrybeasts.registry.EntityTypeRegistry;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(WintryBeasts.MODID)
public class WintryBeasts {
    public static final String MODID = "wintrybeasts";
    public static final Logger LOGGER = LogUtils.getLogger();

    public WintryBeasts(IEventBus modEventBus, ModContainer modContainer) {
    	EntityTypeRegistry.ENTITY_TYPES.register(modEventBus);
    }
}
