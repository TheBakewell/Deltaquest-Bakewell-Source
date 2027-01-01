package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GenerateVoidexp {
	
	
	static class Room {
	    int x, y, z;
	    int size;

	    Room(int x, int y, int z, int size) {
	        this.x = x;
	        this.y = y;
	        this.z = z;
	        this.size = size;
	    }
	}
	
	public static void generateVoidExp(World world, int roomCount) {
	    int baseY = 35;
	    boolean useSpread = false;
	    int spread = 30;
	    int roomDistance = 30;
	    
	    boolean useGrid = true;
	    

	    Random rand = new Random(world.randomSeed);

	    List<Room> rooms = new ArrayList();

	    Room startRoom = new Room(0, baseY, 0, 6);
	    rooms.add(startRoom);
	    generateRoom(world, 0, baseY, 0, 6, 5);
	    
	    
	    
	    if (useGrid) {
	        generateGridVoidExp(world, baseY);
	        return;
	    }
	    
	    generateHallwayNetwork(world, baseY, 512);
	    
	    for (int i = 0; i < roomCount; i++) {

	    	int attempts = 0;
	    	int maxAttempts = 50;

	    	int x, z, size;
	    	boolean valid;

	    	do {
	    	    valid = true;

	    	    if (useSpread) {
	    	        x = rand.nextInt(spread * 2) - spread;
	    	        z = rand.nextInt(spread * 2) - spread;
	    	    } else {
	    	        Room prev = rooms.get(rand.nextInt(rooms.size()));

	    	        x = prev.x + rand.nextInt(roomDistance * 2) - roomDistance;
	    	        z = prev.z + rand.nextInt(roomDistance * 2) - roomDistance;
	    	    };
	    	    size = 2 + rand.nextInt(4);

	    	    for (Room other : rooms) {
	    	        if (isTooClose(other, x, z, size, 4)) { 
	    	            valid = false;
	    	            break;
	    	        }
	    	    }

	    	    attempts++;

	    	} while (!valid && attempts < maxAttempts);

	    	if (valid) {
	    	    Room room = new Room(x, baseY, z, size);
	    	    rooms.add(room);
	    	    generateRoom(world, x, baseY, z, size, 3);
	    	}
	    }

	    for (int i = 0; i < rooms.size() - 1; i++) {

	        Room current = rooms.get(i);
	        Room next = rooms.get(i + 1);
	        
	        if (rand.nextInt(4) == 0) {

	            int midX = (current.x + next.x) / 2;
	            int midZ = (current.z + next.z) / 2;
	            
	            boolean useCross = rand.nextBoolean();

	            Room junction = new Room(midX, baseY, midZ, 3);

	            boolean valid = true;

	            for (Room r : rooms) {
	                if (isTooClose(r, junction.x, junction.z, junction.size, 2)) {
	                    valid = false;
	                    break;
	                }
	            }

	            if (valid) {
	                rooms.add(junction);

	                if (useCross) {
	                    generateCross(world, midX, midZ, baseY);
	                } else {
	                    generateTJunction(world, midX, midZ, baseY);
	                }

	                connectRooms(world, current, junction);
	                connectRooms(world, junction, next);
	            } else {
	                connectRooms(world, current, next);
	            }

	        } else {
	            connectRooms(world, current, next);
	        }
	    }
	    
	    injectRoomsIntoHallways(world, baseY, 40);
	    
	    for (int i = 0; i < rooms.size(); i++) {
	        for (int j = i + 2; j < rooms.size(); j++) {

	        	if (rand.nextInt(12) == 0 && distanceSq(rooms.get(i), rooms.get(j)) < 900) {
	                connectRooms(world, rooms.get(i), rooms.get(j));
	            }
	        }
	    }
	    
	    int cleanupRadius;

	    if (useSpread) {
	        cleanupRadius = spread * 3;
	    } else {
	    	cleanupRadius = Math.min(roomCount * roomDistance * 2, 200);
	    }

	    cleanupReservedAir(world, cleanupRadius);
	}

    private static void generateRoom(World world, int centerX, int baseY, int centerZ, int size, int height) {

        for (int x = -size; x <= size; x++) {
            for (int z = -size; z <= size; z++) {

                int worldX = centerX + x;
                int worldZ = centerZ + z;

                boolean isWall = (x <= -size || x >= size || z <= -size || z >= size);

                setBlockSafe(world, worldX, baseY, worldZ, Block.NoiseGemTile.blockID);

                for (int y = 1; y <= height; y++) {

                    if (isWall) {
                    	setBlockSafe(world, worldX, baseY + y, worldZ, Block.NoiseGemTile.blockID);
                    } else {
                        world.setBlockWithNotify(worldX, baseY + y, worldZ, Block.BlueBlock.blockID);
                    }
                }

                if (x % 4 == 0 && z % 4 == 0) {
                	setBlockSafe(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemLight.blockID);
                } else {
                	setBlockSafe(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemTile.blockID);
                }
            }
        }
        
        int outer = 2;

        for (int x = -size - outer; x <= size + outer; x++) {
            for (int z = -size - outer; z <= size + outer; z++) {

                int worldX = centerX + x;
                int worldZ = centerZ + z;

                boolean outside =
                    (x < -size || x > size || z < -size || z > size);

                if (!outside) continue;

                for (int y = 1; y <= height; y++) {
                    setBlockSafe(world, worldX, baseY + y, worldZ, Block.NoiseGemTile.blockID);
                }

                setBlockSafe(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemTile.blockID);
            }
        }
    }

    private static void generateHallway(World world, int xStart, int xEnd, int baseY, int zStart, int zEnd) {

        int halfWidth = 2;
        int height = 3;

        Random rand = new Random(world.randomSeed + xStart + zStart);

        int dir = (zEnd > zStart) ? 1 : -1;
        int length = Math.abs(zEnd - zStart);

        for (int i = 0; i <= length; i++) {
            int z = zStart + i * dir;

            for (int dx = -halfWidth; dx <= halfWidth; dx++) {
            	
            	if (rand.nextInt(25) == 0) {
            		if (isReservedNearby(world, xStart, baseY + 1, z)) continue;
            	}
                int worldX = xStart + dx;
                boolean isWall = (dx == -halfWidth || dx == halfWidth);

                buildHallBlock(world, worldX, baseY, z, isWall, height, false, i, dx);
            }
        }

        if (!isReservedNearby(world, xStart, baseY + 1, zStart - 2)) {
            capHallEnd(world, xStart, baseY, zStart - 1, halfWidth, height);
        }
        if (!isReservedNearby(world, xStart, baseY + 1, zEnd + 2)) {
            capHallEnd(world, xStart, baseY, zEnd + 1, halfWidth, height);
        }
    }
    
    private static void generateHallwayX(World world, int xStart, int xEnd, int baseY, int z) {

        int halfWidth = 2;
        int height = 3;

        Random rand = new Random(world.randomSeed + xStart + z);

        int dir = (xEnd > xStart) ? 1 : -1;
        int length = Math.abs(xEnd - xStart);

        for (int i = 0; i <= length; i++) {
            int x = xStart + i * dir;
            
            if (isReservedNearby(world, x, baseY + 1, z)) continue;

            for (int dz = -halfWidth; dz <= halfWidth; dz++) {

                int worldZ = z + dz;
                boolean isWall = (dz == -halfWidth || dz == halfWidth);

                buildHallBlock(world, x, baseY, worldZ, isWall, height, true, i, dz);
            }
        }

        if (!isReservedNearby(world, xStart - 2, baseY + 1, z)) {
            capHallEnd(world, xStart - 1, baseY, z, halfWidth, height);
        }
        if (!isReservedNearby(world, xEnd + 2, baseY + 1, z)) {
            capHallEnd(world, xEnd + 1, baseY, z, halfWidth, height);
        }
    }
    
    private static void generateHallwayNetwork(World world, int baseY, int iterations) {

        Random rand = new Random(world.randomSeed);

        List<int[]> seeds = new ArrayList<>();
        seeds.add(new int[]{0, 0});

        for (int i = 0; i < iterations; i++) {

            int[] seed = seeds.get(rand.nextInt(seeds.size()));

            int x = seed[0];
            int z = seed[1];

            int length = 6 + rand.nextInt(10);
            
            if (length > 20) continue;

            if (rand.nextBoolean()) {
                int dir = rand.nextBoolean() ? 1 : -1;

                generateHallway(world, x, x, baseY, z, z + length * dir);

                seeds.add(new int[]{x, z + length * dir});

            } else {
                int dir = rand.nextBoolean() ? 1 : -1;

                generateHallwayX(world, x, x + length * dir, baseY, z);

                seeds.add(new int[]{x + length * dir, z});
            }
        }
    }
    
    
    private static void injectRoomsIntoHallways(World world, int baseY, int attempts) {

        Random rand = new Random(world.randomSeed);

        for (int i = 0; i < attempts; i++) {

            int x = rand.nextInt(120) - 60;
            int z = rand.nextInt(120) - 60;

            if (world.getBlockId(x, baseY + 1, z) == Block.BlueBlock.blockID) {

                int size = 3 + rand.nextInt(3);

                generateRoom(world, x, baseY, z, size, 3 + rand.nextInt(2));
            }
        }
    }
    
    private static void generateTJunction(World world, int x, int z, int baseY) {
    	int length = 10;
    	
        generateRoom(world, x, baseY, z, 3, 3);

        generateHallwayX(world, x, x + 10, baseY, z);
        generateHallwayX(world, x, x - 10, baseY, z);
        generateHallway(world, x, x, baseY, z, z + length);
        
        generateRoom(world, x + length, baseY, z, 3, 3);
        generateRoom(world, x - length, baseY, z, 3, 3);
        generateRoom(world, x, baseY, z + length, 3, 3);
    }
    
    private static void generateCross(World world, int x, int z, int baseY) {
    	
        generateRoom(world, x, baseY, z, 3, 4);

        generateHallwayX(world, x, x + 10, baseY, z);
        generateHallwayX(world, x, x - 10, baseY, z);
        generateHallway(world, x, x, baseY, z, z + 10);
        generateHallway(world, x, x, baseY, z, z - 10);
    }
    
    private static void buildHallBlock(World world, int x, int baseY, int z, boolean isWall, int height, boolean alongX, int forwardIndex, int sideOffset) {

    	setBlockSafe(world, x, baseY, z, Block.NoiseGemTile.blockID);

        for (int y = 1; y <= height; y++) {
        	if (isWall) {
        		setBlockSafe(world, x, baseY + y, z, Block.NoiseGemTile.blockID);
        	} else {
        		world.setBlockWithNotify(x, baseY + y, z, Block.BlueBlock.blockID);
        	}
        }

        boolean isCenter = (sideOffset == 0);

	    boolean correctSpacing = (forwardIndex % 4 == 0);
	
	    if (isCenter && correctSpacing) {
	    	setBlockSafe(world, x, baseY + height + 1, z, Block.NoiseGemLight.blockID);
		} else {
	    	setBlockSafe(world, x, baseY + height + 1, z, Block.NoiseGemTile.blockID);
		}
	    
	    int outer = 1; 

	    if (isWall) {
	        for (int o = 1; o <= outer; o++) {

	            int ox = x;
	            int oz = z;

	            if (alongX) {
	                oz = z + (sideOffset > 0 ? o : -o);
	            } else {
	                ox = x + (sideOffset > 0 ? o : -o);
	            }

	            for (int y = 1; y <= height; y++) {
	                setBlockSafe(world, ox, baseY + y, oz, Block.NoiseGemTile.blockID);
	            }

	            setBlockSafe(world, ox, baseY + height + 1, oz, Block.NoiseGemTile.blockID);
	        }
	    }
    }
    
    private static void generateStraightHallway(World world, int x1, int z1, int x2, int z2, int baseY) {

        if (x1 == x2) {
            generateHallway(world, x1, x1, baseY, Math.min(z1, z2), Math.max(z1, z2));
        } else {
            generateHallwayX(world, Math.min(x1, x2), Math.max(x1, x2), baseY, z1);
        }
    }
    
    private static void generateElbowHallway(World world, int x1, int z1, int x2, int z2, int baseY) {

        if ((x1 + z1) % 2 == 0) {
            generateHallwayX(world, x1, x2, baseY, z1);
            generateHallway(world, x2, x2, baseY, z1, z2);
            
            fillElbowCorner(world, x2, z1, baseY);
        } else {
            generateHallway(world, x1, x1, baseY, z1, z2);
            generateHallwayX(world, x1, x2, baseY, z2);
            
            fillElbowCorner(world, x1, z2, baseY);
        }
    }
    
    private static void fillElbowCorner(World world, int x, int z, int baseY) {
        int halfWidth = 2;
        int height = 3;
        int size = (halfWidth * 2);
        for (int x1 = -size; x1 <= size; x1++) {
            for (int z1 = -4; z1 <= size; z1++) {

                int worldX = x + x1;
                int worldZ = z + z1;

                boolean isWall = (x1 <= -size || x1 >= size || z1 <= -size || z1 >= size);

                setBlockSafe(world, worldX, baseY, worldZ, Block.NoiseGemTile.blockID);

                for (int y = 1; y <= height; y++) {

                    if (isWall) {
                    	setBlockSafe(world, worldX, baseY + y, worldZ, Block.NoiseGemTile.blockID);
                    } else {
                        world.setBlockWithNotify(worldX, baseY + y, worldZ, Block.BlueBlock.blockID);
                    }
                }

                if (x1 % 4 == 0 && z1 % 4 == 0) {
                	setBlockSafe(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemLight.blockID);
                } else {
                	setBlockSafe(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemTile.blockID);
                }
            }
        }
        
        int outer = 2;

        for (int x1 = -size - outer; x1 <= size + outer; x1++) {
            for (int z1 = -size - outer; z1 <= size + outer; z1++) {

                int worldX = x + x1;
                int worldZ = z + z1;

                boolean outside =
                    (x1 < -size || x1 > size || z1 < -size || z1 > size);

                if (!outside) continue;

                for (int y = 1; y <= height; y++) {
                    setBlockSafe(world, worldX, baseY + y, worldZ, Block.NoiseGemTile.blockID);
                }

                setBlockSafe(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemTile.blockID);
            }
        }
    }
    
    private static void connectRooms(World world, Room a, Room b) {

        int dx = b.x - a.x;
        int dz = b.z - a.z;

        int dirX = sign(dx);
        int dirZ = sign(dz);
        
        int startX = a.x + dirX * a.size;
        int startZ = a.z + dirZ * a.size;

        int endX = b.x - dirX * b.size;
        int endZ = b.z - dirZ * b.size;
        
        if (dx == 0 || dz == 0) {
            generateStraightHallway(world, startX, startZ, endX, endZ, a.y);
        } else {
            generateElbowHallway(world, startX, startZ, endX, endZ, a.y);
        }
    }
    
    private static void setBlockSafe(World world, int x, int y, int z, int blockID) {

        int existing = world.getBlockId(x, y, z);
        
        if (existing == Block.BlueBlock.blockID) {
            return;
        }

        world.setBlockWithNotify(x, y, z, blockID);
    }
    
    public static void cleanupReservedAir(World world, int radius) {

        int baseY = 35;

        for (int x = -radius; x <= radius; x++) {
            for (int z = -radius; z <= radius; z++) {
                for (int y = baseY; y <= baseY + 10; y++) {

                    if (world.getBlockId(x, y, z) == Block.BlueBlock.blockID) {
                        world.setBlockWithNotify(x, y, z, 0);
                    }
                }
            }
        }
    }
    
    private static int sign(int v) {
        return v < 0 ? -1 : (v > 0 ? 1 : 0);
    }
    
    private static boolean isTooClose(Room a, int x, int z, int size, int padding) {

        int dx = a.x - x;
        int dz = a.z - z;

        double dist = Math.sqrt(dx * dx + dz * dz);
        int minDist = a.size + size + padding;

        return dist < minDist;
    }
    
    private static void capHallEnd(World world, int x, int baseY, int z, int halfWidth, int height) {

    	int outer = 1;

    	for (int dx = -halfWidth - outer; dx <= halfWidth + outer; dx++) {
    	    for (int y = 0; y <= height + 1; y++) {

    	        int worldX = x + dx;
    	        int worldY = baseY + y;

    	        setBlockSafe(world, worldX, worldY, z, Block.NoiseGemTile.blockID);
    	    }
    	}
    }
    
    private static boolean isReservedNearby(World world, int x, int y, int z) {
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                if (world.getBlockId(x + dx, y, z + dz) == Block.BlueBlock.blockID) {
                    return true;
                }
            }
        }
        return false;
    }
    
    
    private static int distanceSq(Room a, Room b) {
        int dx = a.x - b.x;
        int dz = a.z - b.z;
        return dx * dx + dz * dz;
    }
    
    private static void generateGridVoidExp(World world, int baseY) {
        int gridRadius = 100;
        int cellSize = 7;

        Random rand = new Random(world.randomSeed);

        boolean[][] grid = new boolean[gridRadius * 2][gridRadius * 2];

        int center = gridRadius;

        int x = center;
        int z = center;

        grid[x][z] = true;

        int steps = 1200;
        for (int i = 0; i < steps; i++) {
            int dir = rand.nextInt(4);
            if (dir == 0) x++;
            else if (dir == 1) x--;
            else if (dir == 2) z++;
            else z--;

            x = Math.max(1, Math.min(x, (gridRadius * 2) - 2));
            z = Math.max(1, Math.min(z, (gridRadius * 2) - 2));

            grid[x][z] = true;
        }

        for (int gx = 1; gx < grid.length - 1; gx++) {
            for (int gz = 1; gz < grid.length - 1; gz++) {
                if (!grid[gx][gz]) continue;

                int worldX = (gx - center) * cellSize;
                int worldZ = (gz - center) * cellSize;

                if (grid[gx + 1][gz]) {
                    generateHallwayX(world, worldX, worldX + cellSize, baseY, worldZ);
                }
                if (grid[gx][gz + 1]) {
                    generateHallway(world, worldX, worldX, baseY, worldZ, worldZ + cellSize);
                }
            }
        }

        injectGridRooms(world, grid, baseY, cellSize, center);
        
        cleanupReservedAir(world, 200);
    }
    
    private static void injectGridRooms(World world, boolean[][] grid, int baseY, int cellSize, int center) {

        Random rand = new Random(world.randomSeed);

        for (int gx = 2; gx < grid.length - 2; gx++) {
            for (int gz = 2; gz < grid.length - 2; gz++) {

                if (!grid[gx][gz]) continue;

                if (rand.nextInt(18) != 0) continue;

                int worldX = (gx - center) * cellSize;
                int worldZ = (gz - center) * cellSize;

                int type = rand.nextInt(5);

                if (type == 0 || type == 1 || type == 2) {
                    generateRoom(world, worldX, baseY, worldZ, 4, 3);
                } 
                else if (type == 3) {
                    generateColumnRoom(world, worldX, baseY, worldZ);
                } 
                else {
                    generateLootRoom(world, worldX, baseY, worldZ);
                }
            }
        }
    }
    
    private static void generateColumnRoom(World world, int cx, int baseY, int cz) {

        int size = 24;
        int height = 3;
        
        generateRoom(world, cx, baseY, cz, size, height);

        int spacing = 6;
        int columnHalf = 1;

        int minX = cx - size;
        int maxX = cx + size;
        int minZ = cz - size;
        int maxZ = cz + size;

        int rowIndex = 0;

        for (int z = minZ; z <= maxZ; z += spacing) {

            int offset = rowIndex % 3;

            for (int x = minX + (offset * 2); x <= maxX; x += spacing) {
                for (int dx = -columnHalf; dx <= columnHalf; dx++) {
                    for (int dz = -columnHalf; dz <= columnHalf; dz++) {

                        int worldX = x + dx;
                        int worldZ = z + dz;

                        for (int y = 1; y <= height; y++) {
                            world.setBlockWithNotify(worldX, baseY + y, worldZ, Block.NoiseGemTile.blockID);
                        }
                    }
                }
            }

            rowIndex++;
        }
    }
    
    private static void generateLootRoom(World world, int cx, int baseY, int cz) {

        generateRoom(world, cx, baseY, cz, 4, 3);

        world.setBlockWithNotify(cx, baseY + 1, cz, Block.NoiseGemChest.blockID);
    }
}
