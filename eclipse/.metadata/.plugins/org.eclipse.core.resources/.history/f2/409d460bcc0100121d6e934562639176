package net.minecraft.src;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import net.minecraft.client.Minecraft;
import net.minecraft.src.Block;
import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiMultiplayer;
import net.minecraft.src.GuiOptions;
import net.minecraft.src.GuiInstructions;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiSelectWorld;
import net.minecraft.src.LogoEffectRandomizer;
import net.minecraft.src.MathHelper;
import net.minecraft.src.RenderBlocks;
import net.minecraft.src.ScaledResolution;
import net.minecraft.src.Tessellator;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public class GuiMainMenu extends GuiScreen {

   private static final Random rand = new Random();
   String[] logoBlockLayers = new String[]{"***  *** *   ***  * ", "*  * *   *    *  * *", "*  * *** *    *  ***", "*  * *   *    *  * *", "***  *** **** *  * *"};
   private LogoEffectRandomizer[][] logoEffects;
   private float updateCounter = 0.0F;
   private String splashString = "missingno";
   
   private boolean soundsInitialized = false;


   public GuiMainMenu() {
      try {
         ArrayList var1 = new ArrayList();
         BufferedReader var2 = new BufferedReader(new InputStreamReader(GuiMainMenu.class.getResourceAsStream("/title/splashes.txt")));
         String var3 = "";

         while((var3 = var2.readLine()) != null) {
            var3 = var3.trim();
            if(var3.length() > 0) {
               var1.add(var3);
            }
         }

         this.splashString = (String)var1.get(rand.nextInt(var1.size()));
      } catch (Exception var4) {
         ;
      }

   }

   public void updateScreen() {
      ++this.updateCounter;
      if(this.logoEffects != null) {
         for(int var1 = 0; var1 < this.logoEffects.length; ++var1) {
            for(int var2 = 0; var2 < this.logoEffects[var1].length; ++var2) {
               this.logoEffects[var1][var2].updateLogoEffects();
            }
         }
      }

   }

   protected void keyTyped(char var1, int var2) {}

   public void initGui() {
	   
	   
      Calendar var1 = Calendar.getInstance();
      var1.setTime(new Date());
      if(var1.get(2) + 1 == 11 && var1.get(5) == 9) {
         this.splashString = "Happy birthday, ez!";
      } else if(var1.get(2) + 1 == 6 && var1.get(5) == 1) {
         this.splashString = "Happy birthday, Notch!";
      } else if(var1.get(2) + 1 == 12 && var1.get(5) == 24) {
         this.splashString = "Merry X-mas!";
      } else if(var1.get(2) + 1 == 1 && var1.get(5) == 1) {
         this.splashString = "Happy new year!";
      } else if(var1.get(2) + 1 == 10 && var1.get(5) == 24) {
         this.splashString = "Happy Mark101 day!";
      } else if(var1.get(2) + 1 == 12 && var1.get(5) == 3) {
    	 this.splashString = "Began by Bakewell on this very day!";  
      }	else if(var1.get(2) + 1 == 9 && var1.get(5) == 21) {
         this.splashString = "Happy late birthday, Bakewell!";
      } 

      World.publicseed = 0;
      this.controlList.clear();
      this.controlList.add(new GuiButton(1, this.width / 2 - 100, this.height / 4 + 48, 200, "Begin!"));
      this.controlList.add(new GuiButton(2, this.width / 2 - 100, this.height / 4 + 72, 200, "Begin Cooperative Server!"));
      this.controlList.add(new GuiButton(3, this.width / 2, this.height / 4 + 96, 100, "Addons"));
      this.controlList.add(new GuiButton(5, this.width / 2 - 100, this.height / 4 + 120, 90, "Introduction"));
      this.controlList.add(new GuiButton(6, this.width / 2 - 10, this.height / 4 + 120, 20, "P"));
      this.controlList.add(new GuiButton(3, this.width / 2 + 10, this.height / 4 + 120, 90, "Journal"));
      this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 96, 100, "Config"));
      ((GuiButton)this.controlList.get(2)).enabled = false;
      ((GuiButton)this.controlList.get(5)).enabled = false;
      if(this.mc.session == null) {
         ((GuiButton)this.controlList.get(1)).enabled = false;
      }

   }

   protected void actionPerformed(GuiButton var1) {
      if(var1.id == 0) {
         this.mc.displayGuiScreen(new GuiOptions(this, this.mc.options));
      }

      if(var1.id == 1) {
         this.mc.displayGuiScreen(new GuiSelectWorld(this));
      }

      if(var1.id == 2) {
         this.mc.displayGuiScreen(new GuiMultiplayer(this));
      }
      
      if(var1.id == 5) {
          this.mc.displayGuiScreen(new GuiInstructions(this));
      }
      
      if(var1.id == 6) {
          this.mc.displayGuiScreen(new GuiPatchNotes(this));
      }

   }

   public void drawScreen(int var1, int var2, float var3) {
	   
	   if (!soundsInitialized) {
		    ModInitSounds.InitAll(this.mc, true);
		    soundsInitialized = true;
		    if (this.mc.session != null && this.mc.session.username.equals("Bakewell13") && AAModCreationSettings.PassBeenEntered == false && AAModCreationSettings.needPasswordToProceed == true) {
		    	this.mc.displayGuiScreen(new GuiInputTextA(this));
		    }
	   }
	   
      this.drawDefaultBackground();
      Tessellator var4 = Tessellator.instance;
      boolean OLDLOGO = false;
      if (OLDLOGO) {
    	  this.drawLogoOLD1(var3);
      } else {
    	  this.drawLogo(var3);
      }
      GL11.glBindTexture(3553 /*GL_TEXTURE_2D*/, this.mc.renderEngine.getTexture("/gui/logo.png"));
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
      var4.setColorOpaque_I(16777215);
      GL11.glPushMatrix();
      GL11.glTranslatef((float)(this.width / 2 + 90), 70.0F, 0.0F);
      GL11.glRotatef(-20.0F, 0.0F, 0.0F, 1.0F);
      float var5 = 1.8F - MathHelper.abs(MathHelper.sin((float)(System.currentTimeMillis() % 1000L) / 1000.0F * 3.1415927F * 2.0F) * 0.1F);
      var5 = var5 * 100.0F / (float)(this.fontRenderer.getStringWidth(this.splashString) + 32);
      GL11.glScalef(var5, var5, var5);
      this.drawCenteredString(this.fontRenderer, this.splashString, 0, -8, 16776960);
      GL11.glPopMatrix();
      String var6 = "Copyright Grejang Specifications. Do not distribute.";
      this.drawString(this.fontRenderer, var6, this.width - this.fontRenderer.getStringWidth(var6) - 4, this.height - 12, 10158080); //16777215 was white
      long var7 = Runtime.getRuntime().maxMemory();
      long var9 = Runtime.getRuntime().totalMemory();
      long var11 = Runtime.getRuntime().freeMemory();
      long var13 = var7 - var11;
      var6 = "Free memory: " + var13 * 100L / var7 + "% of " + var7 / 1024L / 1024L + "MB";
      //this.drawString(this.fontRenderer, var6, this.width - this.fontRenderer.getStringWidth(var6) - 2, 2, 8421504);
      var6 = "Allocated memory: " + var9 * 100L / var7 + "% (" + var9 / 1024L / 1024L + "MB)";
      //this.drawString(this.fontRenderer, var6, this.width - this.fontRenderer.getStringWidth(var6) - 2, 12, 8421504);
      super.drawScreen(var1, var2, var3);
   }

   private void drawLogoOLD1(float var1) {
	  float blkGap = 0.3F;
	  float blkCellSize = 1.0F + blkGap;
	  float lgoScale = 1.5F;
	  
      int var3;
      if(this.logoEffects == null) {
         this.logoEffects = new LogoEffectRandomizer[this.logoBlockLayers[0].length()][this.logoBlockLayers.length];

         for(int var2 = 0; var2 < this.logoEffects.length; ++var2) {
            for(var3 = 0; var3 < this.logoEffects[var2].length; ++var3) {
               this.logoEffects[var2][var3] = new LogoEffectRandomizer(this, var2, var3);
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

      for(int var4 = 0; var4 < 3; ++var4) {
         GL11.glPushMatrix();
         GL11.glTranslatef(0.4F, 0.6F, -12.0F);
         if(var4 == 0) {
            GL11.glClear(256);
            GL11.glTranslatef(0.0F, -0.4F, 0.0F);
            GL11.glScalef(0.98F, 1.0F, 1.0F);
            GL11.glEnable(3042 /*GL_BLEND*/);
            GL11.glBlendFunc(770, 771);
         }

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
         if(var4 == 0) {
            GL11.glBindTexture(3553 /*GL_TEXTURE_2D*/, this.mc.renderEngine.getTexture("/title/black.png"));
         }

         RenderBlocks var5 = new RenderBlocks();

         for(int var6 = 0; var6 < this.logoBlockLayers.length; ++var6) {
            for(int var7 = 0; var7 < this.logoBlockLayers[var6].length(); ++var7) {
               char var8 = this.logoBlockLayers[var6].charAt(var7);
               if(var8 != 32) {
                  GL11.glPushMatrix();
                  LogoEffectRandomizer var9 = this.logoEffects[var7][var6];
                  float var10 = (float)(var9.prevHeight + (var9.height - var9.prevHeight) * (double)var1);
                  float var11 = 1.0F;
                  float var12 = 1.0F;
                  float var13 = 0.0F;
                  if(var4 == 0) {
                     var11 = var10 * 0.04F + 1.0F;
                     var12 = 1.0F / var11;
                     var10 = 0.0F;
                  }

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
   
   
   private void drawLogo(float var1) {
		int var2;
		if(this.logoEffects == null) {
			this.logoEffects = new LogoEffectRandomizer[this.logoBlockLayers[0].length()][this.logoBlockLayers.length];

			for(int var3 = 0; var3 < this.logoEffects.length; ++var3) {
				for(var2 = 0; var2 < this.logoEffects[var3].length; ++var2) {
					this.logoEffects[var3][var2] = new LogoEffectRandomizer(this, var3, var2);
				}
			}
		}

		GL11.glMatrixMode(GL11.GL_PROJECTION);
		GL11.glPushMatrix();
		GL11.glLoadIdentity();
		ScaledResolution var14 = new ScaledResolution(this.mc.displayWidth, this.mc.displayHeight);
		var2 = 120 * var14.scaleFactor;
		GLU.gluPerspective(70.0F, (float)this.mc.displayWidth / (float)var2, 0.05F, 100.0F);
		GL11.glViewport(0, this.mc.displayHeight - var2, this.mc.displayWidth, var2);
		GL11.glMatrixMode(GL11.GL_MODELVIEW);
		GL11.glPushMatrix();
		GL11.glLoadIdentity();
		GL11.glDisable(GL11.GL_CULL_FACE);
		GL11.glCullFace(GL11.GL_BACK);
		GL11.glDepthMask(true);
		RenderBlocks var4 = new RenderBlocks();

		GL11.glPushMatrix();
		GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
		GL11.glDisable(GL11.GL_BLEND);
		GL11.glTranslatef(2.4F, 0.2F, -14.5F);
		GL11.glScalef(1.0F, -1.0F, 1.0F);
		GL11.glRotatef(15.0F, 1.0F, 0.0F, 0.0F);
		GL11.glScalef(4.2F, 4.0F, 3.0F);
		GL11.glTranslatef(-20.0F * 0.5F, (float)(-this.logoBlockLayers.length) * 0.5F, 0.0F);
		GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.mc.renderEngine.getTexture("/terrain.png"));
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);

		for(int bgRow = 0; bgRow < this.logoBlockLayers.length; ++bgRow) {
			for(int bgCol = 0; bgCol < this.logoBlockLayers[bgRow].length(); ++bgCol) {
				if(this.logoBlockLayers[bgRow].charAt(bgCol) != 32) {
					GL11.glPushMatrix();
					GL11.glTranslatef((float)bgCol * 1.0F, (float)bgRow * 1.0F, 0.0F);
					var4.renderBlockAsItem(Block.DarkBurpleBlock, 1.0F);
					GL11.glPopMatrix();
				}
			}
		}
		GL11.glPopMatrix();
		
		for(int var5 = 0; var5 < 3; ++var5) {
			GL11.glPushMatrix();
			GL11.glTranslatef(2.4F, 0.6F, -12.0F);
			if(var5 == 0) {
				GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
				GL11.glTranslatef(0.0F, -0.4F, 0.0F);
				GL11.glScalef(0.98F, 1.0F, 1.0F);
				GL11.glEnable(GL11.GL_BLEND);
				GL11.glBlendFunc(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA);
			}

			if(var5 == 1) {
				GL11.glDisable(GL11.GL_BLEND);
				GL11.glClear(GL11.GL_DEPTH_BUFFER_BIT);
			}

			if(var5 == 2) {
				GL11.glEnable(GL11.GL_BLEND);
				GL11.glBlendFunc(GL11.GL_SRC_COLOR, GL11.GL_ONE);
			}

			GL11.glScalef(1.0F, -1.0F, 1.0F);
			GL11.glRotatef(15.0F, 1.0F, 0.0F, 0.0F);
			GL11.glScalef(1.6F, 1.5F, 1.5F);
			GL11.glTranslatef(-20.0F * 0.5F * 1.3F, (float)(-this.logoBlockLayers.length) * 0.5F * 1.3F, 0.0F);
			GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.mc.renderEngine.getTexture("/terrain.png"));
			if(var5 == 0) {
				GL11.glBindTexture(GL11.GL_TEXTURE_2D, this.mc.renderEngine.getTexture("/title/black.png"));
			} else {
				GL11.glColor4f(0.0F, 1.0F, 1.0F, 1.0F);
			}

			for(int var6 = 0; var6 < this.logoBlockLayers.length; ++var6) {
				for(int var7 = 0; var7 < this.logoBlockLayers[var6].length(); ++var7) {
					char var8 = this.logoBlockLayers[var6].charAt(var7);
					if(var8 != 32) {
						GL11.glPushMatrix();
						LogoEffectRandomizer var9 = this.logoEffects[var7][var6];
						float var10 = (float)(var9.prevHeight + (var9.height - var9.prevHeight) * (double)var1);
						float var11 = 1.0F;
						float var12 = 1.0F;
						float var13 = 0.0F;
						if(var5 == 0) {
							var11 = var10 * 0.04F + 1.0F;
							var12 = 1.0F / var11;
							var10 = 0.0F;
						}

						GL11.glTranslatef((float)var7 * 1.18F, (float)var6 * 1.18F, var10);
						GL11.glScalef(var11, var11, var11);
						GL11.glRotatef(var13, 0.0F, 1.0F, 0.0F);
						var4.renderBlockAsItem(Block.BlueBlock, var12);
						GL11.glPopMatrix();
					}
				}
			}

			GL11.glPopMatrix();
		}

		GL11.glDisable(GL11.GL_BLEND);
		GL11.glMatrixMode(GL11.GL_PROJECTION);
		GL11.glPopMatrix();
		GL11.glMatrixMode(GL11.GL_MODELVIEW);
		GL11.glPopMatrix();
		GL11.glViewport(0, 0, this.mc.displayWidth, this.mc.displayHeight);
		GL11.glEnable(GL11.GL_CULL_FACE);
	}

   // $FF: synthetic method
   static Random getRandom() {
      return rand;
   }

}
