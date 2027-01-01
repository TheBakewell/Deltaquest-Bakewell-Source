package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.src.Block;
import net.minecraft.src.Material;

public class BlockAdminspaceMonitor extends Block {
	
   public BlockAdminspaceMonitor(int var1, int var2) {
      super(var1, var2, Material.rock);
   }

   public int idDropped(int var1, Random var2) {
      return Block.AdminspaceMonitor.blockID;
   }
   
   public boolean blockActivated(World world, int x, int y, int z, EntityPlayer player) {
	    if (world.multiplayerWorld) return true;
	    
	    AdminspaceMonitorLinks.load(world);
	    
	    if (AdminspaceMonitorLinks.selectedMonitor == null) {
	        AdminspaceMonitorLinks.selectedMonitor = new int[] {x, y, z};

	        AAVersiontextIngame.ShowMonitorText("Monitor selected. Right-click another monitor to link.");

	        return true;
	    }
	    
	    int[] first = AdminspaceMonitorLinks.selectedMonitor;
	    
	    if (first[0] == x && first[1] == y && first[2] == z) {
	        AAVersiontextIngame.ShowMonitorText("Cannot link a monitor to itself.");
	        AdminspaceMonitorLinks.selectedMonitor = null;
	        return true;
	    }
	    
	    AdminspaceMonitorLinks.link(world, first[0], first[1], first[2], x, y, z);
	    AdminspaceMonitorLinks.selectedMonitor = null;
	    
	    AAVersiontextIngame.ShowMonitorText("Monitors linked successfully.");
	    return true;
	}


   public void onBlockRemoval(World world, int x, int y, int z) {
	   AdminspaceMonitorLinks.unlink(world, x, y, z);
   }
}
