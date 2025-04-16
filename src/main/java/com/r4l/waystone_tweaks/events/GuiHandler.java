package com.r4l.waystone_tweaks.events;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.r4l.waystone_tweaks.WorldWaystones;
import com.r4l.waystone_tweaks.gui.EntryListGUI;
import com.r4l.waystone_tweaks.gui.buttons.MainButton;

import net.blay09.mods.waystones.PlayerWaystoneData;
import net.blay09.mods.waystones.WarpMode;
import net.blay09.mods.waystones.client.gui.GuiEditWaystone;
import net.blay09.mods.waystones.client.gui.GuiWaystoneList;
import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.EnumHand;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.client.config.GuiCheckBox;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class GuiHandler {
	private MainButton buttonWarp;
	
	@SubscribeEvent
    public void onInitGui(GuiScreenEvent.InitGuiEvent.Post event) {
        if (event.getGui() instanceof GuiWaystoneList) {
        	buttonWarp = new MainButton(event.getGui().width, event.getGui().height);
            event.getButtonList().add(buttonWarp);
        } else if (event.getGui() instanceof GuiEditWaystone ) {
        	List<GuiButton> button_list = event.getButtonList();
        	for(int i  = 0; i < button_list.size(); i++) {
        		if(button_list.get(i) instanceof GuiCheckBox ) {
        			button_list.remove(i);
        		}
        	}
        }
    }
	
	@SubscribeEvent
    public void onActionPerformed(GuiScreenEvent.ActionPerformedEvent.Post event) throws IllegalArgumentException, IllegalAccessException{
		 if (event.getButton() instanceof MainButton) { 
			 Minecraft mc = Minecraft.getMinecraft();
			 List<WaystoneEntry> player_waystones = new ArrayList<>(Arrays.asList(PlayerWaystoneData.fromPlayer(mc.player).getWaystones()));
			 List<WaystoneEntry> world_waystones = WorldWaystones.getSaveData(mc.player.world).getWaystoneList();
			 
			 WarpMode warpMode = null;
			 EnumHand hand = null;
			 WaystoneEntry fromWaystone = null;
			 
			 GuiWaystoneList gui = (GuiWaystoneList) event.getGui();
			 Field[] gui_fields = gui.getClass().getDeclaredFields();
			 
			 for(Field field : gui_fields) {
	    			
				 	if (field.getName().equals("warpMode")) {
	    				field.setAccessible(true);
	    				warpMode = (WarpMode) field.get(gui);
	    			} else if (field.getName().equals("hand")) {
	    				field.setAccessible(true);
	    				hand = (EnumHand) field.get(gui);
	    			} else if (field.getName().equals("fromWaystone")) {
	    				field.setAccessible(true);
	    				fromWaystone = (WaystoneEntry) field.get(gui);
	    			}
	    		}
					 
			 mc.displayGuiScreen(new EntryListGUI(player_waystones, world_waystones, warpMode, hand, fromWaystone));
		 }
	}
}
