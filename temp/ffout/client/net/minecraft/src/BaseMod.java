package net.minecraft.src;

import java.util.List;
import java.util.Map;
import net.minecraft.src.CraftingManager;

public abstract class BaseMod {

   public void AddRecipes(CraftingManager var1) {}

   public void RegisterBlocks(List var1) {}

   public void AddRenderer(Map var1) {}

   public void AddEntityID() {}

   public int AddSmelting(int var1) {
      return -1;
   }

   public int AddFuel(int var1) {
      return 0;
   }
}
