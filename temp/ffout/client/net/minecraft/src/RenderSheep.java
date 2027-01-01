package net.minecraft.src;

import net.minecraft.src.EntityLiving;
import net.minecraft.src.EntitySheep;
import net.minecraft.src.ModelBase;
import net.minecraft.src.RenderLiving;

public class RenderSheep extends RenderLiving {

   public RenderSheep(ModelBase var1, ModelBase var2, float var3) {
      super(var1, var3);
      this.setRenderPassModel(var2);
   }

   protected boolean renderFur(EntitySheep var1, int var2) {
      this.loadTexture("/mob/sheep_fur.png");
      return var2 == 0 && !var1.sheared;
   }

   // $FF: synthetic method
   // $FF: bridge method
   protected boolean shouldRenderPass(EntityLiving var1, int var2) {
      return this.renderFur((EntitySheep)var1, var2);
   }
}
