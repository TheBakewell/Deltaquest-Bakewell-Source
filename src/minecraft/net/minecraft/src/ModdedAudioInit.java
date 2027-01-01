package net.minecraft.src;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

import net.minecraft.client.Minecraft;

public class ModdedAudioInit {
	public static Minecraft mc_static;
	private static String SndErr = "";
	private static String MusErr = "";
	private static int MusAmt = 0;
	private static int SndAmt = 0;
	
	private static boolean OnceInit = true;
	
	
	public static void initModdedAudio() {
		if (OnceInit) {
			System.out.println("Initializing Bakewell13's Modded Sound Initializer");
			System.out.println();
			System.out.println("Bakewell13's MSI initialized");
			System.out.println();
		}
	}
	
	public static void initSound(Minecraft mc, String jarPath, String diskPath, String poolPath, boolean reinit) {
		mc_static = mc;
        File gameDir = mc.mcDataDir; 
        File targetFile = new File(gameDir, diskPath);
        
        try {
            
            if (targetFile.getParentFile() != null) {
                targetFile.getParentFile().mkdirs();
            }

            InputStream input = ModdedAudioInit.class.getResourceAsStream(jarPath);
            if (input != null) {
                FileOutputStream output = new FileOutputStream(targetFile);
                byte[] buffer = new byte[1024];
                int length;
                while ((length = input.read(buffer)) > 0) {
                    output.write(buffer, 0, length);
                }
                output.close();
                input.close();
                    //System.out.println("Extracted sound to: " + targetFile.getAbsolutePath());
            }
        } catch (Exception e) {
            e.printStackTrace();
            SndErr = " with ERRORS";
        }
        
        if (targetFile.exists()) {
            mc.sndManager.addSound(poolPath, targetFile);
            SndAmt = SndAmt + 1;
            if(reinit && OnceInit) {
            	System.out.println("   Added Sound: " + poolPath + " as " + poolPath.toLowerCase().replace("/", ".").replace(".ogg", "").replace(".wav", "").replace(".mp3", "") + " at " + targetFile.getAbsolutePath());
            }
        }
    }
	
	public static void initMusic(Minecraft mc, String jarPath, String diskPath, String poolPath) {
	    File gameDir = mc.mcDataDir; 
	    File targetFile = new File(gameDir, diskPath);

	    if (!targetFile.exists() || targetFile.exists()) {
	        try {
	            if (targetFile.getParentFile() != null) {
	                targetFile.getParentFile().mkdirs();
	            }

	            InputStream input = ModdedAudioInit.class.getResourceAsStream(jarPath);
	            if (input != null) {
	                FileOutputStream output = new FileOutputStream(targetFile);
	                byte[] buffer = new byte[1024];
	                int length;
	                while ((length = input.read(buffer)) > 0) {
	                    output.write(buffer, 0, length);
	                }
	                output.close();
	                input.close();
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	            MusErr = " with ERRORS";
	        }
	    }
	    if (targetFile.exists()) {
	        mc.sndManager.addMusic(poolPath, targetFile);
	        MusAmt = MusAmt + 1;
	        if(OnceInit) {
            	System.out.println("   Added Music: " + poolPath + " as " + poolPath.toLowerCase().replace("/", ".").replace(".ogg", "").replace(".wav", "").replace(".mp3", "") + " at " + targetFile.getAbsolutePath());
            }
	    }
	}
	
	public static void finalizeModdedAudio() {
		if (OnceInit) {
			mc_static.sndManager.playSoundFX("modded.orb", 1F, 1F);
			System.out.println();
			System.out.println("Sucessfully Initialized All Modded Sounds" + " (  " + SndAmt + "  ) " + SndErr);
			System.out.println("Sucessfully Initialized All Modded Music" + " (  " + MusAmt + "  ) " + MusErr);
	        System.out.println();
		}
        OnceInit = false;
	}
}
