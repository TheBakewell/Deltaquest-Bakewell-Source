package net.minecraft.src;

import java.io.File;
import java.util.List;
import org.lwjgl.input.Keyboard;

import net.minecraft.client.Minecraft;
import net.minecraft.src.Block;
import net.minecraft.src.Entity;
import net.minecraft.src.EntityArrow;
import net.minecraft.src.EntityItem;
import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntityMob;
import net.minecraft.src.IInventory;
import net.minecraft.src.InventoryPlayer;
import net.minecraft.src.Item;
import net.minecraft.src.ItemStack;
import net.minecraft.src.Material;
import net.minecraft.src.MathHelper;
import net.minecraft.src.NBTTagCompound;
import net.minecraft.src.NBTTagList;
import net.minecraft.src.TileEntityFurnace;
import net.minecraft.src.TileEntitySign;
import net.minecraft.src.World;
import net.minecraft.src.SoundManager;

public class EntityPlayer extends EntityLiving {

   public InventoryPlayer inventory = new InventoryPlayer(this);
   public byte unusedMiningCooldown = 0;
   public int score = 0;
   public float prevCameraYaw;
   public float cameraYaw;
   public boolean isSwinging = false;
   public int swingProgressInt = 0;
   public String username;
   private int damageRemainder = 0;
   int jumpboostenable = 1;
   public boolean rWasDown = false;
   public boolean bWasDown = false;
   public static boolean rFallDamageOff = false;
   private Minecraft mc;
   
   private boolean flybake = false;

   public EntityPlayer(World var1) {
      super(var1);
      this.yOffset = 1.62F;
      this.setLocationAndAngles((double)var1.spawnX + 0.5D, (double)(var1.spawnY + 1), (double)var1.spawnZ + 0.5D, 0.0F, 0.0F);
      this.health = 20;
      this.entityType = "humanoid";
      this.unusedRotation = 180.0F;
      this.fireResistance = 20;
      this.texture = "/char.png";
   }

   public void updateRidden() {
      super.updateRidden();
      this.prevCameraYaw = this.cameraYaw;
      this.cameraYaw = 0.0F;
   }

   public void preparePlayerToSpawn() {
      this.yOffset = 1.62F;
      this.setSize(0.6F, 1.8F);
      super.preparePlayerToSpawn();
      this.health = 20;
      this.deathTime = 0;
   }

   protected void updateEntityActionState() {
      if(this.isSwinging) {
         ++this.swingProgressInt;
         if(this.swingProgressInt == 8) {
            this.swingProgressInt = 0;
            this.isSwinging = false;
         }
      } else {
         this.swingProgressInt = 0;
      }

      this.swingProgress = (float)this.swingProgressInt / 8.0F;
   }

   public void onLivingUpdate() {
	  if (!AdminspaceMonitorLinks.loaded && worldObj != null) {
		 AdminspaceMonitorLinks.load(worldObj);
	  }
      if(this.worldObj.difficultySetting == 0 && this.health < 20 && this.ticksExisted % 20 * 4 == 0) {
         this.heal(1);
      }
      AdminspaceMonitorLogic.update(this);

      this.inventory.decrementAnimations();
      this.prevCameraYaw = this.cameraYaw;
      super.onLivingUpdate();
      float var1 = MathHelper.sqrt_double(this.motionX * this.motionX + this.motionZ * this.motionZ);
      float var2 = (float)Math.atan(-this.motionY * 0.20000000298023224D) * 15.0F;
      if(var1 > 0.1F) {
         var1 = 0.1F;
      }

      if(!this.onGround || this.health <= 0) {
    	 if(this.rFallDamageOff && this.onGround) {
    		 this.rFallDamageOff = false;
    	 }
         var1 = 0.0F;
      }

      if(this.onGround || this.health <= 0) {
         var2 = 0.0F;
      }

      this.cameraYaw += (var1 - this.cameraYaw) * 0.4F;
      this.cameraPitch += (var2 - this.cameraPitch) * 0.8F;
      if(this.health > 0) {
         List var3 = this.worldObj.getEntitiesWithinAABBExcludingEntity(this, this.boundingBox.expand(1.0D, 0.0D, 1.0D));
         if(var3 != null) {
            for(int var4 = 0; var4 < var3.size(); ++var4) {
               this.collideWithPlayer((Entity)var3.get(var4));
            }
         }
      }
      
      if (EntityPlayerSP.barLevel == 0) {
    	  jumpboostenable = 0;
      } else {
    	  jumpboostenable = 1;
      }
      
      boolean rDown = Keyboard.isKeyDown(Keyboard.KEY_R);

      if (rDown && !rWasDown) {
          
          if (jumpboostenable == 1) {
        	  rFallDamageOff = true;
              giveSpeedBoost(this);
          }
      }
      
      rWasDown = rDown;
      
      /*
      if (this.username.equals("Bakewell13")) {
          
    	  if(Keyboard.isKeyDown(Keyboard.KEY_K) && !this.worldObj.multiplayerWorld) {
        	  this.worldObj.setWorldTime(this.worldObj.worldTime + 40);
          } else if(Keyboard.isKeyDown(Keyboard.KEY_J) && !this.worldObj.multiplayerWorld) {
        	  this.worldObj.setWorldTime(this.worldObj.worldTime - 40);
          }
    	  
          if(flybake == true) {
        	  if (Keyboard.isKeyDown(Keyboard.KEY_W) || Keyboard.isKeyDown(Keyboard.KEY_A) || Keyboard.isKeyDown(Keyboard.KEY_S) || Keyboard.isKeyDown(Keyboard.KEY_D)) {
        		  this.motionX *= 1.1;
            	  this.motionZ *= 1.1;
        	  } else {
        		  this.motionX *= 0.85;
            	  this.motionZ *= 0.85;
        	  }
        	  
        	  if (Keyboard.isKeyDown(Keyboard.KEY_V)) {
        		  rFallDamageOff = true;
            	  this.motionY = 0.5;
        	  } else if (Keyboard.isKeyDown(Keyboard.KEY_C)) {
        		  rFallDamageOff = true;
            	  this.motionY = -0.5;
        	  } else {
        		  this.motionY = 0;
        	  }
    	  }
          
          if (Keyboard.isKeyDown(Keyboard.KEY_B) && !bWasDown) {
        	  if(flybake == true) {
        		  flybake = false;
        	  } else if (flybake == false) {
        		  flybake = true;
        	  }
          }
          bWasDown = Keyboard.isKeyDown(Keyboard.KEY_B);
      }
      */
   }
   

