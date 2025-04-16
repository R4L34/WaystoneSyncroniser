package com.r4l.waystone_tweaks.events;

import java.lang.reflect.Field;

import com.r4l.waystone_tweaks.network.PacketHandler;
import com.r4l.waystone_tweaks.network.message.RemoveWaystoneMessage;

import net.blay09.mods.waystones.client.gui.GuiButtonRemoveWaystone;
import net.blay09.mods.waystones.client.gui.GuiWaystoneList;
import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class DeleteButtonFix {
	@SubscribeEvent
    public void onActionPerformed(GuiScreenEvent.ActionPerformedEvent.Pre event) throws IllegalArgumentException, IllegalAccessException {
		
		if (event.getButton() instanceof GuiButtonRemoveWaystone) {
			 GuiButtonRemoveWaystone button = (GuiButtonRemoveWaystone) event.getButton();
			 GuiWaystoneList gui = (GuiWaystoneList) event.getGui();
			 
			 WaystoneEntry[] entries = null;
			 WaystoneEntry[] new_entries = null;
			 Field[] gui_fields = gui.getClass().getDeclaredFields();
			 
			 for(Field field : gui_fields) {
	    			
	    			if (field.getName().equals("entries")) {
	    				field.setAccessible(true);
	    				
	    				entries = (WaystoneEntry[]) field.get(gui);
	    				new_entries = new WaystoneEntry[entries.length - 1];
	    				int count = 0;
	    				for (int i = 0; i < entries.length; i++) {
	    					if (!button.getWaystone().equals(entries[i])) {
	    						new_entries[i - count] = entries[i];
	    					} else {
	    						count ++;
	    					}
	    					
	    				}
	    				field.set(gui, new_entries);
	    				
	    			}
			 }	
			 PacketHandler.channel.sendToServer(new RemoveWaystoneMessage.ClientToServer(button.getWaystone()));
			 gui.updateList();
			 event.setCanceled(true);
		 }
	}
}
