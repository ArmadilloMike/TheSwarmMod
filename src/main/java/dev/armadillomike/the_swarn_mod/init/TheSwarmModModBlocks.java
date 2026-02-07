/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package dev.armadillomike.the_swarn_mod.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import dev.armadillomike.the_swarn_mod.block.CreepTumorBlock;
import dev.armadillomike.the_swarn_mod.block.CreepBlock;
import dev.armadillomike.the_swarn_mod.TheSwarmModMod;

public class TheSwarmModModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(TheSwarmModMod.MODID);
	public static final DeferredBlock<Block> CREEP;
	public static final DeferredBlock<Block> CREEP_TUMOR;
	static {
		CREEP = REGISTRY.register("creep", CreepBlock::new);
		CREEP_TUMOR = REGISTRY.register("creep_tumor", CreepTumorBlock::new);
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}