package net.minecraft.src;

import java.util.Random;
import net.minecraft.src.Block;
import net.minecraft.src.Material;

public class BlockRedstoneCore extends Block {
	private final boolean isActive;
	
	
   public BlockRedstoneCore(int var1, int var2, boolean active) {
      super(var1, var2, Material.rock);
      this.isActive = active;
   }
   
   public void onBlockAdded(World world, int x, int y, int z) {
	    if (!world.multiplayerWorld) {
	        boolean powered = isGettingPower(world, x, y, z);
	        if (this.isActive && !powered) {
	            world.setBlockWithNotify(x, y, z, Block.RedstoneCoreInactive.blockID);
	        } else if (!this.isActive && powered) {
	            world.setBlockWithNotify(x, y, z, Block.RedstoneCoreActive.blockID);
	        }
	    }
	}

	public void onNeighborBlockChange(World world, int x, int y, int z, int neighborId) {
	    if (!world.multiplayerWorld) {
	        boolean powered = isGettingPower(world, x, y, z);
	        
	        if (this.isActive && !powered) {
	            world.scheduleBlockUpdate(x, y, z, this.blockID); 
	        } else if (!this.isActive && powered) {
	            world.setBlockWithNotify(x, y, z, Block.RedstoneCoreActive.blockID);
	        }
	    }
	}

	public void updateTick(World world, int x, int y, int z, Random rand) {
	    if (!world.multiplayerWorld && this.isActive) {
	        if (!isGettingPower(world, x, y, z)) {
	            world.setBlockWithNotify(x, y, z, Block.RedstoneCoreInactive.blockID);
	        }
	    }
	}
   
   public int idDropped(int var1, Random var2) {
      return Block.RedstoneCoreInactive.blockID;
   }
   
   private boolean isGettingPower(World world, int x, int y, int z) {
	    if (world.isBlockIndirectlyGettingPowered(x, y, z)) {
	        return true;
	    }

	    int[] dx = {1, -1, 0, 0};
	    int[] dz = {0, 0, 1, -1};

	    for (int i = 0; i < 4; i++) {
	        int neighborId = world.getBlockId(x + dx[i], y, z + dz[i]);
	        if (neighborId == Block.AdminspaceLineNS.blockID || neighborId == Block.AdminspaceLineEW.blockID) {
	            return true;
	        }
	    }

	    return false;
	}
   
   public void AdminspaceLineRedone(World world, int x, int y, int z) {
	   if (world.getBlockId(x + 1, y, z) == Block.AdminspaceLineNS.blockID || world.getBlockId(x + 1, y, z) == Block.AdminspaceLineEW.blockID) { world.setBlockWithNotify(x, y, z, Block.RedstoneCoreActive.blockID);}
       if (world.getBlockId(x, y, z + 1) == Block.AdminspaceLineNS.blockID || world.getBlockId(x, y, z + 1) == Block.AdminspaceLineEW.blockID) { world.setBlockWithNotify(x, y, z, Block.RedstoneCoreActive.blockID);}
       if (world.getBlockId(x - 1, y, z) == Block.AdminspaceLineNS.blockID || world.getBlockId(x - 1, y, z) == Block.AdminspaceLineEW.blockID) { world.setBlockWithNotify(x, y, z, Block.RedstoneCoreActive.blockID);}
       if (world.getBlockId(x, y, z - 1) == Block.AdminspaceLineNS.blockID || world.getBlockId(x, y, z - 1) == Block.AdminspaceLineEW.blockID) { world.setBlockWithNotify(x, y, z, Block.RedstoneCoreActive.blockID);}
   }
}