   private void collideWithPlayer(Entity var1) {
      var1.onCollideWithPlayer(this);
   }

   public int getScore() {
      return this.score;
   }

   public void onDeath(Entity var1) {
      this.setSize(0.2F, 0.2F);
      this.setPosition(this.posX, this.posY, this.posZ);
      this.motionY = 0.10000000149011612D;
      if(this.username.equals("Notch")) {
         this.dropPlayerItemWithRandomChoice(new ItemStack(Item.appleRed, 1), true);
      }

      this.inventory.dropAllItems();
      if(var1 != null) {
         this.motionX = (double)(-MathHelper.cos((this.attackedAtYaw + this.rotationYaw) * 3.1415927F / 180.0F) * 0.1F);
         this.motionZ = (double)(-MathHelper.sin((this.attackedAtYaw + this.rotationYaw) * 3.1415927F / 180.0F) * 0.1F);
      } else {
         this.motionX = this.motionZ = 0.0D;
      }

      this.yOffset = 0.1F;
   }

   public void addToPlayerScore(Entity var1, int var2) {
      this.score += var2;
   }

   public void dropPlayerItem(ItemStack var1) {
      this.dropPlayerItemWithRandomChoice(var1, false);
   }

   public void dropPlayerItemWithRandomChoice(ItemStack var1, boolean var2) {
      if(var1 != null) {
         EntityItem var3 = new EntityItem(this.worldObj, this.posX, this.posY - 0.30000001192092896D + (double)this.getEyeHeight(), this.posZ, var1);
         var3.delayBeforeCanPickup = 40;
         float var4 = 0.1F;
         float var5;
         if(var2) {
            var5 = this.rand.nextFloat() * 0.5F;
            float var6 = this.rand.nextFloat() * 3.1415927F * 2.0F;
            var3.motionX = (double)(-MathHelper.sin(var6) * var5);
            var3.motionZ = (double)(MathHelper.cos(var6) * var5);
            var3.motionY = 0.20000000298023224D;
         } else {
            var4 = 0.3F;
            var3.motionX = (double)(-MathHelper.sin(this.rotationYaw / 180.0F * 3.1415927F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.1415927F) * var4);
            var3.motionZ = (double)(MathHelper.cos(this.rotationYaw / 180.0F * 3.1415927F) * MathHelper.cos(this.rotationPitch / 180.0F * 3.1415927F) * var4);
            var3.motionY = (double)(-MathHelper.sin(this.rotationPitch / 180.0F * 3.1415927F) * var4 + 0.1F);
            var4 = 0.02F;
            var5 = this.rand.nextFloat() * 3.1415927F * 2.0F;
            var4 *= this.rand.nextFloat();
            var3.motionX += Math.cos((double)var5) * (double)var4;
            var3.motionY += (double)((this.rand.nextFloat() - this.rand.nextFloat()) * 0.1F);
            var3.motionZ += Math.sin((double)var5) * (double)var4;
         }

         this.joinEntityItemWithWorld(var3);
      }
   }

