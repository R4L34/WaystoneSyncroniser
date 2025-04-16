package com.r4l.waystone_tweaks.reference;

import java.util.List;

import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.util.math.BlockPos;

public class Functions {
	public static boolean findGlobalWaystone(List<WaystoneEntry> global_entries, WaystoneEntry entry) {
		for(WaystoneEntry global_entriy : global_entries) {
			String global_name = global_entriy.getName();
			BlockPos global_pos = global_entriy.getPos();
			int global_dim_id = global_entriy.getDimensionId();

			if(global_name.equals(entry.getName()) && global_pos.equals(entry.getPos()) && global_dim_id == entry.getDimensionId()) {
				return true;
			}
		}
		return false;
	}
}
