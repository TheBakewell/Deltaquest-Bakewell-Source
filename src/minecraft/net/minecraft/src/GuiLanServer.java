package net.minecraft.src;

import java.io.File;

import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiMainMenu;
import net.minecraft.src.GuiOptions;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiLanServer;
import net.minecraft.src.MathHelper;
import net.minecraft.src.World;

import net.minecraft.client.Minecraft;

public class GuiLanServer extends GuiScreen {
    private GuiScreen parentScreen;
    
    private String levelName;
    private boolean monstersEnabled;
    private int maxPlayers;
    private int port;

    public GuiLanServer(GuiScreen parent) {
        this.parentScreen = parent;
    }
    
    public void initGui() {
    	LANServerExtractor.prepareServerFolder();
        LANServerPropertiesManager.load();
        this.levelName = this.mc.theWorld.levelName;
        this.monstersEnabled = Boolean.parseBoolean(LANServerPropertiesManager.get("monsters", "false"));
        this.maxPlayers = Integer.parseInt(LANServerPropertiesManager.get("max-players", "20"));
        this.port = Integer.parseInt(LANServerPropertiesManager.get("server-port", "25565"));
        
        this.controlList.clear();
        
        this.controlList.add(new GuiButton(2, this.width / 2 - 100, this.height / 4 + 24, 200, "Monsters: " + (this.monstersEnabled ? "ON" : "OFF")));
        this.controlList.add(new GuiButton(3, this.width / 2 - 100, this.height / 4 + 48, 200, "Port: " + this.port));
        this.controlList.add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 96, 200, "Start Server"));
        this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120, 200, "Cancel"));
    }
    
    protected void actionPerformed(GuiButton button) {
        if (button.id == 0) {
            this.mc.displayGuiScreen(this.parentScreen); 
        }
        if (button.id == 2) {
            this.monstersEnabled = !this.monstersEnabled;
            button.displayString = "Monsters: " + (this.monstersEnabled ? "ON" : "OFF");
        }
        if (button.id == 3) {
            this.port = (this.port == 25565) ? 25566 : 25565; 
            button.displayString = "Port: " + this.port;
        }
        if (button.id == 4) {
            startServerProcess();
            
            this.mc.displayGuiScreen(new GuiMainMenu());
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        this.drawCenteredString(this.fontRenderer, "Host Multiplayer Server", this.width / 2, 40, 0xFFFFFF);
        this.drawCenteredString(this.fontRenderer, this.levelName, this.width / 2, this.height / 4, 0xAA0000);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }
    
    private void startServerProcess() {
        if(this.mc.theWorld != null) {
        	this.mc.theWorld.saveWorld(0);
            this.mc.changeWorld1((World)null);
        }

        LANServerPropertiesManager.set("level-name", this.levelName);
        LANServerPropertiesManager.set("monsters", String.valueOf(this.monstersEnabled));
        LANServerPropertiesManager.set("server-port", String.valueOf(this.port));
        LANServerPropertiesManager.save(); 

        try {
            File savesDir = new File(Minecraft.getMinecraftDir(), "saves");
            String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
            if (System.getProperty("os.name").toLowerCase().contains("win")) javaBin += ".exe";

            ProcessBuilder pb = new ProcessBuilder(
                javaBin, "-Xmx1024M", "-Xms512M", "-jar", "minecraft_server.jar"
            );
            
            pb.directory(savesDir);
            LANServerPropertiesManager.activeServerProcess = pb.start();
            
            System.out.println("Server process started. Waiting to connect...");
            new Thread(new Runnable() {
                public void run() {
                    try {
                        mc.displayGuiScreen(new GuiConnecting(mc, "127.0.0.1", port));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }).start();

        } catch (Exception e) {
        	e.printStackTrace();
            this.mc.displayGuiScreen(new GuiMainMenu());
        }
    }
}