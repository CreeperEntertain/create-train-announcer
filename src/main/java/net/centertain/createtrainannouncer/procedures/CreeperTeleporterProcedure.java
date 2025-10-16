package net.centertain.createtrainannouncer.procedures;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.event.entity.living.LivingEvent;

import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

import javax.annotation.Nullable;

@Mod.EventBusSubscriber
public class CreeperTeleporterProcedure {
	@SubscribeEvent
	public static void onEntityTick(LivingEvent.LivingTickEvent event) {
		execute(event, event.getEntity());
	}

	public static void execute(Entity entity) {
		execute(null, entity);
	}

	private static void execute(@Nullable Event event, Entity entity) {
		if (entity == null)
			return;
		if (entity instanceof Creeper) {
			{
				Entity _ent = entity;
				_ent.teleportTo(69, 69, 69);
				if (_ent instanceof ServerPlayer _serverPlayer)
					_serverPlayer.connection.teleport(69, 69, 69, _ent.getYRot(), _ent.getXRot());
			}
		}
	}
}
