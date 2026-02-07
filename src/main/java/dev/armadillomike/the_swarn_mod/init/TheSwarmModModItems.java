/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.armadillomike.the_swarn_mod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredHolder;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import dev.armadillomike.the_swarn_mod.TheSwarmModMod;

public class TheSwarmModModItems {
	public static final DeferredRegister.Items REGISTRY = DeferredRegister.createItems(TheSwarmModMod.MODID);
	public static final DeferredItem<Item> CREEP;
	public static final DeferredItem<Item> CREEP_TUMOR;
	static {
		CREEP = block(TheSwarmModModBlocks.CREEP);
		CREEP_TUMOR = block(TheSwarmModModBlocks.CREEP_TUMOR);
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block) {
		return block(block, new Item.Properties());
	}

	private static DeferredItem<Item> block(DeferredHolder<Block, Block> block, Item.Properties properties) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), properties));
	}
}