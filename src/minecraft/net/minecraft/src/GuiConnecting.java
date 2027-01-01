package net.minecraft.src;

import net.minecraft.client.Minecraft;
import net.minecraft.src.GuiButton;
import net.minecraft.src.GuiMainMenu;
import net.minecraft.src.GuiScreen;
import net.minecraft.src.NetClientHandler;
import net.minecraft.src.ThreadConnectToServer;
import net.minecraft.src.World;

public class GuiConnecting extends GuiScreen {

   private NetClientHandler clientHandler;
   private boolean cancelled = false;


   public GuiConnecting(Minecraft var1, String var2, int var3) {
      var1.changeWorld1((World)null);
      (new ThreadConnectToServer(this, var1, var2, var3)).start();
   }

   public void updateScreen() {
      if(this.clientHandler != null) {
         this.clientHandler.processReadPackets();
      }

   }

   protected void keyTyped(char var1, int var2) {}

   public void initGui() {
      this.controlList.clear();
      this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height / 4 + 120 + 12, 200, "Cancel"));
   }

   protected void actionPerformed(GuiButton var1) {
      if(var1.id == 0) {
         this.cancelled = true;
         if(this.clientHandler != null) {
            this.clientHandler.disconnect();
         }

         this.mc.displayGuiScreen(new GuiMainMenu());
      }

   }

   public void drawScreen(int var1, int var2, float var3) {
      this.drawDefaultBackground();
      if(this.clientHandler == null) {
         this.drawCenteredString(this.fontRenderer, "Connecting to the server...", this.width / 2, this.height / 2 - 50, 16777215);
         this.drawCenteredString(this.fontRenderer, "", this.width / 2, this.height / 2 - 10, 16777215);
      } else {
         this.drawCenteredString(this.fontRenderer, "Logging in...", this.width / 2, this.height / 2 - 50, 16777215);
         this.drawCenteredString(this.fontRenderer, this.clientHandler.loginProgress, this.width / 2, this.height / 2 - 10, 16777215);
      }

      super.drawScreen(var1, var2, var3);
   }

   // $FF: synthetic method
   static NetClientHandler setNetClientHandler(GuiConnecting var0, NetClientHandler var1) {
      return var0.clientHandler = var1;
   }

   // $FF: synthetic method
   static boolean isCancelled(GuiConnecting var0) {
      return var0.cancelled;
   }

   // $FF: synthetic method
   static NetClientHandler getNetClientHandler(GuiConnecting var0) {
      return var0.clientHandler;
   }
}
