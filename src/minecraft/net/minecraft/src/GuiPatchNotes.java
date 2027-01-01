package net.minecraft.src;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

import net.minecraft.src.GameSettings;
import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiControls;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiSlider;
import net.minecraft.src.GuiSmallButton;

public class GuiPatchNotes extends GuiScreen {

   private GuiScreen parentScreen;
   
   protected String screenTitle = "Patch Notes:";

   public GuiPatchNotes(GuiScreen var1) {
      this.parentScreen = var1;
   }

   public void initGui() {
	  this.controlList.clear();
      this.controlList.add(new GuiButton(100, this.width / 2, this.height / 6 + 120 + 12, 100, "Older"));
      this.controlList.add(new GuiButton(150, this.width / 2 - 100, this.height / 6 + 120 + 12, 100, "Newer"));
      this.controlList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, 200, "Cancel"));
   }
   
   int maximumpages = 19;
   
   private int pagecurrent = 1;

   protected void actionPerformed(GuiButton var1) {
         
         if(var1.id == 100) {
             pagecurrent = pagecurrent + 1;
             if(pagecurrent > maximumpages) {
            	 pagecurrent = maximumpages;
             }
         }
         
         if(var1.id == 150) {
             pagecurrent = pagecurrent - 1;
             if(pagecurrent < 1) {
            	 pagecurrent = 1;
             }
         }
         

         if(var1.id == 200) {
            this.mc.displayGuiScreen(this.parentScreen);
         }

   }

   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRenderer, this.screenTitle, this.width / 2, 50, 16777215);
      super.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRenderer, "Page "+pagecurrent+"/"+maximumpages, this.width / 2, 30, 16777215);
      if(pagecurrent == maximumpages) {
    	  this.drawCenteredString(this.fontRenderer, "06/12/2025 at 12 AM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.06", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Added patch notes button", this.width / 2, 80, 16777215);
      } else if(pagecurrent == maximumpages - 1) {
    	  this.drawCenteredString(this.fontRenderer, "06/12/2025 at 11 AM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.07", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "------Added Blocks:", this.width / 2, 80, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Noise Gem Glass", this.width / 2, 90, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Noise Gem Chest", this.width / 2, 100, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Terminal", this.width / 2, 110, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Plank Tiles", this.width / 2, 120, 16777215);
      } else if(pagecurrent == maximumpages - 2) {
    	  this.drawCenteredString(this.fontRenderer, "06/12/2025 at 12 PM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.08", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "------Added Items:", this.width / 2, 80, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Diamond-Noisegem Axe", this.width / 2, 90, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "------Added Recipes for all blocks introduced in DEV-0.07", this.width / 2, 110, 16777215);
   	  } else if(pagecurrent == maximumpages - 3) {
    	  this.drawCenteredString(this.fontRenderer, "07/12/2025 at 2 AM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.09", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Added more world storage, up to 4 pages.", this.width / 2, 80, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Changed the rendering sorting code", this.width / 2, 90, 16777215);
   	  } else if(pagecurrent == maximumpages - 4) {
    	  this.drawCenteredString(this.fontRenderer, "09/12/2025 at 10 AM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.10", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Added Dev block giver menu", this.width / 2, 80, 16777215);
   	  } else if(pagecurrent == maximumpages - 5) {
   		  this.drawCenteredString(this.fontRenderer, "11/12/2025 at 7 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.11_MULTI", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------REMOVED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Minecarts and anything relating to minecarts", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Terminal", this.width / 2, 100, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 110, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Multiplayer support", this.width / 2, 120, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Hell Bulb", this.width / 2, 130, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Void being spawning ritual (currently sets middle block to Hell Bulb)", this.width / 2, 140, 16777215);
   	  } else if(pagecurrent == maximumpages - 6) {
   		  this.drawCenteredString(this.fontRenderer, "13/12/2025 at 7 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.12", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Adminspace Blocks", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Recipes to the Adminspace Blocks", this.width / 2, 100, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------CHANGED:", this.width / 2, 110, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Block IDs to be 20 less than before", this.width / 2, 120, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Made the version text have _MULTI if in a server", this.width / 2, 130, 16777215);
   	  } else if(pagecurrent == maximumpages - 7) {
   		  this.drawCenteredString(this.fontRenderer, "14/12/2025 at ? ?M UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.13", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Adminspace Monitor Teleportation", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Adminspace Monitor Structure Blocks", this.width / 2, 100, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Coordinates", this.width / 2, 110, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Some other stuff that I forgot", this.width / 2, 130, 16777215);
   	  } else if(pagecurrent == maximumpages - 8) {
   		  this.drawCenteredString(this.fontRenderer, "15/12/2025 at 12 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.14", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Adminspace Monitor Linking for Teleportation", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Adminspace Monitor link saving", this.width / 2, 100, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Gui text for the Linking", this.width / 2, 110, 16777215);
   	  } else if(pagecurrent == maximumpages - 9) {
   		  this.drawCenteredString(this.fontRenderer, "15/12/2025 at 8 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.15", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Advanced Configurations", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "More adminspace blocks and recipes", this.width / 2, 100, 16777215);
   	  } else if(pagecurrent == maximumpages - 10) {
   		  this.drawCenteredString(this.fontRenderer, "23/12/2025 at 4 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.16", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Jump Boost Meter", this.width / 2, 90, 16777215);
   	  } else if(pagecurrent == maximumpages - 11) {
   		  this.drawCenteredString(this.fontRenderer, "24/12/2025 at 9 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.17", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Day & Night Skybox", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Extended Instructions and Information GUI", this.width / 2, 100, 16777215);
   	  } else if(pagecurrent == maximumpages - 12) {
   		  this.drawCenteredString(this.fontRenderer, "29/12/2025 at 2 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.18", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Custom sound support", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Custom music support", this.width / 2, 100, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "The jumpboost jump sound", this.width / 2, 110, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "More than 3 music", this.width / 2, 120, 16777215);
   	  } else if(pagecurrent == maximumpages - 13) {
   		  this.drawCenteredString(this.fontRenderer, "5/1/2026 at 2 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.19", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Coloured Lighting", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Secret Adminspace World", this.width / 2, 100, 16777215);
   	  } else if(pagecurrent == maximumpages - 14) {
   		  this.drawCenteredString(this.fontRenderer, "6/1/2026 at 1 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.20", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Advanced Coloured Lighting", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Made coloured lighting more efficient", this.width / 2, 100, 16777215);
   	  } else if(pagecurrent == maximumpages - 15) {
   		  this.drawCenteredString(this.fontRenderer, "19/1/2026 at 11 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.21", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Password system", this.width / 2, 90, 16777215);
   	  } else if(pagecurrent == maximumpages - 16) {
   		  this.drawCenteredString(this.fontRenderer, "22/3/2026 at 5 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.22", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------ADDED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "LAN server system", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Changed pause menu", this.width / 2, 100, 16777215);
   	  } else if(pagecurrent == maximumpages - 17) {
   		  this.drawCenteredString(this.fontRenderer, "13/12/2026 at 11 AM UTC", this.width / 2, 20, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Version Beta-1.0.0-Pre1", this.width / 2, 40, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "------CHANGED:", this.width / 2, 80, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Main menu", this.width / 2, 90, 16777215);
   		  this.drawCenteredString(this.fontRenderer, "Fixed too many bugs to list, mostly ones that crash.", this.width / 2, 100, 16777215);
   	  } else if(pagecurrent == maximumpages - 18) {
   		  this.drawCenteredString(this.fontRenderer, "13/12/2026 at 6 AM UTC", this.width / 2, 20, 16777215);
 		  this.drawCenteredString(this.fontRenderer, "Version Beta-1.0.0", this.width / 2, 40, 16777215);
 		  this.drawCenteredString(this.fontRenderer, "------CHANGED:", this.width / 2, 80, 16777215);
 		  this.drawCenteredString(this.fontRenderer, "Removed Server stuff until I find a legal way to distribute it", this.width / 2, 90, 16777215);
 		  this.drawCenteredString(this.fontRenderer, "Fixed more bugs", this.width / 2, 100, 16777215);
 		  this.drawCenteredString(this.fontRenderer, "Changed recipe and item texture for the noise gem axe", this.width / 2, 110, 16777215);
   	  } else  {
    	  this.drawCenteredString(this.fontRenderer, "DD/MM/YYYY at ROUND_HOUR AM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version #.#.#", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "This page is yet to be written.", this.width / 2, 100, 16777215);
      } 
   }
}
