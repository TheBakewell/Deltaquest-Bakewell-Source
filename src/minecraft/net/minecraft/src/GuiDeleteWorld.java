package net.minecraft.src;

import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiSelectWorld;
import net.minecraft.src.GuiYesNo;
import net.minecraft.src.World;

public class GuiDeleteWorld extends GuiSelectWorld {

   public GuiDeleteWorld(GuiScreen var1) {
      super(var1);
      this.screenTitle = "Delete world";
   }

   public void initButtons() {
	    this.controlList.add(new GuiButton(192, this.width / 2 - 225, this.height / 6 + 120 + 12, 100, "<<"));
	    this.controlList.add(new GuiButton(191, this.width / 2 + 125, this.height / 6 + 120 + 12, 100, ">>"));
	    
	    this.controlList.add(new GuiButton(6, this.width / 2 - 100, this.height / 6 + 168, 200, "Cancel"));
	}

   public void actionPerformed(GuiButton button) {
	    if (button.id == 191) {
	        worldpagecurrent++;
	        if (worldpagecurrent > worldmaximumpages) {
	            worldpagecurrent = worldmaximumpages;
	        }
	        this.initGui();
	        return;
	    }

	    if (button.id == 192) {
	        worldpagecurrent--;
	        if (worldpagecurrent < 1) {
	            worldpagecurrent = 1;
	        }
	        this.initGui();
	        return;
	    }
	    
	    if (button.id < 5) {
	        this.selectWorld(button.id);
	        return;
	    }
	    
	    if (button.id == 6) {
	        this.mc.displayGuiScreen(this.parentScreen);
	    }
	}
   
   public void selectWorld(int var1) {
	   String worldName = this.getSaveName(var1);
	   int worldNumber = getWorldNumber(var1);
	   this.mc.displayGuiScreen(new GuiYesNo(this,"Are you sure you want to delete this world?","'" + worldName + "' will be lost forever!",worldNumber));

   }

   public void deleteWorld(boolean var1, int var2) {
      if(var1) {
         File dir = Minecraft.getMinecraftDir();
         World.deleteWorld(dir, "World" + var2);
      }

      this.mc.displayGuiScreen(this.parentScreen);
   }
}
