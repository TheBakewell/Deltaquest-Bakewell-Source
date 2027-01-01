package net.minecraft.src;


public enum EnumSkyBlock {

   a("Sky", 0, 15),
   b("Block", 1, 0);
   public final int defaultLightValue;
   // $FF: synthetic field
   private static final EnumSkyBlock[] d = new EnumSkyBlock[]{a, b};


   private EnumSkyBlock(String var1, int var2, int var3) {
      this.defaultLightValue = var3;
   }

}
