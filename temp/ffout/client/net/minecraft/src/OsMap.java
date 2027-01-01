package net.minecraft.src;

import net.minecraft.src.EnumOS1;

// $FF: synthetic class
class OsMap {

   // $FF: synthetic field
   static final int[] osValues = new int[EnumOS1.values().length];


   static {
      try {
         osValues[EnumOS1.a.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
         ;
      }

      try {
         osValues[EnumOS1.b.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
         ;
      }

      try {
         osValues[EnumOS1.c.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
         ;
      }

      try {
         osValues[EnumOS1.d.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
         ;
      }

   }
}
