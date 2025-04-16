package com.r4l.waystone_tweaks.events;

import com.r4l.waystone_tweaks.WorldWaystones;
import com.r4l.waystone_tweaks.network.PacketHandler;
import com.r4l.waystone_tweaks.network.message.WorldWaystonesMessage;

import net.blay09.mods.waystones.block.BlockWaystone;
import net.blay09.mods.waystones.block.TileWaystone;
import net.blay09.mods.waystones.util.WaystoneEntry;
import net.minecraft.block.Block;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class WaystoneHandler {
	
	@SubscribeEvent
    public void onBlockBreaksEvent(BlockEvent.BreakEvent event) {
        Block block = event.getState().getBlock();
        EntityPlayer player = event.getPlayer();
        if(block instanceof BlockWaystone) {
            BlockWaystone block_waystone = (BlockWaystone) block;
            World world = player.getEntityWorld();
            BlockPos pos = event.getPos();

            if (player.world.isRemote) return;

            TileWaystone tile = block_waystone.getTileWaystone(world, pos);
            WaystoneEntry entry = new WaystoneEntry(tile);

            WorldWaystones global_data = WorldWaystones.getSaveData(player.world);
            global_data.remove(entry);
            PacketHandler.channel.sendToAll(new WorldWaystonesMessage.ServerToClient(global_data.getWaystoneList()));

        }
    }
}
