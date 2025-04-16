package com.r4l.waystone_tweaks.network.message;

import java.util.ArrayList;

import com.r4l.waystone_tweaks.AddType;
import com.r4l.waystone_tweaks.WorldWaystones;
import com.r4l.waystone_tweaks.network.PacketHandler;
import com.r4l.waystone_tweaks.reference.Functions;

import io.netty.buffer.ByteBuf;
import net.blay09.mods.waystones.GlobalWaystones;
import net.blay09.mods.waystones.WaystoneManager;
import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class AddWaystoneMessage {
	
	public static class ClientToServer implements IMessage{

		
		private WaystoneEntry entry;
		private AddType addType;
		
		
		public ClientToServer () {}
		
		public ClientToServer (WaystoneEntry entry, AddType addType) {
			this.entry = entry;
			this.addType = addType;
		}
		
		@Override
		public void fromBytes(ByteBuf buf) {
			entry = WaystoneEntry.read(buf);
			addType = AddType.valueOf(ByteBufUtils.readUTF8String(buf));
			
		}

		@Override
		public void toBytes(ByteBuf buf) {
			entry.write(buf);
			ByteBufUtils.writeUTF8String(buf, addType.name());
			
		}
		
		public WaystoneEntry getWaystone () {
			return this.entry;
		}
		
		public AddType getAddType () {
			return this.addType;
		}
		
		
		public static class Handler implements IMessageHandler<ClientToServer, IMessage> {
			 @Override
			    public IMessage onMessage(ClientToServer message, MessageContext ctx) {
			    	EntityPlayerMP serverPlayer = ctx.getServerHandler().player;
			    	//
			    	
			    	PacketHandler.getThreadListener(ctx).addScheduledTask(() -> {
			    		if(message.getAddType() == AddType.TO_WORLD) {
				    		World world = serverPlayer.world;
					    	WorldWaystones worldWaystones = WorldWaystones.getSaveData(world);

					    		GlobalWaystones globalWaystones = GlobalWaystones.get(world);
					    		//Checks if waystone is not Global
					    		if (!Functions.findGlobalWaystone(new ArrayList<>(globalWaystones.getGlobalWaystones()), message.getWaystone())) {
					    			// To avoid adding entry that already exists
					    			if (!worldWaystones.getWaystoneList().contains(message.getWaystone())) { 
					    				//Adds waystone to the world savefile
					    				worldWaystones.add(message.getWaystone());
					    				//Syncronising to the client
					    				PacketHandler.channel.sendToAll(new WorldWaystonesMessage.ServerToClient(worldWaystones.getWaystoneList()));
					    			}

					    		}
			    		} else if(message.getAddType() == AddType.TO_PLAYER) {
			    			WaystoneManager.addPlayerWaystone(serverPlayer, message.getWaystone());
				    		WaystoneManager.sendPlayerWaystones(serverPlayer);
			    		}
			    	});
					return null;
			 }
		}
		
	}		

}

