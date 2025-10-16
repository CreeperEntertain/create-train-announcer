
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.centertain.createtrainannouncer.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.resources.ResourceLocation;

import net.centertain.createtrainannouncer.CreateTrainAnnouncerMod;

public class CreateTrainAnnouncerModSounds {
	public static final DeferredRegister<SoundEvent> REGISTRY = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, CreateTrainAnnouncerMod.MODID);
	public static final RegistryObject<SoundEvent> BLOCK_TRAIN_ANNOUNCER_ANNOUNCE = REGISTRY.register("block.train_announcer.announce",
			() -> SoundEvent.createVariableRangeEvent(new ResourceLocation("create_train_announcer", "block.train_announcer.announce")));
}
