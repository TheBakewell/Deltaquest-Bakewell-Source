package net.minecraft.src;

import net.minecraft.src.Block;
import net.minecraft.src.ItemTool;
import net.minecraft.src.Material;

public class ItemPickaxe extends ItemTool {

   private static Block[] blocksEffectiveAgainst = new Block[]{Block.cobblestone, Block.stairDouble, Block.stairSingle, Block.stone, Block.cobblestoneMossy, Block.oreIron, Block.blockSteel, Block.oreCoal, Block.blockGold, Block.oreGold, Block.oreDiamond, Block.blockDiamond, Block.ice, Block.NoiseGemChest, Block.stoneOvenActive, Block.stoneOvenIdle, Block.brick, Block.oreNoiseGem, Block.HellBulb, Block.AdminspaceLineEW, Block.AdminspaceLineNS, Block.AdminspaceLineCross, Block.AdminspaceMonitor, Block.NoiseGemLight, Block.NoiseGemTile, Block.AdminspaceCatwalk, Block.AdminspaceTile, Block.ErrorContainmentBlock, Block.AdminspacePrismarine, Block.AdminspaceLight, Block.AdminspaceMojang, Block.BlueBlock};
   private int harvestLevel;


   public ItemPickaxe(int var1, int var2) {
      super(var1, 2, var2, blocksEffectiveAgainst);
      this.harvestLevel = var2;
   }

   public boolean canHarvestBlock(Block var1) {
      return var1 == Block.obsidian?this.harvestLevel == 3:(var1 != Block.oreNoiseGem?(var1 != Block.ErrorContainmentBlock && var1 != Block.NoiseGemTile && var1 != Block.NoiseGemLight?(
    		 var1 != Block.AdminspaceMonitor && var1 != Block.AdminspacePrismarine && var1 != Block.AdminspaceLight && var1 != Block.AdminspaceMojang && var1 != Block.AdminspaceLineNS && var1 != Block.AdminspaceLineEW && var1 != Block.AdminspaceLineCross && var1 != Block.AdminspaceTile && var1 != Block.AdminspaceCatwalk && var1 != Block.blockDiamond && var1 != Block.oreDiamond?(
    		 var1 != Block.blockGold && var1 != Block.oreGold?(
    		 var1 != Block.blockSteel && var1 != Block.oreIron?(
    		 var1 != Block.oreRedstone && var1 != Block.oreRedstoneGlowing?(
    				 
    		 var1.material == Material.rock?true:var1.material == Material.iron):this.harvestLevel >= 2):this.harvestLevel >= 1):this.harvestLevel >= 2):this.harvestLevel >= 2):this.harvestLevel == 5):this.harvestLevel >= 3);
   }

}
