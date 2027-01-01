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

public class GuiTerminal extends GuiScreen {

   private GuiScreen parentScreen;
   
   protected String screenTitle = "Patch Notes:";

   public GuiTerminal() {
   }

   public void initGui() {
	  this.controlList.clear();
      this.controlList.add(new GuiButton(100, this.width / 2, this.height / 6 + 120 + 12, 100, "Older"));
      this.controlList.add(new GuiButton(150, this.width / 2 - 100, this.height / 6 + 120 + 12, 100, "Newer"));
      this.controlList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, 200, "Cancel"));
   }
   
   int maximumpages = 3;
   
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

   }

   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRenderer, this.screenTitle, this.width / 2, 50, 16777215);
      super.drawScreen(var1, var2, var3);
      this.drawString(this.fontRenderer, "Page "+pagecurrent+"/"+maximumpages, this.width / 2 - 22, this.height / 4 - 125 + 60 + 36, 16777215);
      if(pagecurrent == maximumpages) {
    	  this.drawCenteredString(this.fontRenderer, "06/12/2025 at 12 AM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.06", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Added patch notes button", this.width / 2, 100, 16777215);
      } else if(pagecurrent == maximumpages - 1) {
    	  this.drawCenteredString(this.fontRenderer, "06/12/2025 at 9 AM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version 1.0.0_DEV-0.07", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "------Added Blocks:", this.width / 2, 100, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Noise Gem Glass", this.width / 2, 110, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Noise Gem Chest", this.width / 2, 120, 16777215);
      } else {
    	  this.drawCenteredString(this.fontRenderer, "DD/MM/YYYY at ROUND_HOUR AM/PM UTC", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Version #.#.#", this.width / 2, 40, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "This page is yet to be written.", this.width / 2, 100, 16777215);
      } 
   }
}
