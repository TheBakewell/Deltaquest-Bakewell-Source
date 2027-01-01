package net.minecraft.src;

import net.minecraft.src.EnumOS2;

// $FF: synthetic class
public class EnumOSMappingHelper {

   // $FF: synthetic field
   public static final int[] osValues = new int[EnumOS2.values().length];


   static {
      try {
         osValues[EnumOS2.a.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
         ;
      }

      try {
         osValues[EnumOS2.b.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
         ;
      }

      try {
         osValues[EnumOS2.c.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
         ;
      }

      try {
         osValues[EnumOS2.d.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
         ;
      }

   }
}
