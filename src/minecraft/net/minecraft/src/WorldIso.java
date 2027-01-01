package net.minecraft.src;

import java.io.File;
import net.minecraft.src.CanvasIsomPreview;
import net.minecraft.src.ChunkLoader;
import net.minecraft.src.ChunkProviderIso;
import net.minecraft.src.IChunkProvider;
import net.minecraft.src.World;

class WorldIso extends World {

   // $FF: synthetic field
   final CanvasIsomPreview isomPreview;


   WorldIso(CanvasIsomPreview var1, File var2, String var3) {
      super(var2, var3);
      this.isomPreview = var1;
   }

   protected IChunkProvider getChunkProvider(File var1) {
      return new ChunkProviderIso(this, new ChunkLoader(var1, false));
   }
}
