package net.minecraft.src;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GenerateNewVoidexp {
	public static int baseY = 35;
    private static final int HALL_AIR_WIDTH = 3;
    private static final int WALL_THICKNESS = 2;
    private static final int CELL_SIZE = 16;
    
    
    public static void generate(World world) {
        Random rand = new Random(world.randomSeed);
        int gridRadius = 60; 
        boolean[][] grid = new boolean[gridRadius * 2][gridRadius * 2];
        int center = gridRadius;

        int curX = center;
        int curZ = center;
        generateStandardRoom(world, 0, 0, 7);
        
        grid[curX][curZ] = true;
        
        world.editingBlocks = true;
        
        int steps = 1500;
        int dir = rand.nextInt(4);

        for (int i = 0; i < steps; i++) {
            if (rand.nextInt(100) > 85) {
                dir = rand.nextInt(4);
            }

            if (dir == 0) curX++;
            else if (dir == 1) curX--;
            else if (dir == 2) curZ++;
            else curZ--;
            
            curX = Math.max(2, Math.min(curX, grid.length - 3));
            curZ = Math.max(2, Math.min(curZ, grid.length - 3));

            grid[curX][curZ] = true;
        }

        for (int gx = 1; gx < grid.length - 1; gx++) {
            for (int gz = 1; gz < grid.length - 1; gz++) {
                if (!grid[gx][gz]) continue;

                int worldX = (gx - center) * CELL_SIZE;
                int worldZ = (gz - center) * CELL_SIZE;

                if (grid[gx + 1][gz]) {
                    buildHallwaySegment(world, worldX, worldZ, true);
                }
                if (grid[gx][gz + 1]) {
                    buildHallwaySegment(world, worldX, worldZ, false);
                }
            }
        }
        
        carveRoomConnections(world, grid, center);
        
        injectRooms(world, grid, center, rand);

        cleanup(world, grid, center);
        
        world.editingBlocks = false;
    }

    private static void buildHallwaySegment(World world, int startX, int startZ, boolean alongX) {
        int length = CELL_SIZE;
        int height = 3;

        for (int i = 0; i <= length; i++) {
            int x = startX + (alongX ? i : 0);
            int z = startZ + (alongX ? 0 : i);

            for (int w = -1; w <= 1; w++) {
                int offX = alongX ? 0 : w;
                int offZ = alongX ? w : 0;
                
                world.setBlock(x + offX, baseY, z + offZ, Block.NoiseGemTile.blockID);
                boolean isCenter = (offX == 0 && offZ == 0);

                if (isCenter && (i % 4 == 0)) {
                    world.setBlock(x, baseY + height + 1, z, Block.NoiseGemLight.blockID);
                } else {
                    world.setBlock(x + offX, baseY + height + 1, z + offZ, Block.NoiseGemTile.blockID);
                }
                
                for (int y = 1; y <= height; y++) {
                    world.setBlock(x + offX, baseY + y, z + offZ, Block.BlueBlock.blockID);
                }
            }
            
            for (int t = 2; t <= 3; t++) {
                int rX = x + (alongX ? 0 : t);
                int rZ = z + (alongX ? t : 0);
                int lX = x + (alongX ? 0 : -t);
                int lZ = z + (alongX ? -t : 0);
                
                for (int y = 0; y <= height + 1; y++) {
                    setBlock(world, rX, baseY + y, rZ, Block.NoiseGemTile.blockID);
                    setBlock(world, lX, baseY + y, lZ, Block.NoiseGemTile.blockID);
                }
            }
        }
    }

    private static void buildWallLine(World world, int x, int z, boolean alongX, int offset, int height) {
        int wx = x + (alongX ? 0 : offset);
        int wz = z + (alongX ? offset : 0);
        for (int y = 0; y <= height + 1; y++) {
            setBlock(world, wx, baseY + y, wz, Block.NoiseGemTile.blockID);
        }
    }

    private static void injectRooms(World world, boolean[][] grid, int center, Random rand) {
        boolean columnRoomPlaced = false;
        List<int[]> validPoints = new ArrayList<int[]>();

        for (int gx = 5; gx < grid.length - 5; gx++) {
            for (int gz = 5; gz < grid.length - 5; gz++) {
            	if (!grid[gx][gz] && hasHallNeighbor(grid, gx, gz)) {
                    validPoints.add(new int[]{gx, gz});
                }
            }
        }
        
        if (validPoints.isEmpty()) return;

        int[] pos = validPoints.remove(rand.nextInt(validPoints.size()));
        int cx = (pos[0] - center) * CELL_SIZE;
        int cz = (pos[1] - center) * CELL_SIZE;

        generateColumnRoom(world, cx, cz);
        System.out.println("Column room at X: " + cx + "Z: " + cz);
        connectRoomToHall(world, grid, pos[0], pos[1], center);

        int roomCount = validPoints.size() / 2;

        for (int i = 0; i < roomCount; i++) {
            if (validPoints.isEmpty()) break;

            pos = validPoints.remove(rand.nextInt(validPoints.size()));
            cx = (pos[0] - center) * CELL_SIZE;
            cz = (pos[1] - center) * CELL_SIZE;

            generateStandardRoom(world, cx, cz, 5);
            connectRoomToHall(world, grid, pos[0], pos[1], center);
        }
        System.out.println("Rooms placed: " + roomCount);
        System.out.println("Valid points: " + validPoints.size());
    }
    
    private static boolean hasHallNeighbor(boolean[][] grid, int x, int z) {
        return grid[x+1][z] || grid[x-1][z] || grid[x][z+1] || grid[x][z-1];
    }
    
    private static void carveRoomConnections(World world, boolean[][] grid, int center) {
        int gx = center;
        int gz = center;

        int worldX = 0;
        int worldZ = 0;

        int size = 7;
        
        if (grid[gx + 1][gz]) carveDoor(world, worldX + size, worldZ);
        if (grid[gx - 1][gz]) carveDoor(world, worldX - size, worldZ);
        if (grid[gx][gz + 1]) carveDoor(world, worldX, worldZ + size);
        if (grid[gx][gz - 1]) carveDoor(world, worldX, worldZ - size);
    }
    
    private static void connectRoomToHall(World world, boolean[][] grid, int gx, int gz, int center) {
        int worldX = (gx - center) * CELL_SIZE;
        int worldZ = (gz - center) * CELL_SIZE;

        if (grid[gx + 1][gz]) carveDoor(world, worldX + 5, worldZ);
        if (grid[gx - 1][gz]) carveDoor(world, worldX - 5, worldZ);
        if (grid[gx][gz + 1]) carveDoor(world, worldX, worldZ + 5);
        if (grid[gx][gz - 1]) carveDoor(world, worldX, worldZ - 5);
    }
    
    private static void carveDoor(World world, int x, int z) {
        for (int y = 1; y <= 3; y++) {
            world.setBlock(x, baseY + y, z, 0);
        }
    }

    private static void generateColumnRoom(World world, int cx, int cz) {
    	int size = 24;
        int height = 3;
        
        generateStandardRoom(world, cx, cz, size);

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
                            world.setBlock(worldX, baseY + y, worldZ, Block.NoiseGemTile.blockID);
                        }
                    }
                }
            }

            rowIndex++;
        }
    }

    private static void generateStandardRoom(World world, int cx, int cz, int size) {
        int height = 3;
        for (int x = -size; x <= size; x++) {
            for (int z = -size; z <= size; z++) {

                int worldX = cx + x;
                int worldZ = cz + z;

                boolean isWall = (x <= -size || x >= size || z <= -size || z >= size);

                setBlock(world, worldX, baseY, worldZ, Block.NoiseGemTile.blockID);

                for (int y = 1; y <= height; y++) {

                    if (isWall) {
                    	setBlock(world, worldX, baseY + y, worldZ, Block.NoiseGemTile.blockID);
                    } else {
                        world.setBlock(worldX, baseY + y, worldZ, Block.BlueBlock.blockID);
                    }
                }

                if (x % 4 == 0 && z % 4 == 0) {
                	setBlock(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemLight.blockID);
                } else {
                	setBlock(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemTile.blockID);
                }
            }
        }
        
        int outer = 2;

        for (int x = -size - outer; x <= size + outer; x++) {
            for (int z = -size - outer; z <= size + outer; z++) {

                int worldX = cx + x;
                int worldZ = cz + z;

                boolean outside =
                    (x < -size || x > size || z < -size || z > size);

                if (!outside) continue;

                for (int y = 1; y <= height; y++) {
                    setBlock(world, worldX, baseY + y, worldZ, Block.NoiseGemTile.blockID);
                }

                setBlock(world, worldX, baseY + height + 1, worldZ, Block.NoiseGemTile.blockID);
            }
        }
    }

    private static void setBlock(World world, int x, int y, int z, int id) {
        if (world.getBlockId(x, y, z) != Block.BlueBlock.blockID) {
            world.setBlock(x, y, z, id);
        }
    }

    private static void cleanup(World world, boolean[][] grid, int center) {
        for (int gx = 0; gx < grid.length; gx++) {
            for (int gz = 0; gz < grid.length; gz++) {
                if (grid[gx][gz]) {
                    int worldX = (gx - center) * CELL_SIZE;
                    int worldZ = (gz - center) * CELL_SIZE;
                    
                    for (int x = worldX - 48; x <= worldX + 48; x++) {
                        for (int z = worldZ - 48; z <= worldZ + 48; z++) {
                            for (int y = baseY + 1; y <= baseY + 5; y++) {
                                if (world.getBlockId(x, y, z) == Block.BlueBlock.blockID) {
                                    world.setBlock(x, y, z, 0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
