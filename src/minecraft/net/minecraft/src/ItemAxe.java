package net.minecraft.src;

import net.minecraft.src.Block;
import net.minecraft.src.ItemTool;

public class ItemAxe extends ItemTool {

   private static Block[] blocksEffectiveAgainst = new Block[]{Block.planks, Block.bookshelf, Block.wood, Block.crate, Block.workbench, Block.PlankTiles};


   public ItemAxe(int var1, int var2) {
      super(var1, 3, var2, blocksEffectiveAgainst);
   }

}
