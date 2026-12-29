package com.pianist_wb.wintrybeasts.registry;

import com.pianist_wb.wintrybeasts.WintryBeasts;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class BlockRegistry {
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(WintryBeasts.MODID);

	public static final DeferredBlock<Block> CANDYCANE_BLOCK = BLOCKS.registerBlock("candycane_block",
			properties -> new RotatedPillarBlock(properties.mapColor(MapColor.SNOW).instrument(NoteBlockInstrument.XYLOPHONE)
					.requiresCorrectToolForDrops().strength(1.5F).sound(BlockSoundSets.BONE_BLOCK)));
}
