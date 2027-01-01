package net.minecraft.src;

import net.minecraft.src.Material;

public class MaterialLiquid extends Material {

   public boolean getIsLiquid() {
      return true;
   }

   public boolean getIsSolid() {
      return false;
   }

   public boolean isSolid() {
      return false;
   }
}
