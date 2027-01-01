package net.minecraft.src;

public class GenerateAdminspace {
	
	public static void generateAdminspaceHub(World world) {
	    int centerX = 0;
	    int centerY = 35; 
	    int centerZ = 0;
	    int gridSpacing = 6;
	    int size = 10;
	    int worldCounter = 1;

	    for (int x = -10; x <= 10; x++) {
	        for (int z = -10; z <= 10; z++) {
	        	worldCounter += 1;
	            int targetX = centerX + x;
	            int targetZ = centerZ + z;
	            int blockID;
	            int ceilingBlockID;
	            int wallBlockID;

	            
	            boolean isGridX = (x % gridSpacing == 0);
	            boolean isGridZ = (z % gridSpacing == 0);
	            
	            boolean isOutlineX = (Math.abs(x) % gridSpacing == 1 || Math.abs(x) % gridSpacing == gridSpacing - 1);
	            boolean isOutlineZ = (Math.abs(z) % gridSpacing == 1 || Math.abs(z) % gridSpacing == gridSpacing - 1);

	            if (isGridX && isGridZ) {
	                blockID = Block.AdminspaceLineCross.blockID;
	                ceilingBlockID = Block.AdminspaceLight.blockID;
	                wallBlockID = Block.AdminspacePrismarine.blockID;
	            } else if (isGridX) {
	                blockID = Block.AdminspaceLineNS.blockID;
	                ceilingBlockID = Block.AdminspaceTile.blockID;
	                wallBlockID = Block.AdminspaceMonitor.blockID;
	            } else if (isGridZ) {
	                blockID = Block.AdminspaceLineEW.blockID;
	                ceilingBlockID = Block.AdminspaceTile.blockID;
	                wallBlockID = Block.AdminspaceMonitor.blockID;
	            } else if (isOutlineX || isOutlineZ) {
	                blockID = Block.AdminspaceCatwalk.blockID; 
	                ceilingBlockID = Block.AdminspaceTile.blockID;
	                wallBlockID = Block.AdminspacePrismarine.blockID;
	            } else {
	                blockID = Block.AdminspaceTile.blockID;
	                ceilingBlockID = Block.AdminspaceTile.blockID;
	                wallBlockID = Block.AdminspacePrismarine.blockID;
	            }
	            
	            world.setBlockWithNotify(targetX, centerY, targetZ, blockID);
	            
	            if (x == -size || x == size || z == -size || z == size) {
	                for (int h = 1; h <= 5; h++) {
	                	if (h == 2) {
	                		world.setBlockWithNotify(targetX, centerY + h, targetZ, wallBlockID);
	                		world.setBlockMetadataWithNotify(targetX, centerY + 2, targetZ, worldCounter++);
	                	} else if (wallBlockID == Block.AdminspaceMonitor.blockID){
	                		world.setBlockWithNotify(targetX, centerY + h, targetZ, Block.AdminspaceLineNS.blockID);
	                	} else {
	                		world.setBlockWithNotify(targetX, centerY + h, targetZ, Block.AdminspacePrismarine.blockID);
	                	}
	                    
	                }
	            } else {
	                for (int h = 1; h <= 4; h++) {
	                    world.setBlockWithNotify(targetX, centerY + h, targetZ, 0);
	                }
	                world.setBlockWithNotify(targetX, centerY + 5, targetZ, ceilingBlockID);
	            }
	        }
	    }
	}
}
