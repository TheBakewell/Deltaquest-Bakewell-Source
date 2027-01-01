package net.minecraft.src;

import net.minecraft.src.GuiScreen;

public class GuiErrorScreen extends GuiScreen {

   private String errorTitle;
   private String errorException;


   public void initGui() {}

   public void drawScreen(int var1, int var2, float var3) {
      this.drawGradientRect(0, 0, this.width, this.height, -12574688, -11530224);
      this.drawCenteredString(this.fontRenderer, this.errorTitle, this.width / 2, 90, 16777215);
      this.drawCenteredString(this.fontRenderer, this.errorException, this.width / 2, 110, 16777215);
      super.drawScreen(var1, var2, var3);
   }

   protected void keyTyped(char var1, int var2) {}
}
