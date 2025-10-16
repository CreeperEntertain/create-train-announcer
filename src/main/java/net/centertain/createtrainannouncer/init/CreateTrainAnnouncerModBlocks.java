
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.centertain.createtrainannouncer.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.centertain.createtrainannouncer.block.TrainAnnouncerBlock;
import net.centertain.createtrainannouncer.CreateTrainAnnouncerMod;

public class CreateTrainAnnouncerModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, CreateTrainAnnouncerMod.MODID);
	public static RegistryObject<Block> TRAIN_ANNOUNCER;

	public static void init() {
		init1();
	}

	public static void init1() {
		TRAIN_ANNOUNCER = REGISTRY.register("train_announcer", () -> new TrainAnnouncerBlock());
	}
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
