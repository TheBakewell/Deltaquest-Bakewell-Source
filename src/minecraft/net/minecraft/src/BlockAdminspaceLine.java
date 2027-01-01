package net.minecraft.src;

import java.util.Random;
import net.minecraft.src.Block;
import net.minecraft.src.Material;

public class BlockAdminspaceLine extends Block {
    public BlockAdminspaceLine(int var1, int var2) {
        super(var1, var2, Material.rock);
    }
    
    public int idDropped(int metadata, Random rand) {
        return this.blockID;
    }
}