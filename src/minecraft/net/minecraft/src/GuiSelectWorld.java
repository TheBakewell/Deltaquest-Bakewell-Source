package net.minecraft.src;

import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiDeleteWorld;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.PlayerControllerSP;
import net.minecraft.src.World;

public class GuiSelectWorld extends GuiScreen {

   protected GuiScreen parentScreen;
   protected String screenTitle = "Select world";
   private boolean selected = false;


   public GuiSelectWorld(GuiScreen var1) {
      this.parentScreen = var1;
   }
   
   public int getWorldNumber(int slotId) {
	    return slotId + 1 + ((worldpagecurrent - 1) * 5);
   }
   
   public int setMaxWorldNumber(int maximum) {
	    worldpagecurrent = maximum;
	    return(1);
   }

   public void initGui() {
	  this.controlList.clear();
      File var1 = Minecraft.getMinecraftDir();

      for(int var2 = 0; var2 < 5; ++var2) {
         NBTTagCompound var3 = World.getLevelData(var1, "World" + (var2 + 1 + ((worldpagecurrent - 1) * 5)));
         if(var3 == null) {
            this.controlList.add(new GuiButton(var2, this.width / 2 - 100, this.height / 6 + 24 * var2, 200, "- empty -"));
         } else {
            String var4 = "World " + (var2 + 1 + ((worldpagecurrent - 1) * 5));
            long var5 = var3.getLong("SizeOnDisk");
            var4 = var4 + " (" + (float)(var5 / 1024L * 100L / 1024L) / 100.0F + " MB)";
            this.controlList.add(new GuiButton(var2, this.width / 2 - 100, this.height / 6 + 24 * var2, 200, var4));
         }
      }

      this.initButtons();
   }

   protected String getSaveName(int slotId) {
	    File dir = Minecraft.getMinecraftDir();
	    int worldNum = getWorldNumber(slotId);
	    return World.getLevelData(dir, "World" + worldNum) != null? "World" + worldNum: null;
	}
   
   public void initButtons() {
	  this.controlList.add(new GuiButton(191, this.width / 2 + 125, this.height / 6 + 120 + 12, 100, ">>"));
	  this.controlList.add(new GuiButton(192, this.width / 2 - 225, this.height / 6 + 120 + 12, 100, "<<"));
      this.controlList.add(new GuiButton(5, this.width / 2 - 100, this.height / 6 + 120 + 12, 200, "Delete world..."));
      this.controlList.add(new GuiButton(6, this.width / 2 - 100, this.height / 6 + 168, 200, "Cancel"));
   }
   
   public int worldmaximumpages = 4;
   public int worldpagecurrent = 1;
   
   protected void actionPerformed(GuiButton var1) {
      if(var1.enabled) {
         if(var1.id < 5) {
        	 this.selectWorld(getWorldNumber(var1.id));
         } else if(var1.id == 5) {
            this.mc.displayGuiScreen(new GuiDeleteWorld(this));
         } else if(var1.id == 6) {
            this.mc.displayGuiScreen(this.parentScreen);
         }

      }
      
      if(var1.id == 191) {
          worldpagecurrent = worldpagecurrent + 1;
          if(worldpagecurrent > worldmaximumpages) {
        	  worldpagecurrent = worldmaximumpages;
          }
      }
      
      if(var1.id == 192) {
    	  worldpagecurrent = worldpagecurrent - 1;
          if(worldpagecurrent < 1) {
        	  worldpagecurrent = 1;
          }
      }
      
      initGui();
   }
      

   public void selectWorld(int var1) {
      this.mc.displayGuiScreen((GuiScreen)null);
      if(!this.selected) {
         this.selected = true;
         this.mc.playerController = new PlayerControllerSP(this.mc);
         this.mc.startWorld("World" + var1);
         this.mc.displayGuiScreen((GuiScreen)null);
      }
   }

   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawCenteredString(this.fontRenderer, this.screenTitle, this.width / 2, 20, 16777215);
      super.drawScreen(var1, var2, var3);
      this.drawCenteredString(this.fontRenderer, "Page "+worldpagecurrent+"/"+worldmaximumpages, this.width / 2, 30, 16777215);
   }
}
