package net.minecraft.src;


import org.lwjgl.input.Keyboard;

import java.io.File;
import java.util.List;

import net.minecraft.client.Minecraft;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityPickupFX;
import net.minecraft.src.EntityPlayer;
import net.minecraft.src.GuiChest;
import net.minecraft.src.GuiCrafting;
import net.minecraft.src.GuiEditSign;
import net.minecraft.src.GuiFurnace;
import net.minecraft.src.IInventory;
import net.minecraft.src.ItemStack;
import net.minecraft.src.MovementInput;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.Session;
import net.minecraft.src.TileEntityFurnace;
import net.minecraft.src.TileEntitySign;
import net.minecraft.src.World;

public class EntityPlayerSP extends EntityPlayer {

   public MovementInput movementInput;
   private Minecraft mc;


   public void openTerminalGui() {
	    this.mc.displayGuiScreen(new GuiTerminal());
	}
   
   public EntityPlayerSP(Minecraft var1, World var2, Session var3) {
      super(var2);
      this.mc = var1;
      if(var3 != null && var3.username != null && var3.username.length() > 0) {
         this.skinUrl = "http://www.minecraft.net/skin/" + var3.username + ".png";
         System.out.println("Loading texture " + this.skinUrl);
      }

      this.username = var3.username;
   }

   public void updateEntityActionState() {
      super.updateEntityActionState();
      this.moveStrafing = this.movementInput.moveStrafe;
      this.moveForward = this.movementInput.moveForward;
      this.isJumping = this.movementInput.jump;
   }
   
   private static int barTick = 0;
   static int barLevel = 0;
   
   public static void setBarLevel(int level) {
	   barLevel = level;
   }

   static boolean soundsRegistered = false;
   public void onLivingUpdate() {
	   
      this.movementInput.updatePlayerMoveState(this);
      if(this.movementInput.sneak && this.ySize < 0.2F) {
         this.ySize = 0.2F;
      }

      super.onLivingUpdate();
      
      if(Keyboard.isKeyDown(Keyboard.KEY_Y) == true && mc.currentScreen == null) {
      	   displayBlockSelector();
      }
      
      if (barLevel < 4) {
          barTick++;
          
          if (barTick >= 25) {
              barTick = 0;
              barLevel++;
          }
      } else {
    	  barTick = 0;
      }
      
      /*
      if(Keyboard.isKeyDown(Keyboard.KEY_T) && this.mc.isMultiplayerWorld() == false) {
    	  this.mc.displayGuiScreen(new GuiChat());
      }
      */
      
   }

   public void resetPlayerKeyState() {
      this.movementInput.resetKeyState();
   }

   public void handleKeyPress(int var1, boolean var2) {
      this.movementInput.checkKeyForMovementInput(var1, var2);
   }

   public void writeEntityToNBT(NBTTagCompound var1) {
      super.writeEntityToNBT(var1);
      var1.setInteger("Score", this.score);
   }

   public void readEntityFromNBT(NBTTagCompound var1) {
      super.readEntityFromNBT(var1);
      this.score = var1.getInteger("Score");
   }

   public void displayGUIChest(IInventory var1) {
      this.mc.displayGuiScreen(new GuiChest(this.inventory, var1));
   }

   public void displayGUIEditSign(TileEntitySign var1) {
      this.mc.displayGuiScreen(new GuiEditSign(var1));
   }

   public void displayWorkbenchGUI() {
      this.mc.displayGuiScreen(new GuiCrafting(this.inventory));
   }

   public void displayGUIFurnace(TileEntityFurnace var1) {
      this.mc.displayGuiScreen(new GuiFurnace(this.inventory, var1));
   }
   
   public void displayBlockSelector() {
	   this.mc.displayGuiScreen(new GuiBlockSelector());
   }
   
   

   public void attackEntity(Entity var1) {
      int var2 = this.inventory.getDamageVsEntity(var1);
      if(var2 > 0) {
         var1.attackEntityFrom(this, var2);
         ItemStack var3 = this.getCurrentEquippedItem();
         if(var3 != null && var1 instanceof EntityLiving) {
            var3.hitEntity((EntityLiving)var1);
            if(var3.stackSize <= 0) {
               var3.onItemDestroyedByUse(this);
               this.destroyCurrentEquippedItem();
            }
         }
      }

   }

   public void onItemPickup(Entity var1, int var2) {
      this.mc.effectRenderer.addEffect(new EntityPickupFX(this.mc.theWorld, var1, this, -0.5F));
   }

   public int getPlayerArmorValue() {
      return this.inventory.getTotalArmorValue();
   }

   public void interactWithEntity(Entity var1) {
      if(!var1.interact(this)) {
         ItemStack var2 = this.getCurrentEquippedItem();
         if(var2 != null && var1 instanceof EntityLiving) {
            var2.useItemOnEntity((EntityLiving)var1);
            if(var2.stackSize <= 0) {
               var2.onItemDestroyedByUse(this);
               this.destroyCurrentEquippedItem();
            }
         }

      }
   }

   public void sendChatMessage(String var1) {}

   public void onPlayerUpdate() {}

   public boolean isSneaking() {
      return this.movementInput.sneak;
   }
}
