package net.minecraft.src;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import net.minecraft.src.BaseMod;
import net.minecraft.src.CraftingManager;

public class ModLoader {

   private static List mods = new ArrayList();


   static {
      try {
         File var0 = new File(ModLoader.class.getProtectionDomain().getCodeSource().getLocation().toURI());
         String var3;
         if(var0.isFile() && var0.getName().endsWith(".jar")) {
            JarInputStream var5 = new JarInputStream(new FileInputStream(var0));
            JarEntry var6 = null;

            while(true) {
               var6 = var5.getNextJarEntry();
               if(var6 == null) {
                  break;
               }

               var3 = var6.getName();
               if(!var6.isDirectory() && var3.startsWith("mod_") && var3.endsWith(".class")) {
                  addMod(var3.substring(0, var3.length() - 6));
               }
            }
         } else if(var0.isDirectory()) {
            File[] var1 = var0.listFiles();
            if(var1 != null) {
               for(int var2 = 0; var2 < var1.length; ++var2) {
                  var3 = var1[var2].getName();
                  if(var1[var2].isFile() && var3.startsWith("mod_") && var3.endsWith(".class")) {
                     addMod(var3.substring(0, var3.length() - 6));
                  }
               }
            }
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }

   }

   private static void addMod(String var0) {
      try {
         Class var1 = ModLoader.class.getClassLoader().loadClass(var0);
         if(var1.getSuperclass() != BaseMod.class) {
            return;
         }

         if(mods.add((BaseMod)var1.newInstance())) {
            System.out.println("Mod Loaded: " + var0);
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }

   }

   public static void Init() {
      System.out.println("Mod Init");
   }

   public static void AddAllRecipes(CraftingManager var0) {
      for(int var1 = 0; var1 < mods.size(); ++var1) {
         ((BaseMod)mods.get(var1)).AddRecipes(var0);
      }

   }

   public static void RegisterAllBlocks(List var0) {
      for(int var1 = 0; var1 < mods.size(); ++var1) {
         ((BaseMod)mods.get(var1)).RegisterBlocks(var0);
      }

   }

   public static void AddAllRenderers(Map var0) {
      for(int var1 = 0; var1 < mods.size(); ++var1) {
         ((BaseMod)mods.get(var1)).AddRenderer(var0);
      }

   }

   public static void AddAllEntityIDs() {
      for(int var0 = 0; var0 < mods.size(); ++var0) {
         ((BaseMod)mods.get(var0)).AddEntityID();
      }

   }

   public static int AddAllSmelting(int var0) {
      int var1 = -1;

      for(int var2 = 0; var2 < mods.size() && var1 == -1; ++var2) {
         var1 = ((BaseMod)mods.get(var2)).AddSmelting(var0);
      }

      return var1;
   }

   public static int AddAllFuel(int var0) {
      int var1 = 0;

      for(int var2 = 0; var2 < mods.size() && var1 == 0; ++var2) {
         var1 = ((BaseMod)mods.get(var2)).AddFuel(var0);
      }

      return var1;
   }
}
