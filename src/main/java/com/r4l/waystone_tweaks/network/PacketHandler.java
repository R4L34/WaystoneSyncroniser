package com.r4l.waystone_tweaks.network;

import com.r4l.waystone_tweaks.network.message.AddWaystoneMessage;
import com.r4l.waystone_tweaks.network.message.RemoveWaystoneMessage;
import com.r4l.waystone_tweaks.network.message.WorldWaystonesMessage;
import com.r4l.waystone_tweaks.reference.Reference;

import net.minecraft.client.Minecraft;
import net.minecraft.util.IThreadListener;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class PacketHandler {
public static SimpleNetworkWrapper channel = NetworkRegistry.INSTANCE.newSimpleChannel(Reference.MODID);
	
	public static void init() {
		int index = 0;
		//Syncronising WorldSavedData
		channel.registerMessage(WorldWaystonesMessage.ClientToServer.Handler.class, WorldWaystonesMessage.ClientToServer.class, index++, Side.SERVER);
		channel.registerMessage(WorldWaystonesMessage.ServerToClient.Handler.class, WorldWaystonesMessage.ServerToClient.class, index++, Side.CLIENT);
		
		//Add | Remove Waystones
		channel.registerMessage(AddWaystoneMessage.ClientToServer.Handler.class, AddWaystoneMessage.ClientToServer.class, index++, Side.SERVER);
		channel.registerMessage(RemoveWaystoneMessage.ClientToServer.Handler.class, RemoveWaystoneMessage.ClientToServer.class, index++, Side.SERVER);
	}
	
	public static IThreadListener getThreadListener(MessageContext ctx) {
		return ctx.side == Side.SERVER ? (WorldServer) ctx.getServerHandler().player.world : getClientThreadListener();
	}

	@SideOnly(Side.CLIENT)
	public static IThreadListener getClientThreadListener() {
		return Minecraft.getMinecraft();
	}
}