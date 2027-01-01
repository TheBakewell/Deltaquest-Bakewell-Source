package net.minecraft.src;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import net.minecraft.client.Minecraft;

public class LANServerExtractor {
	
    public static void extractServerAsset(String internalPath, String targetName) {
        File savesDir = new File(Minecraft.getMinecraftDir(), "saves");
        
        if (!savesDir.exists()) {
            savesDir.mkdirs();
        }

        File targetFile = new File(savesDir, targetName);

        if (!targetFile.exists()) {
            try {
                InputStream input = LANServerExtractor.class.getResourceAsStream(internalPath);
                if (input != null) {
                    FileOutputStream output = new FileOutputStream(targetFile);
                    byte[] buffer = new byte[1024];
                    int length;
                    while ((length = input.read(buffer)) > 0) {
                        output.write(buffer, 0, length);
                    }
                    output.close();
                    input.close();
                    System.out.println("Extracted Server Asset to: " + targetFile.getAbsolutePath());
                } else {
                    System.out.println("CRITICAL: Could not find " + internalPath + " in Client JAR!");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void prepareServerFolder() {
        extractServerAsset("/server_assets/minecraft_server.jar", "minecraft_server.jar");
        extractServerAsset("/server_assets/server.properties", "server.properties");
        extractServerAsset("/server_assets/ops.txt", "ops.txt");
        extractServerAsset("/server_assets/banned-ips.txt", "banned-ips.txt");
        extractServerAsset("/server_assets/banned-players.txt", "banned-players.txt");
    }
}