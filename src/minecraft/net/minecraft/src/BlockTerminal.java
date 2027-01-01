/* package net.minecraft.src;

import java.util.Random;

import net.minecraft.client.Minecraft;
import net.minecraft.src.Block;
import net.minecraft.src.Material;

public class BlockTerminal extends Block {

   public BlockTerminal(int var1, int var2) {
      super(var1, var2, Material.iron);
   }

   public int idDropped(int var1, Random var2) {
      return Block.Terminal.blockID;
   }
   
   @Override
   public boolean blockActivated(World world, int x, int y, int z, EntityPlayer player) {
       // Only client player can open GUI
       if (player instanceof EntityPlayerSP) {
           ((EntityPlayerSP)player).openTerminalGui();
       }
       return true;
   }
}
 */