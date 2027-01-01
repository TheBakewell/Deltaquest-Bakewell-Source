package net.minecraft.src;

import org.lwjgl.Sys;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

import net.minecraft.src.GameSettings;
import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiControls;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.GuiSlider;
import net.minecraft.src.GuiSmallButton;

public class GuiInputTextA extends GuiScreen {
	private GuiScreen parentScreen;
	protected String screenTitle = "Password";
	private GameSettings options;
	   
	static String passInput = "";
	private int seedCursorCounter = 0;
	private boolean passActive = false;
	
	public GuiInputTextA(GuiScreen var1) {
	      this.parentScreen = var1;
	}
	
	public void initGui() {
		this.controlList.clear();
		this.controlList.add(new GuiButton(200, this.width / 2 - 100, this.height / 6 + 168, 200, "Enter"));
	}

	protected void actionPerformed(GuiButton var1) {
	     if(var1.id == 200) {
	    	 if(passInput.equals("Bakewell13_testing")) { //I rly dont care about this password, It is just a test obviously, Hello There   :   )
	    		 AAModCreationSettings.PassBeenEntered = true;
	    		 passInput = "";
	    		 this.mc.displayGuiScreen(this.parentScreen);
	    	 } else {
	    		 passInput = "";
	    	 }
	        
	     }
	}
	
	public void drawScreen(int var1, int var2, float var3) {
	      this.drawDefaultBackground();
	      this.drawCyclingBackground();
	      drawUserPassTexts();
	      
	      super.drawScreen(var1, var2, var3);
	      
	      drawSeedTextBox("Enter Password", width / 2 - 100, height / 2);
    }
	
	private void drawUserPassTexts() {
		this.drawCenteredString(this.fontRenderer, "! WARNING !", this.width / 2, 20, 0xAA0000);
		drawUserPassRequire();
	    this.drawCenteredString(this.fontRenderer, "Due to company policy, we require you to enter a password", this.width / 2, 70, 16777215);
	    this.drawCenteredString(this.fontRenderer, "to ensure the security of our Admins and or partners", this.width / 2, 80, 16777215);
	}
	
	private void drawUserPassRequire() {
		String part1 = "The user ";
	    String username = this.mc.session.username;
	    String part2 = " is associated, or directly affiliated with Grejang.";
	    int totalWidth = fontRenderer.getStringWidth(part1 + username + part2);
	    int startX = (this.width - totalWidth) / 2;
	    int yPos = 60;
	    this.fontRenderer.drawStringWithShadow(part1, startX, yPos, 16777215);
	    int currentX = startX + fontRenderer.getStringWidth(part1);
	    this.fontRenderer.drawStringWithShadow(username, currentX, yPos, 5592505);
	    currentX += fontRenderer.getStringWidth(username);
	    this.fontRenderer.drawStringWithShadow(part2, currentX, yPos, 16777215);
	}
	
	private void drawSeedTextBox(String text, int x, int y) {
		  int boxX = x - 75;
	      int boxY = y;
	      int boxWidth = 350;
	      int boxHeight = 20;
	      
		  drawRect(boxX, boxY, boxX + boxWidth, boxY + boxHeight, 0xFFAAAAAA); 
		  
		  drawRect(boxX + 1, boxY + 1, boxX + boxWidth - 1, boxY + boxHeight - 1, 0xFF000000);
		  
		  String displayText = passInput;
		  if (passActive && (seedCursorCounter / 6) % 2 == 0) {
		      displayText += "_";
		  }
		  drawString(fontRenderer, displayText, boxX + 4, boxY + 6, 0xFFFFFF);
		  this.drawCenteredString(this.fontRenderer, text, this.width / 2, boxY - 15, 0x999999);
	}
	   
	@Override
	public void updateScreen() {
		seedCursorCounter++;
	}
	   
	@Override
	public void mouseClicked(int x, int y, int button) {
		super.mouseClicked(x, y, button);
		int boxX = width / 2 - 175;
		int boxY = height / 2;
		int boxWidth = 350;
		int boxHeight = 20;
		passActive = (x >= boxX && x <= boxX + boxWidth && y >= boxY && y <= boxY + boxHeight);
	}
	   
	@Override
	protected void keyTyped(char c, int keyCode) {
		if (passActive) {
			 if (keyCode == 14 && passInput.length() > 0) {
			     passInput = passInput.substring(0, passInput.length() - 1);
			 } else if (c >= 32 && c <= 126) {
				 passInput += c;
			 }
		}
	}
	   
	private void drawCyclingBackground() {
		GL11.glDisable(2896 /*GL_LIGHTING*/);
		GL11.glDisable(2912 /*GL_FOG*/);
		Tessellator var1 = Tessellator.instance;
		    
		GL11.glBindTexture(3553 /*GL_TEXTURE_2D*/, this.mc.renderEngine.getTexture("/gui/grejangback.png"));
		GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
		    
		float tileSize = 32.0F;
		int blocksPerRow = (int)Math.ceil((float)this.width / tileSize);
		int blocksPerCol = (int)Math.ceil((float)this.height / tileSize);

		for (int x = 0; x < blocksPerRow; x++) {
		    for (int y = 0; y < blocksPerCol; y++) {
		        int iconIndex = 0; 
		        float uMin = (float)(iconIndex % 72 * 72) / 256.0F;
		        float uMax = (float)(iconIndex % 72 * 72 + 72) / 256.0F;
		        float vMin = (float)(iconIndex / 72 * 72) / 256.0F;
		        float vMax = (float)(iconIndex / 72 * 72 + 72) / 256.0F;
		        float xPos = (float)x * tileSize;
		        float yPos = (float)y * tileSize;
		        
		        var1.startDrawingQuads();
		        var1.setColorOpaque_I(4210752); 
		        var1.addVertexWithUV(xPos, yPos + tileSize, 0.0D, uMin, vMax);
		        var1.addVertexWithUV(xPos + tileSize, yPos + tileSize, 0.0D, uMax, vMax);
		        var1.addVertexWithUV(xPos + tileSize, yPos, 0.0D, uMax, vMin);
		        var1.addVertexWithUV(xPos, yPos, 0.0D, uMin, vMin);
		        var1.draw();
		    }
		}
	}
}
