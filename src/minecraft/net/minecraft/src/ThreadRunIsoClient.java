package net.minecraft.src;

import net.minecraft.src.CanvasIsomPreview;

class ThreadRunIsoClient extends Thread {

   // $FF: synthetic field
   final CanvasIsomPreview isomPreview;


   ThreadRunIsoClient(CanvasIsomPreview var1) {
      this.isomPreview = var1;
   }

   public void run() {
      while(CanvasIsomPreview.isRunning(this.isomPreview)) {
         this.isomPreview.render();

         try {
            Thread.sleep(1L);
         } catch (Exception var2) {
            ;
         }
      }

   }
}
