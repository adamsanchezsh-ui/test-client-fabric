package com.example.testclient.modules;

import net.minecraft.block.Blocks;

import java.util.Set;

/** Highlights storage blocks (chests, barrels, shulker boxes, hoppers, furnaces) in render distance. */
public class StorageEspModule extends BlockEspModule {
	public StorageEspModule() {
		super("StorageESP", Set.of(
				Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.ENDER_CHEST, Blocks.BARREL,
				Blocks.HOPPER, Blocks.DISPENSER, Blocks.DROPPER,
				Blocks.FURNACE, Blocks.BLAST_FURNACE, Blocks.SMOKER,
				Blocks.SHULKER_BOX, Blocks.WHITE_SHULKER_BOX, Blocks.ORANGE_SHULKER_BOX, Blocks.MAGENTA_SHULKER_BOX,
				Blocks.LIGHT_BLUE_SHULKER_BOX, Blocks.YELLOW_SHULKER_BOX, Blocks.LIME_SHULKER_BOX, Blocks.PINK_SHULKER_BOX,
				Blocks.GRAY_SHULKER_BOX, Blocks.LIGHT_GRAY_SHULKER_BOX, Blocks.CYAN_SHULKER_BOX, Blocks.PURPLE_SHULKER_BOX,
				Blocks.BLUE_SHULKER_BOX, Blocks.BROWN_SHULKER_BOX, Blocks.GREEN_SHULKER_BOX, Blocks.RED_SHULKER_BOX,
				Blocks.BLACK_SHULKER_BOX),
				new float[]{1.0f, 0.6f, 0.1f, 1.0f});
	}
}
