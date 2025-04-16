package com.r4l.waystone_tweaks.gui;

import java.util.Iterator;
import java.util.List;

import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

import com.r4l.waystone_tweaks.AddType;
import com.r4l.waystone_tweaks.gui.buttons.AddEntryButton;
import com.r4l.waystone_tweaks.gui.buttons.BackButton;
import com.r4l.waystone_tweaks.network.PacketHandler;
import com.r4l.waystone_tweaks.network.message.AddWaystoneMessage;

import net.blay09.mods.waystones.WarpMode;
import net.blay09.mods.waystones.client.gui.GuiWaystoneList;
import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.EnumHand;

public class EntryListGUI extends GuiScreen{
	
	private GuiButton btnPrevPage;
	private GuiButton btnNextPage;
	private BackButton btnGoBack;
	
	
	private List<WaystoneEntry> player_waystones;
	private List<WaystoneEntry> world_waystones;
	
	private final WarpMode warpMode;
	private final EnumHand hand;
	private final WaystoneEntry fromWaystone;
	
	private int buttonCount = 3;
	private int pageOffset;
	
	public EntryListGUI (List<WaystoneEntry> player_waystones, List<WaystoneEntry> world_waystones, WarpMode warpMode, EnumHand hand, WaystoneEntry fromWaystone) {
		this.player_waystones = player_waystones;
		this.world_waystones = world_waystones;
		
		this.warpMode = warpMode;
        this.hand = hand;
        this.fromWaystone = fromWaystone;
	}
	
	@Override
	public void initGui () {
		super.initGui();
		Keyboard.enableRepeatEvents(true);
		
		btnPrevPage = new GuiButton(0, width / 2 - 100, height / 2 + 40, 95, 20, "Previous Page");
		buttonList.add(btnPrevPage);

		btnNextPage = new GuiButton(1, width / 2 + 5, height / 2 + 40, 95, 20, "Next Page");
		buttonList.add(btnNextPage);
		
		btnGoBack = new BackButton(2);
		buttonList.add(btnGoBack);

		updateList();
	}
	
	public void updateList() {
		final int buttonsPerPage = 4;
		
		btnPrevPage.enabled = pageOffset > 0;
		btnNextPage.enabled = pageOffset < world_waystones.size() / buttonsPerPage;
		
		@SuppressWarnings("rawtypes")
		Iterator it = buttonList.iterator();
		while(it.hasNext()) {
			if (it.next() instanceof AddEntryButton) {
				it.remove();
			}
		}
		int y = 0;
		for(int i = 0; i < buttonsPerPage; i++) {
			int entryIndex = pageOffset * buttonsPerPage + i;
			if(entryIndex >= 0 && entryIndex < world_waystones.size()) {
				if(!player_waystones.contains(world_waystones.get(entryIndex))) {
					AddEntryButton btnAdd = new AddEntryButton(buttonCount + i, width / 2 + 100, height / 2 - 60 + y, world_waystones.get(entryIndex));
					buttonList.add(btnAdd);
				}
				y += 22;
			}
		}
		
		
	}
	
	
	public void updateStringList() {
		final int stringsPerPage = 4;
		int y = 0;
		for(int i = 0; i < stringsPerPage; i++) {
			int entryIndex = pageOffset * stringsPerPage + i;
			if(entryIndex >= 0 && entryIndex < world_waystones.size()) {
				drawCenteredString(fontRenderer, world_waystones.get(entryIndex).getName(), width / 2, height / 2 - 60 + y, 0xFFFFFF);
				y += 22;
			}
		}
		
		
	}
	
	
	@Override
	protected void actionPerformed(GuiButton button){
		if(button == btnNextPage) {
			pageOffset++;
			updateList();
			updateStringList();
		} else if(button == btnPrevPage) {
			pageOffset--;
			updateList();
			updateStringList();
		} else if(button == btnGoBack) {
			WaystoneEntry[] entries_array = new WaystoneEntry[player_waystones.size()];
			entries_array = player_waystones.toArray(entries_array);
			mc.displayGuiScreen(new GuiWaystoneList(entries_array, warpMode, hand, fromWaystone));
		} 
		else if(button instanceof AddEntryButton) {
			PacketHandler.channel.sendToServer(new AddWaystoneMessage.ClientToServer(((AddEntryButton) button).getWaystone(), AddType.TO_PLAYER));
			player_waystones.add(((AddEntryButton) button).getWaystone());
				updateList();
				updateStringList();
		}
	}
		

	@Override
	public void updateScreen() {
		super.updateScreen();
	}
	
	@Override
	public void drawScreen(int mouseX, int mouseY, float partialTicks) {
		drawWorldBackground(0);
		super.drawScreen(mouseX, mouseY, partialTicks);
		GL11.glColor4f(1, 1, 1, 1);
		drawCenteredString(fontRenderer, "The list of all activated waystones in this world!", width / 2, height / 2 - 95, 0xFFFFFF);
		drawCenteredString(fontRenderer, "Add World Waystones to your List:", width / 2, height / 2 - 85, 0xFFFFFF);
		updateStringList();
	}
	
	@Override
	public boolean doesGuiPauseGame() {
		return true;
	}
	
}

