package com.r4l.waystone_tweaks.proxy;

import com.r4l.waystone_tweaks.events.DeleteButtonFix;
import com.r4l.waystone_tweaks.events.GuiHandler;
import com.r4l.waystone_tweaks.events.SyncHandler;
import com.r4l.waystone_tweaks.events.WaystoneActivated;
import com.r4l.waystone_tweaks.events.WaystoneHandler;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.common.MinecraftForge;

public class CommonProxy {

	public void subscribeHandler() {
		if (!Loader.isModLoaded("waystone_organiser")) {
			MinecraftForge.EVENT_BUS.register(new DeleteButtonFix());
		}
		MinecraftForge.EVENT_BUS.register(new GuiHandler());
		MinecraftForge.EVENT_BUS.register(new SyncHandler());
		MinecraftForge.EVENT_BUS.register(WaystoneActivated.class);
		MinecraftForge.EVENT_BUS.register(new WaystoneHandler());
	}
	
}
