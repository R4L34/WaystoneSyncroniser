package com.r4l.waystone_tweaks.events;

import com.r4l.waystone_tweaks.WorldWaystones;
import com.r4l.waystone_tweaks.network.PacketHandler;
import com.r4l.waystone_tweaks.network.message.WorldWaystonesMessage;

import net.blay09.mods.waystones.PlayerWaystoneData;
import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;

public class SyncHandler {
			//Syncing Waystones to Client
			@SubscribeEvent
			 public void EntityJoinWorldEvent(EntityJoinWorldEvent event) {
				 	Entity entity = event.getEntity();
			        if (entity.world.isRemote || !(entity instanceof EntityPlayerMP)) return;
			        EntityPlayer player = (EntityPlayer) entity;
			        WorldWaystones world_waystones = WorldWaystones.getSaveData(player.world);
			        
			        //Send to client
			        PacketHandler.channel.sendTo(new WorldWaystonesMessage.ServerToClient(world_waystones.getWaystoneList()), (EntityPlayerMP) player);
			}
}
