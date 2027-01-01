package net.minecraft.src;

import net.minecraft.src.GuiContainer;
import net.minecraft.src.GuiInventory;
import net.minecraft.src.IInventory;
import net.minecraft.src.ItemArmor;
import net.minecraft.src.ItemStack;
import net.minecraft.src.SlotInventory;

class SlotArmor extends SlotInventory {

   // $FF: synthetic field
   final int armorType;
   // $FF: synthetic field
   final GuiInventory guiInventory;


   SlotArmor(GuiInventory var1, GuiContainer var2, IInventory var3, int var4, int var5, int var6, int var7) {
      super(var2, var3, var4, var5, var6);
      this.guiInventory = var1;
      this.armorType = var7;
   }

   public boolean isItemValid(ItemStack var1) {
      return var1.getItem() instanceof ItemArmor?((ItemArmor)var1.getItem()).armorType == this.armorType:false;
   }

   public int getBackgroundIconIndex() {
      return 15 + this.armorType * 16;
   }
}
