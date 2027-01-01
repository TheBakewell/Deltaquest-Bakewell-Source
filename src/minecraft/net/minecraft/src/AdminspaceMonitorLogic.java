package net.minecraft.src;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.minecraft.client.Minecraft;

public class AdminspaceMonitorLogic {
    private static final int STARE_TIME = 40;
    private static final int COOLDOWN_TIME = 20;
    private Minecraft mc;
    public static EntityPlayer temp_player_static;

    private static Map<EntityPlayer, Integer> stareTicks = new HashMap<EntityPlayer, Integer>();

    private static Map<EntityPlayer, Integer> cooldown = new HashMap<EntityPlayer, Integer>();

    public static void update(EntityPlayer player) {
        World world = player.worldObj;
        if (world == null || world.multiplayerWorld) return;

        Integer cd = cooldown.get(player);
        if (cd != null && player.ticksExisted < cd) return;

        int[] hit = getLookedAtMonitor(player);
        if (hit == null) {
            stareTicks.remove(player);
            return;
        }

        Integer ticks = stareTicks.get(player);
        ticks = (ticks == null) ? 1 : ticks + 1;
        stareTicks.put(player, ticks);

        if (ticks >= STARE_TIME) {
            stareTicks.remove(player);
            cooldown.put(player, player.ticksExisted + COOLDOWN_TIME);
            teleport(player, hit[0], hit[1], hit[2]);
        }
    }

    private static int[] getLookedAtMonitor(EntityPlayer player) {
        World world = player.worldObj;

        double eyeX = player.posX;
        double eyeY = player.posY + 1.62D;
        double eyeZ = player.posZ;

        float yaw = player.rotationYaw;
        float pitch = player.rotationPitch;

        double lookX = -Math.sin(yaw * Math.PI / 180.0D) * Math.cos(pitch * Math.PI / 180.0D);
        double lookY = -Math.sin(pitch * Math.PI / 180.0D);
        double lookZ = Math.cos(yaw * Math.PI / 180.0D) * Math.cos(pitch * Math.PI / 180.0D);

        int px = (int) Math.floor(player.posX);
        int py = (int) Math.floor(player.posY);
        int pz = (int) Math.floor(player.posZ);
        
        for (int x = px - 2; x <= px + 2; x++) {
            for (int y = py - 2; y <= py + 3; y++) {
                for (int z = pz - 2; z <= pz + 2; z++) {

                    int id = world.getBlockId(x, y, z);
                    if (id != Block.AdminspaceMonitor.blockID) continue;
                    
                    double bx = (x + 0.5D) - eyeX;
                    double by = (y + 2.0D) - eyeY;
                    double bz = (z + 0.5D) - eyeZ;

                    double dist = Math.sqrt(bx*bx + by*by + bz*bz);
                    if (dist > 2.0D) continue;

                    bx /= dist;
                    by /= dist;
                    bz /= dist;

                    double dot = lookX*bx + lookY*by + lookZ*bz;
                    
                    if (dot > 0.93D) {
                        return new int[]{x, y, z};
                    }
                }
            }
        }
        return null;
    }
    
    private static void teleport(EntityPlayer player, int srcX, int srcY, int srcZ) {
    	temp_player_static = player;
    	World world = player.worldObj;
    	
    	double offX = player.posX - (srcX + 0.5D);
    	double offY = player.posY - srcY;
    	double offZ = player.posZ - (srcZ + 0.5D);
    	
    	int meta = world.getBlockMetadata(srcX, srcY, srcZ);
    	
    	int[] dest = AdminspaceMonitorLinks.getLinked(srcX, srcY, srcZ);
    	
    	if (world.levelName.equals("World21")) {
            if (meta >= 1 && meta <= 12) {
                AAVersiontextIngame.ShowMonitorText("Accessing World " + meta + "...");
                ModdedAudioInit.mc_static.startWorld("World" + meta); 
                return;
            }
        }
    	
        if (meta == 15) {
        	AAVersiontextIngame.ShowMonitorText("Accessing Sky 4...");
            jumpToAdminspace(ModdedAudioInit.mc_static, player);
            player.setPosition(0, 37, 0);
            return;
        }
        
    	if (dest == null) {
    		AAVersiontextIngame.ShowMonitorText("Monitor is not linked.");
    		return;
    	}
    	
    	if(AAModCreationSettings.TeleportsRequirePower == true) {
    		if(world.getBlockId(srcX, srcY - 2, srcZ) != Block.RedstoneCoreActive.blockID) {
        		AAVersiontextIngame.ShowMonitorText("Monitor is not powered. Check if the redstone core under the monitor is powered");
        		return;
        	}
        	
        	if(world.getBlockId(dest[0], dest[1] - 2, dest[2]) != Block.RedstoneCoreActive.blockID) {
        		AAVersiontextIngame.ShowMonitorText("Exit monitor is not powered. Check if the redstone core under that monitor is powered");
        		return;
        	}
    	}
    	
    	player.setPosition(dest[0] + 0.5D + offX, dest[1] + offY, dest[2] + 0.5D + offZ);
    }


    private static void jumpToAdminspace(Minecraft mc, EntityPlayer player) {
        mc.startWorld("World21");

        int surfaceY = mc.theWorld.getHeightValue(0, 0);
        player.setPositionAndRotation(0.5D, 37D, 0.5D, player.rotationYaw, 0.0F);
        
    }
}
