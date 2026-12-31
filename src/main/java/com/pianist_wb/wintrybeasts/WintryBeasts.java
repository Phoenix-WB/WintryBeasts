package com.pianist_wb.wintrybeasts;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import com.pianist_wb.wintrybeasts.registry.BlockRegistry;
import com.pianist_wb.wintrybeasts.registry.DataComponentRegistry;
import com.pianist_wb.wintrybeasts.registry.EntityTypeRegistry;
import com.pianist_wb.wintrybeasts.registry.ItemRegistry;
import com.pianist_wb.wintrybeasts.registry.ParticleTypeRegistry;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(WintryBeasts.MODID)
public class WintryBeasts {
    public static final String MODID = "wintrybeasts";
    public static final Logger LOGGER = LogUtils.getLogger();

    public WintryBeasts(IEventBus modEventBus, ModContainer modContainer) {
    	ItemRegistry.ITEMS.register(modEventBus);
    	BlockRegistry.BLOCKS.register(modEventBus);
    	EntityTypeRegistry.ENTITY_TYPES.register(modEventBus);
    	DataComponentRegistry.DATA_COMPONENTS.register(modEventBus);
    	ParticleTypeRegistry.PARTICLE_TYPES.register(modEventBus);
    }
}
