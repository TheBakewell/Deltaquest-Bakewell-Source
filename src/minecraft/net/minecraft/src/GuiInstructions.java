package net.minecraft.src;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;

import net.minecraft.src.GameSettings;
import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiControls;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiSlider;
import net.minecraft.src.GuiSmallButton;

public class GuiInstructions extends GuiScreen {

   private GuiScreen parentScreen;
   
   protected String screenTitle = "";

   public GuiInstructions(GuiScreen var1) {
      this.parentScreen = var1;
   }

   public void initGui() {
	  this.controlList.clear();
      this.controlList.add(new GuiButton(100, this.width / 2, this.height / 6 + 120 + 12, 100, ">>"));
      this.controlList.add(new GuiButton(150, this.width / 2 - 100, this.height / 6 + 120 + 12, 100, "<<"));
      this.controlList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, 200, "Cancel"));
   }
   
   
   private int pagecurrent = 1;

   protected void actionPerformed(GuiButton var1) {
         if(var1.id == 100) {
             pagecurrent = pagecurrent + 1;
             if(pagecurrent > 7) {
            	 pagecurrent = 7;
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
      this.drawCenteredString(this.fontRenderer, this.screenTitle, this.width / 2, 20, 16777215);
      super.drawScreen(var1, var2, var3);
      this.drawString(this.fontRenderer, "Page "+pagecurrent+"/7", this.width / 2 - 22, 30, 16777215);
      if(pagecurrent == 1) {
    	  this.drawCenteredString(this.fontRenderer, "Introduction", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Welcome to Deltaquest!", this.width / 2, 50, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Deltaquest is an official branch of", this.width / 2, 60, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Minecraft, a game owned by a sister company", this.width / 2, 70, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "of Grejang - Mojang.", this.width / 2, 80, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "In this game, you can explore an alien-like world", this.width / 2, 90, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "distant from our own reality, you can make tools", this.width / 2, 100, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "an explore your creative side unlike in any other game.", this.width / 2, 110, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "But beware, there is a reason you dont see much", this.width / 2, 120, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "People out here.", this.width / 2, 130, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "THIS IS NOT THE OFFICIAL DELTAQUEST", this.width / 2, 140, 10158080);
    	  this.drawCenteredString(this.fontRenderer, "THIS IS A FAN VERSION OF DELTAQUEST BY 'Bakewell13'", this.width / 2, 150, 10158080);
    	  this.drawCenteredString(this.fontRenderer, "Credits to Mark101 for Deltaquest and TBOTV", this.width / 2, 160, 10158080);
      } else if (pagecurrent == 2) {
    	  this.drawCenteredString(this.fontRenderer, "Contacts", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "These are where you can find the creator of this mod!", this.width / 2, 50, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Youtube: https://www.youtube.com/@TheBakewell", this.width / 2, 70, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Discord: @Themcnaldo", this.width / 2, 90, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "(This page was added so people cannot claim this mod as their own)", this.width / 2, 160, 10158080);
   	  } else if (pagecurrent == 3) {
    	  this.drawCenteredString(this.fontRenderer, "Coloured Lighting", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Details of Coloured Lighting!", this.width / 2, 50, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Warning: Many chunk updates with coloured lighting active is very laggy.", this.width / 2, 70, 10158080);
    	  this.drawCenteredString(this.fontRenderer, "Coloured Lighting can be accessed from in Advanced Options Menu.", this.width / 2, 90, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "If currently in a world when activated, update the chunks or leave and rejoin.", this.width / 2, 100, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "The Coloured Lighting works because of chunk updates.", this.width / 2, 110, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "This may crash your game while active depending on how powerful your computer is.", this.width / 2, 130, 10158080);
   	  } else if (pagecurrent == 7) {
    	  this.drawCenteredString(this.fontRenderer, "Credits", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "Thanks to these people for parts of the mod", this.width / 2, 50, 16777215);
    	  this.drawString(this.fontRenderer, "Mark101: For having original idea for TBoTV", this.width / 2 - 110, 80, 0xAA0000);
    	  this.drawString(this.fontRenderer, "Bakewell13: For making this Recreation", this.width / 2 - 110, 90, 0xFFFFFF);
    	  this.drawString(this.fontRenderer, "Def1ne: For providing a better main menu logo", this.width / 2 - 110, 100, 0xFFFFFF);
   	  } else {
    	  this.drawCenteredString(this.fontRenderer, "N/A", this.width / 2, 20, 16777215);
    	  this.drawCenteredString(this.fontRenderer, "This page is yet to be written.", this.width / 2, 100, 16777215);
      }
   }
}
