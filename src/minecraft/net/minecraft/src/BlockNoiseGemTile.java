package net.minecraft.src;

import java.util.Random;
import net.minecraft.src.Block;
import net.minecraft.src.Material;

public class BlockNoiseGemTile extends Block {

   public BlockNoiseGemTile(int var1, int var2) {
      super(var1, var2, Material.iron);
   }

   public int idDropped(int var1, Random var2) {
      return this.blockID;
   }
   
   private static final String[][] STRUCTURE = new String[][] {
	    { 
	        "###",
	        "###",
	        "###"
	    },
	    {
	        "# #",
	        " * ",
	        "# #"
	    },
	    {
	        "# #",
	        " $ ",
	        "# #"
	    }
	};
	
	private int getExpectedBlock(char c) {
	    if (c == '#') return Block.NoiseGemTile.blockID;
	    if (c == '*') return Block.signStanding.blockID;
	    if (c == '$') return Block.NoiseGemTile.blockID; 
	    if (c == ' ') return 0; 
	    return -1; 
	}
   
	private boolean matchesStructure(World w, int x, int y, int z) {
	    for (int layer = 0; layer < STRUCTURE.length; layer++) {
	        String[] rows = STRUCTURE[layer];

	        for (int row = 0; row < 3; row++) {
	            String line = rows[row];

	            for (int col = 0; col < 3; col++) {

	                char pattern = line.charAt(col);
	                int expected = getExpectedBlock(pattern);

	                int worldId = w.getBlockId(x + (col - 1), y + layer, z + (row - 1));
	                
	                if (expected == -1) continue;

	                if (worldId != expected)
	                    return false;
	            }
	        }
	    }
	    return true;
	}
	
	@Override
	public boolean blockActivated(World w, int x, int y, int z, EntityPlayer player) {

	    if (w.multiplayerWorld) return true;

	    if (!matchesStructure(w, x, y-2, z)) {
	        return false;
	    }

	    int specialX = x;
	    int specialY = y;
	    int specialZ = z;

	    w.setBlockWithNotify(specialX, specialY, specialZ,
	        Block.HellBulb.blockID);

	    w.playSoundEffect(x, y, z, "random.explode", 0.8F, 1.0F);

	    return true;
	}
   
}
