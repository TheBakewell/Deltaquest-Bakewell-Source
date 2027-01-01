package net.minecraft.src;

import java.util.Random;
import net.minecraft.src.Block;
import net.minecraft.src.Item;
import net.minecraft.src.Material;

public class BlockOre extends Block {

   public BlockOre(int var1, int var2) {
      super(var1, var2, Material.rock);
   }

   public int idDropped(int var1, Random var2) {
      return this.blockID == Block.oreCoal.blockID?Item.coal.shiftedIndex:(this.blockID == Block.oreDiamond.blockID?Item.diamond.shiftedIndex:(this.blockID == Block.oreNoiseGem.blockID?Item.Noisegem.shiftedIndex:this.blockID));
   }
   
   public int quantityDropped(Random var1) {
       if (this.blockID == Block.oreNoiseGem.blockID) {
    	   return 5 + var1.nextInt(4);
       }
       else {
           return 1;
       }
   }
}
