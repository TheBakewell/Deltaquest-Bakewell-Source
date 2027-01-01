package net.minecraft.src;

import java.util.Random;
import net.minecraft.src.BlockBreakable;
import net.minecraft.src.Material;

public class BlockNoiseGemGlass extends BlockBreakable {

   public BlockNoiseGemGlass(int var1, int var2, Material var3, boolean var4) {
      super(var1, var2, var3, var4);
   }

   public int quantityDropped(Random var1) {
      return 1;
   }
   
   public int idDropped(int var1, Random var2) {
	      return Block.NoiseGemGlass.blockID;
   }
}
