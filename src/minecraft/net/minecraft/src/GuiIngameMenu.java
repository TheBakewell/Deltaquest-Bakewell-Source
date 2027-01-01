package net.minecraft.src;

import java.io.OutputStream;

import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiMainMenu;
import net.minecraft.src.GuiOptions;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiLanServer;
import net.minecraft.src.MathHelper;
import net.minecraft.src.World;

public class GuiIngameMenu extends GuiScreen {

   private int updateCounter2 = 0;
   private int updateCounter = 0;
   String[] logoBlockLayers = new String[]{"***  *** *   ***  * ", "*  * *   *    *  * *", "*  * *** *    *  ***", "*  * *   *    *  * *", "***  *** **** *  * *"};
   private LogoEffectRandomizer[][] logoEffects;


   public void initGui() {
      this.updateCounter2 = 0;
      this.controlList.clear();
      this.controlList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 120, 200, "Save and quit to title"));
      
      
      this.controlList.add(new GuiButton(4, this.width / 2 - 100, this.height / 4 + 37, 200, "Back to game"));
      this.controlList.add(new GuiButton(5, this.width / 2 - 100, this.height / 4 + 61, 200, "Open to LAN"));
      this.controlList.add(new GuiButton(3, this.width / 2, this.height / 4 + 85, 100, "Addons"));
      this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 85, 100, "Config"));
      if(this.mc.isMultiplayerWorld()) {
          ((GuiButton)this.controlList.get(0)).displayString = "Disconnect";
          GuiButton lanButton = (GuiButton)this.controlList.get(2);
          lanButton.displayString = "Close LAN server";
          LANServerPropertiesManager.loadOps();
          String currentName = this.mc.session.username;
          if (!LANServerPropertiesManager.isOp(currentName)) {
              lanButton.enabled = false;
          }
      }
      ((GuiButton)this.controlList.get(3)).enabled = false;
      ((GuiButton)this.controlList.get(2)).enabled = false;
   }

   protected void actionPerformed(GuiButton var1) {
      if(var1.id == 0) {
         this.mc.displayGuiScreen(new GuiOptions(this, this.mc.options));
      }

      if(var1.id == 1) {
         if(this.mc.isMultiplayerWorld()) {
        	 String currentName = this.mc.session.username;
             if (LANServerPropertiesManager.isOp(currentName)) {
                 stopServerSafely();
             }
             
             this.mc.theWorld.sendQuittingDisconnectingPacket();
         }

         this.mc.changeWorld1((World)null);
         this.mc.displayGuiScreen(new GuiMainMenu());
      }

      if(var1.id == 4) {
         this.mc.displayGuiScreen((GuiScreen)null);
         this.mc.setIngameFocus();
      }
      
      if(var1.id == 5) {
          if(this.mc.isMultiplayerWorld()) {
              stopServerSafely(); 
              this.mc.theWorld.sendQuittingDisconnectingPacket();
              this.mc.changeWorld1((World)null);
              this.mc.displayGuiScreen(new GuiMainMenu());
          } else {
              this.mc.displayGuiScreen(new GuiLanServer(this));
          }
      }

   }

   public void updateScreen() {
      super.updateScreen();
      ++this.updateCounter;
      if(this.logoEffects != null) {
          for(int var1 = 0; var1 < this.logoEffects.length; ++var1) {
             for(int var2 = 0; var2 < this.logoEffects[var1].length; ++var2) {
                this.logoEffects[var1][var2].updateLogoEffects();
             }
          }
       }
   }

   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      this.drawLogo(var3);
      
      boolean var4 = !this.mc.theWorld.saveWorld(this.updateCounter2++);
      if(var4 || this.updateCounter < 20) {
         float var5 = ((float)(this.updateCounter % 10) + var3) / 10.0F;
         var5 = MathHelper.sin(var5 * 3.1415927F * 2.0F) * 0.2F + 0.8F;
         int var6 = (int)(255.0F * var5);
         this.drawString(this.fontRenderer, "Saving level..", 8, this.height - 16, var6 << 16 | var6 << 8 | var6);
      }
      
      super.drawScreen(var1, var2, var3);
   }
   
   private void stopServerSafely() {
	    if (LANServerPropertiesManager.activeServerProcess != null) {
	        try {
	            OutputStream os = LANServerPropertiesManager.activeServerProcess.getOutputStream();
	            os.write("stop\n".getBytes());
	            os.flush();
	            
	            Thread.sleep(2000);
	            
	            if (LANServerPropertiesManager.activeServerProcess.isAlive()) {
	                LANServerPropertiesManager.activeServerProcess.destroy();
	            }
	            LANServerPropertiesManager.activeServerProcess = null;
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
   
   private void drawLogo(float var1) {
		  
		  float blkGap = 0.3F;
		  float blkCellSize = 1.0F + blkGap;
		  float lgoScale = 1.5F;
		  
	      int var3;
	      if(this.logoEffects == null) {
	         this.logoEffects = new LogoEffectRandomizer[this.logoBlockLayers[0].length()][this.logoBlockLayers.length];

	         for(int var2 = 0; var2 < this.logoEffects.length; ++var2) {
	            for(var3 = 0; var3 < this.logoEffects[var2].length; ++var3) {
	               this.logoEffects[var2][var3] = new LogoEffectRandomizer(new GuiMainMenu(), var2, var3);
	            }
	         }
	      }

	      GL11.glMatrixMode(5889 /*GL_PROJECTION*/);
	      GL11.glPushMatrix();
	      GL11.glLoadIdentity();
	      ScaledResolution var14 = new ScaledResolution(this.mc.displayWidth, this.mc.displayHeight);
	      var3 = 120 * var14.scaleFactor;
	      GLU.gluPerspective(70.0F, (float)this.mc.displayWidth / (float)var3, 0.05F, 100.0F);
	      GL11.glViewport(0, this.mc.displayHeight - var3, this.mc.displayWidth, var3);
	      GL11.glMatrixMode(5888 /*GL_MODELVIEW0_ARB*/);
	      GL11.glPushMatrix();
	      GL11.glLoadIdentity();
	      GL11.glDisable(2884 /*GL_CULL_FACE*/);
	      GL11.glCullFace(1029 /*GL_BACK*/);
	      GL11.glDepthMask(true);

	      for(int var4 = 1; var4 < 3; ++var4) {
	         GL11.glPushMatrix();
	         GL11.glTranslatef(0.4F, 0.6F, -12.0F);

	         if(var4 == 1) {
	            GL11.glDisable(3042 /*GL_BLEND*/);
	            GL11.glClear(256);
	         }

	         if(var4 == 2) {
	            GL11.glEnable(3042 /*GL_BLEND*/);
	            GL11.glBlendFunc(768, 1);
	         }

	         GL11.glScalef(lgoScale, -lgoScale, lgoScale);
	         GL11.glRotatef(15.0F, 1.0F, 0.0F, 0.0F);
	         GL11.glScalef(0.89F, 1.0F, 1F);
	         GL11.glTranslatef(-this.logoBlockLayers[0].length() * 0.5F * blkCellSize, -this.logoBlockLayers.length * 0.5F * blkCellSize, 0.0F);
	         GL11.glBindTexture(3553 /*GL_TEXTURE_2D*/, this.mc.renderEngine.getTexture("/terrain.png"));

	         RenderBlocks var5 = new RenderBlocks();

	         for(int var6 = 0; var6 < this.logoBlockLayers.length; ++var6) {
	            for(int var7 = 0; var7 < this.logoBlockLayers[var6].length(); ++var7) {
	               char var8 = this.logoBlockLayers[var6].charAt(var7);
	               if(var8 != 32) {
	                  GL11.glPushMatrix();
	                  float var10 = 0;
	                  float var11 = 1.0F;
	                  float var12 = 1.0F;
	                  float var13 = 0.0F;

	                  GL11.glTranslatef((float)var7 * blkCellSize, (float)var6 * blkCellSize, var10);
	                  GL11.glScalef(var11, var11, var11);
	                  GL11.glRotatef(var13, 0.0F, 1.0F, 0.0F);
	                  var5.renderBlockAsItem(Block.BlueBlock, var12);
	                  GL11.glPopMatrix();
	               }
	            }
	         }

	         GL11.glPopMatrix();
	      }

	      GL11.glDisable(3042 /*GL_BLEND*/);
	      GL11.glMatrixMode(5889 /*GL_PROJECTION*/);
	      GL11.glPopMatrix();
	      GL11.glMatrixMode(5888 /*GL_MODELVIEW0_ARB*/);
	      GL11.glPopMatrix();
	      GL11.glViewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
	      GL11.glEnable(2884 /*GL_CULL_FACE*/);
	   }
}
