package com.r4l.waystone_tweaks.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

import com.r4l.waystone_tweaks.AddType;
import com.r4l.waystone_tweaks.network.PacketHandler;
import com.r4l.waystone_tweaks.network.message.AddWaystoneMessage;

import net.blay09.mods.waystones.util.WaystoneActivatedEvent;
import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.Optional;

public class WaystoneActivated {
	@SubscribeEvent
    @SideOnly(Side.CLIENT)
    @Optional.Method(modid = "waystones")
    public static void onWaystoneActivated(WaystoneActivatedEvent event) {

    	String name = event.getWaystoneName();
		BlockPos pos = event.getPos();
		int dim_id = event.getDimension();
		
		WaystoneEntry entry = new WaystoneEntry(name, dim_id, pos, false);
		
		PacketHandler.channel.sendToServer(new AddWaystoneMessage.ClientToServer(entry, AddType.TO_WORLD));

    }

}
