package net.minecraft.src;

import java.util.Random;
import net.minecraft.src.Block;
import net.minecraft.src.Material;

public class BlockAdminspaceTeleportBuilder extends Block {
		public BlockAdminspaceTeleportBuilder(int var1, int var2) {
	   		super(var1, var2, Material.rock);
		}
   
   		private static final String[][] PATTERN = {
	        {
	        	"#Z#",
	            "XOX",
	            "#Z#"
	        },
	        {
	            "   ",
	            " Z ",
	            "   "
	        },
	        {
	        	"   ",
	            " G ",
	            "   "
	        }
	    };
   
	    private static final int AIR = 0;
	    private static final int LnNS = Block.AdminspaceLineNS.blockID;
	    private static final int LnEW = Block.AdminspaceLineEW.blockID;
	    private static final int Ctwlk = Block.AdminspaceCatwalk.blockID;
	    private static final int Monitor = Block.AdminspaceMonitor.blockID;
	    
	    @Override
	    public void onBlockAdded(World world, int x, int y, int z) {
	    	int placedBlockID = world.getBlockId(x, y, z);
	        
	        if (world.getBlockMetadata(x, y, z) != 0) return;

	        for (int layer = 0; layer < PATTERN.length; layer++) {
	            String[] rows = PATTERN[layer];
	            for (int dz = 0; dz < 3; dz++) {
	                String row = rows[dz];
	                for (int dx = 0; dx < 3; dx++) {
	                    char c = row.charAt(dx);

	                    int blockID = AIR;
	                    switch (c) {
	                        case 'Z': blockID = LnNS; break;
	                        case 'X': blockID = LnEW; break;
	                        case '#': blockID = Ctwlk; break;
	                        case 'G': blockID = Monitor; break;
	                        case 'O': blockID = Block.AdminspaceLineCross.blockID; break;
	                        case ' ': blockID = AIR; break;
	                    }

	                    if (blockID != AIR) {
	                        world.setBlockWithNotify(x + dx - 1, y - 1 + layer, z + dz - 1, blockID);
	                    }
	                }
	            }
	        }

	        world.setBlockMetadata(x, y, z, 1);
	    }

	    public int idDropped(int var1, Random var2) {
	    	return 0;
	    }
}