   protected void joinEntityItemWithWorld(EntityItem var1) {
      this.worldObj.spawnEntityInWorld(var1);
   }

   public float getCurrentPlayerStrVsBlock(Block var1) {
      float var2 = this.inventory.getStrVsBlock(var1);
      if(this.isInsideOfMaterial(Material.water)) {
         var2 /= 5.0F;
      }

      if(!this.onGround) {
         var2 /= 5.0F;
      }

      return var2;
   }

   public boolean canHarvestBlock(Block var1) {
      return this.inventory.canHarvestBlock(var1);
   }

   public void readEntityFromNBT(NBTTagCompound var1) {
      super.readEntityFromNBT(var1);
      NBTTagList var2 = var1.getTagList("Inventory");
      this.inventory.readFromNBT(var2);
   }

   public void writeEntityToNBT(NBTTagCompound var1) {
      super.writeEntityToNBT(var1);
      var1.setTag("Inventory", this.inventory.writeToNBT(new NBTTagList()));
   }

   public void displayGUIChest(IInventory var1) {}

   public void displayWorkbenchGUI() {}

   public void onItemPickup(Entity var1, int var2) {}

   protected float getEyeHeight() {
      return 0.12F;
   }

   public boolean attackEntityFrom(Entity var1, int var2) {
      this.entityAge = 0;
      if(this.health <= 0) {
         return false;
      } else if((float)this.heartsLife > (float)this.heartsHalvesLife / 2.0F) {
         return false;
      } else {
         if(var1 instanceof EntityMob || var1 instanceof EntityArrow) {
            if(this.worldObj.difficultySetting == 0) {
               var2 = 0;
            }

            if(this.worldObj.difficultySetting == 1) {
               var2 = var2 / 3 + 1;
            }

            if(this.worldObj.difficultySetting == 3) {
               var2 = var2 * 3 / 2;
            }
         }

         int var3 = 25 - this.inventory.getTotalArmorValue();
         int var4 = var2 * var3 + this.damageRemainder;
         this.inventory.damageArmor(var2);
         var2 = var4 / 25;
         this.damageRemainder = var4 % 25;
         return var2 == 0?false:super.attackEntityFrom(var1, var2);
      }
   }

   public void displayGUIFurnace(TileEntityFurnace var1) {}

   public void displayGUIEditSign(TileEntitySign var1) {}

   public void interactWithEntity(Entity var1) {}

   public ItemStack getCurrentEquippedItem() {
      return this.inventory.getCurrentItem();
   }

   public void destroyCurrentEquippedItem() {
      this.inventory.setInventorySlotContents(this.inventory.currentItem, (ItemStack)null);
   }

   public double getYOffset() {
      return (double)(this.yOffset - 0.5F);
   }

   public void swingItem() {
      this.swingProgressInt = -1;
      this.isSwinging = true;
   }
   
   private int superboost = 1;
   
   public void giveSpeedBoost(EntityPlayer player) {
	    this.worldObj.playSoundAtEntity(this, "modded.jbs", 1.0F, 1.0F);
	   
	    double vx = player.motionX;
	    double vz = player.motionZ;
	    
	    if (EntityPlayerSP.barLevel == 4) {
	    	superboost = 2;
	    } else {
	    	superboost = 1;
	    }
	    
	    double speed = Math.sqrt(vx*vx + vz*vz);

	    if (speed > 0.01) {
	    	double nx = vx / speed;
		    double nz = vz / speed;
		    
		    player.motionX += nx * 1.2;
		    player.motionZ += nz * 1.2;
		    
		    player.motionX *= 1.025 * superboost;
		    player.motionZ *= 1.025 * superboost;
	    }
	    
	    //player.distanceWalkedModified = 0.0F;
	    //player.nextStepDistance = 0;
	    
	    if (player.motionY > 0.0) {
	        player.motionY += 0.4F;
	        player.motionY *= 1.05 * superboost;
	    } else if(player.motionY < 0.0) {
	    	player.motionY -= 0.4F;
	        player.motionY *= 1.05 * superboost;
	    }
	    
	    if (player.motionY > 0.2 || player.motionY < -0.2 || Math.abs(speed) > 0.1) {
	    	if (superboost == 2) {
	    		EntityPlayerSP.setBarLevel(0);
	    	} else {
	    		EntityPlayerSP.setBarLevel(EntityPlayerSP.barLevel - 1);
	    	}
	    }
	}
   
}
