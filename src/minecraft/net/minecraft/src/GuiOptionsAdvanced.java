package net.minecraft.src;

import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;

import net.minecraft.src.GameSettings;
import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiControls;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiSlider;
import net.minecraft.src.GuiSmallButton;

public class GuiOptionsAdvanced extends GuiScreen {
	
	private GuiScreen parentScreen;
	protected String screenTitle = "Advanced Configurations";
	private GameSettings options;
	
	static int SnowyWorldInt = 0;
	private String SnowyWorldYN;
	public static boolean colouredLight = false;
	public static boolean advColouredLight = false;
	
	private String tempthisworldseed;
	   
	private long currentworldseed;
	static String seedInput = "";
	static String VersionInput = AAVersiontextIngame.VERSION_ORIGINAL;
	private int seedCursorCounter = 0;
	private boolean seedActive = false;
	private boolean versionActive = false;
	
	private static float colourLightRad = 6.0F;
	
	public GuiOptionsAdvanced(GuiScreen var1, GameSettings var2) {
	      this.parentScreen = var1;
	      this.options = var2;
	   }
	
	public void initGui() {
		if (SnowyWorldYN == null) {
			if (SnowyWorldInt == 2) {
				   SnowyWorldYN = "On";
			 } else if (SnowyWorldInt == 1)  {
				   SnowyWorldYN = "Off";
			 } else {
				   SnowyWorldYN = "Random";
			 }
		}
		
		currentworldseed = World.publicseed;
		System.out.println("Current seed: " + currentworldseed);
		this.controlList.clear();
		this.controlList.add(new GuiButton(100, this.width / 2 - 100, this.height / 6 + 138, 200, "Snowy world: " + SnowyWorldYN));
		this.controlList.add(new GuiButton(150, this.width / 2 - 140, this.height / 6 + 108, 140, "Coloured Lighting: " + colouredLight));
		this.controlList.add(new GuiButton(151, this.width / 2, this.height / 6 + 108, 140, "Adv. Colored Lighting: " + advColouredLight));
		this.controlList.add(new GuiButton(152, this.width / 2 - 100, this.height / 6 + 78, 200, "Coloured Lighting Radius: " + colourLightRad));
		this.controlList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, 200, "Done"));
		((GuiButton)this.controlList.get(2)).enabled = colouredLight;
		((GuiButton)this.controlList.get(3)).enabled = colouredLight;
	}

	protected void actionPerformed(GuiButton var1) {
	     if(var1.id == 200) {
	        this.mc.displayGuiScreen(this.parentScreen);
	     }
	     
	     if(var1.id == 150) {
	    	 if(colouredLight) {
	    		 colouredLight = false;
	    	 } else if (!colouredLight) {
	    		 colouredLight = true;
	    	 } else {
	    		 colouredLight = false;
	    	 }
	    	 if(!colouredLight) {
	    		 advColouredLight = false;
	    		 AAModCreationSettings.ColouredLightingAdvToggle(advColouredLight);
	    	 }
	    	 AAModCreationSettings.ColouredLightingToggle(colouredLight);
	    	 initGui();
	     }
	     
	     if(var1.id == 151) {
	    	 if(advColouredLight) {
	    		 advColouredLight = false;
	    	 } else if (!advColouredLight) {
	    		 advColouredLight = true;
	    	 } else {
	    		 advColouredLight = false;
	    	 }
	    	 AAModCreationSettings.ColouredLightingAdvToggle(advColouredLight);
	    	 initGui();
	     }
	     
	     if(var1.id == 152) {
	    	 colourLightRad += 1.0F;
	    	 if(colourLightRad > 9.0F) {
	    		 colourLightRad = 1.0F;
	    	 }
	    	 AAModCreationSettings.ColouredLightingRadius(colourLightRad);
	    	 initGui();
	     }
	     
	     if(var1.id == 100) {
	    	 SnowyWorldInt = SnowyWorldInt + 1;
	    	 if (SnowyWorldInt > 2) {
	    		 SnowyWorldInt = 0;
	    	 }
	    	 
	    	 if (SnowyWorldInt == 2) {
				   SnowyWorldYN = "On";
			 } else if (SnowyWorldInt == 1)  {
				   SnowyWorldYN = "Off";
			 } else {
				   SnowyWorldYN = "Random";
			 }
	    	 initGui();
	     }
	   }
	
	public void drawScreen(int var1, int var2, float var3) {
	      this.drawDefaultBackground();
	      this.drawCenteredString(this.fontRenderer, this.screenTitle, this.width / 2, 20, 16777215);
	      super.drawScreen(var1, var2, var3);
	      
	      drawSeedTextBox("World Seed (empty for random):", width / 2 - 100, height / 2 - 50);
	      //drawVersionTextBox("Version Name:", width / 2 - 100, height / 2 - 10);
	      
	      if(currentworldseed == 0) {
	    	 tempthisworldseed = "N/A";
	      } else {
	    	 tempthisworldseed = "" + currentworldseed;
	      }
	      
	      this.drawCenteredString(this.fontRenderer, "Current World's Seed: " + tempthisworldseed, this.width / 2, height / 2 - 80, 16777215);
	      this.drawCenteredString(this.fontRenderer, "WARNING ADV. COLOURED LIGHTING CAN BE EXTREMELY LAGGY", this.width / 2, height / 6 + 68, 10158080);
	   }
	
		private void drawSeedTextBox(String text, int x, int y) {
			  int boxX = x;
		      int boxY = y;
		      int boxWidth = 200;
		      int boxHeight = 20;

		      drawRect(boxX, boxY, boxX + boxWidth, boxY + boxHeight, 0xFFAAAAAA); 
		      
		      drawRect(boxX + 1, boxY + 1, boxX + boxWidth - 1, boxY + boxHeight - 1, 0xFF000000);

		      String displayText = seedInput;
		      if (seedActive && (seedCursorCounter / 6) % 2 == 0) {
		          displayText += "_";
		      }
		      drawString(fontRenderer, displayText, boxX + 4, boxY + 6, 0xFFFFFF);
		      drawString(fontRenderer, text, boxX, boxY - 10, 0xFFFFFF);
		}
		
		private void drawVersionTextBox(String text, int x, int y) {
			  int boxX = x;
		      int boxY = y;
		      int boxWidth = 200;
		      int boxHeight = 20;

		      drawRect(boxX, boxY, boxX + boxWidth, boxY + boxHeight, 0xFFAAAAAA); 
		      drawRect(boxX + 1, boxY + 1, boxX + boxWidth - 1, boxY + boxHeight - 1, 0xFF000000);

		      String displayText = VersionInput;
		      if (versionActive && (seedCursorCounter / 6) % 2 == 0) {
		          displayText += "_";
		      }
		      drawString(fontRenderer, displayText, boxX + 4, boxY + 6, AAVersiontextIngame.GetVersionColour());
		      drawString(fontRenderer, text, boxX, boxY - 10, 0xFFFFFF);
		      AAVersiontextIngame.SetVersionText(VersionInput);
		}
	   
	   @Override
	   public void updateScreen() {
		   seedCursorCounter++;
	   }
	   
	   @Override
	   public void mouseClicked(int x, int y, int button) {
		   super.mouseClicked(x, y, button);

		   int boxX = width / 2 - 100;
		   int boxY = height / 2 - 50;
		   int boxWidth = 200;
		   int boxHeight = 20;
		   
		   seedActive = (x >= boxX && x <= boxX + boxWidth && y >= boxY && y <= boxY + boxHeight);
		   
		   /*
		   
		   int boxX1 = width / 2 - 100;
		   int boxY1 = height / 2 - 10;
		   int boxWidth1 = 200;
		   int boxHeight1 = 20;
		   
		   versionActive = (x >= boxX1 && x <= boxX1 + boxWidth1 && y >= boxY1 && y <= boxY1 + boxHeight1);
		   */

	   }
	   
	   @Override
	   protected void keyTyped(char c, int keyCode) {
		   if (seedActive) {
			    if (keyCode == 14 && seedInput.length() > 0) {
			        seedInput = seedInput.substring(0, seedInput.length() - 1);
			    } else if (c >= 32 && c <= 126) {
			        seedInput += c;
			    }
			}
		   /*
		   if (versionActive) {
			    if (keyCode == 14 && VersionInput.length() > 1) {
			        VersionInput = VersionInput.substring(0, VersionInput.length() - 1);
			    } else if (c >= 32 && c <= 126) {
			    	VersionInput += c;
			    }
			}
			*/
	   }
}
