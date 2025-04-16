package com.r4l.waystone_tweaks;

import java.util.ArrayList;
import java.util.List;

import com.r4l.waystone_tweaks.reference.Reference;

import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.World;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.common.util.Constants;

public class WorldWaystones extends WorldSavedData{
	private static final String DATA_NAME = Reference.MODID + "_WorldWaystones";
	private static final String TAG_LIST_NAME = "WorldWaystones";

	private final List<WaystoneEntry> entries = new ArrayList<>();

	public WorldWaystones() {
		super(DATA_NAME);
	}

	public WorldWaystones(String name) {
		super(name);
	}

	////////////////////// Nbt Handler //////////////////////
	@Override
	public void readFromNBT(NBTTagCompound tagCompound) {
		NBTTagList tagList = tagCompound.getTagList(TAG_LIST_NAME, Constants.NBT.TAG_COMPOUND);
		for(int i = 0; i < tagList.tagCount(); i++) {
			WaystoneEntry entry = WaystoneEntry.read((NBTTagCompound) tagList.get(i));
			entries.add(entry);
		}
	}

	@Override
	public NBTTagCompound writeToNBT(NBTTagCompound tagCompound) {
		NBTTagList tagList = new NBTTagList();
		for(WaystoneEntry entry : entries) {
			tagList.appendTag(entry.writeToNBT());
		}
		tagCompound.setTag(TAG_LIST_NAME, tagList);
		return tagCompound;
	}
	
	
	
	
	////////////////////// Data Handler //////////////////////
	
	//getters
	public static WorldWaystones getSaveData(World world) {
		MapStorage storage = world.getMapStorage();
		if(storage != null) {
			WorldWaystones instance = (WorldWaystones) storage.getOrLoadData(WorldWaystones.class, DATA_NAME);
			if (instance == null) {
				instance = new WorldWaystones();
				storage.setData(DATA_NAME, instance);
			}
			return instance;
		}
		return new WorldWaystones();
	}
	
	public List<WaystoneEntry> getWaystoneList (){
		return entries;
	}
	
	public WaystoneEntry get(int index){
		return entries.get(index);
	}
	
	public int size() {
		return entries.size();
	}
	
	//Setters
	public void add(WaystoneEntry waystone) {
		entries.add(waystone);
		this.markDirty();
	}
	
	public void remove(int index) {	
		entries.remove(index);
		this.markDirty();
	}
	
	public void remove(WaystoneEntry waystone) {	
		entries.remove(waystone);
		this.markDirty();
	}

	public void setWaystones(WaystoneEntry[] waystones) {	
		entries.clear();
		for (WaystoneEntry waystone : waystones) {
			entries.add(waystone);
		}
		this.markDirty();
	}
	
	public void setWaystones(List<WaystoneEntry> waystones) {	
		entries.clear();
		for (WaystoneEntry waystone : waystones) {
			entries.add(waystone);
		}
		this.markDirty();
	}

}

