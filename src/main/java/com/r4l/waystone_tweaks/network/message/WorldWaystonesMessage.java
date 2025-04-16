package com.r4l.waystone_tweaks.network.message;

import java.util.ArrayList;
import java.util.List;

import com.r4l.waystone_tweaks.WorldWaystones;
import com.r4l.waystone_tweaks.network.PacketHandler;

import io.netty.buffer.ByteBuf;
import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class WorldWaystonesMessage {
public static class ClientToServer implements IMessage{
		
		private List<WaystoneEntry> entries;
		private int entry_count;
		
		public ClientToServer () {}
		
		public ClientToServer (List<WaystoneEntry> entries) {
			this.entries = entries;
			this.entry_count = entries.size();
		}

		@Override
		public void fromBytes(ByteBuf buf) {
			entries = new ArrayList<>();
			entry_count = buf.readInt();
			
			for(int i = 0; i < entry_count; i++) {
				entries.add(WaystoneEntry.read(buf));
			}
		}

		@Override
		public void toBytes(ByteBuf buf) {
			buf.writeInt(entry_count);
			for (WaystoneEntry entry : entries) {
				entry.write(buf);
			}
		}

		public List<WaystoneEntry> getEntries() {
			return entries;
		}
		
		public static class Handler implements IMessageHandler<ClientToServer, IMessage> {

		    @Override
		    public IMessage onMessage(ClientToServer message, MessageContext ctx) {
		    	EntityPlayerMP serverPlayer = ctx.getServerHandler().player;
		    	//
		    	PacketHandler.getThreadListener(ctx).addScheduledTask(() -> {
		    		World world = serverPlayer.world;    	
			    	WorldWaystones worldWaystones = WorldWaystones.getSaveData(world);
		    		worldWaystones.setWaystones(message.getEntries());
		    		
		    		PacketHandler.channel.sendToAll(new WorldWaystonesMessage.ServerToClient(message.getEntries()));
				});
				return null;

		    }
		}
	}
	
	
	
	
	
	public static class ServerToClient implements IMessage{
		private List<WaystoneEntry> entries;
		private int entry_count;
		
		public ServerToClient () {}
		
		public ServerToClient (List<WaystoneEntry> entries) {
			this.entries = entries;
			this.entry_count = entries.size();
		}

		@Override
		public void fromBytes(ByteBuf buf) {
			entries = new ArrayList<>();
			entry_count = buf.readInt();
			
			for(int i = 0; i < entry_count; i++) {
				entries.add(WaystoneEntry.read(buf));
			}
		}

		@Override
		public void toBytes(ByteBuf buf) {
			buf.writeInt(entry_count);
			for (WaystoneEntry entry : entries) {
				entry.write(buf);
			}
		}

		public List<WaystoneEntry> getEntries() {
			return entries;
		}
		
		
		public static class Handler implements IMessageHandler<ServerToClient, IMessage> {

		    @Override
		    public IMessage onMessage(ServerToClient message, MessageContext ctx) {
		    	Minecraft mc = Minecraft.getMinecraft();
		    	//
		    	PacketHandler.getThreadListener(ctx).addScheduledTask(() -> {
		    		World world = mc.player.world;
			    	WorldWaystones worldWaystones = WorldWaystones.getSaveData(world);
		    		worldWaystones.setWaystones(message.getEntries());
				});
				return null;
		    }
		}

		
		
	}
	
	
}

