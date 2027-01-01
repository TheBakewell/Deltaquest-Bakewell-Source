package net.minecraft.src;

import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class GuiBlockSelector extends GuiScreen {

    private String inputText = "";
    private int cursorCounter = 0;

    private Block[][] blockGrid;
    private int cols = 7;
    private int rows = 4;

    public GuiBlockSelector() {
        blockGrid = new Block[][] {
            { Block.NoiseGemTile, Block.NoiseGemLight, Block.oreNoiseGem, Block.NoiseGemGlass, Block.NoiseGemChest, Block.ErrorContainmentBlock, Block.AdminspaceLight },
            { Block.AdminspaceEnterance, Block.AdminspaceLineNS, Block.AdminspaceLineEW, Block.AdminspaceLineCross, Block.AdminspaceTile, Block.AdminspaceCatwalk, Block.AdminspacePrismarine },
            { Block.AdminspaceMojang, Block.HellBulb, Block.BlueBlock, Block.brick, Block.stairSingle, Block.wood, Block.stone },
            { Block.blockSteel, Block.blockGold, Block.blockDiamond, Block.cobblestone, Block.torch, Block.greenTorch, Block.blueTorch }
        };
    }

    private RenderItem itemRenderer = new RenderItem();
    
    @Override
    public void initGui() {
        this.controlList.clear();
        this.controlList.add(new GuiButton(0, this.width / 2 - 100, this.height - 40, 200, "Close"));
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
    
    @Override
    public void updateScreen() {
        cursorCounter++;
    }

    @Override
    protected void actionPerformed(GuiButton button) {
        if (button.id == 0) {
            this.mc.displayGuiScreen(null);
            this.mc.setIngameFocus();
        }
    }
    
    @Override
    protected void keyTyped(char c, int keyCode) {
    	if (keyCode == 1) { 
            this.mc.displayGuiScreen(null); 
            this.mc.setIngameFocus();       
            return;
        }
    	
        if (keyCode == Keyboard.KEY_RETURN) {
            giveBlockFromInput();
            return;
        }

        if (keyCode == 14 && inputText.length() > 0) {
            inputText = inputText.substring(0, inputText.length() - 1);
            return;
        }

        if ("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-".indexOf(c) >= 0) {
            if (inputText.length() < 5) {
                inputText += Character.toUpperCase(c);
            }
        }
    }

    private void giveBlockFromInput() {
        String text = inputText.replace("-", "").toUpperCase();
        if (text.length() < 2) return;

        char letter = text.charAt(0);
        int number;

        try {
            number = Integer.parseInt(text.substring(1));
        } catch (Exception e) {
            return;
        }

        int col = letter - 'A';
        int row = number - 1;

        
        if (row < 0 || row >= blockGrid.length) return;

        
        if (col < 0 || col >= blockGrid[row].length) return;

        Block block = blockGrid[row][col];
        if (block != null) {
            for (int i = 0; i < 10; i++) {
                mc.thePlayer.inventory.addItemStackToInventory(new ItemStack(block.blockID, 1, 0));
            }
        }
    }

    @Override
    public void drawScreen(int mx, int my, float f) {
        this.drawDefaultBackground();

        // === GRID POSITIONING ===
        int cellSize = 20;
        int gridWidth = cols * cellSize;
        int gridHeight = rows * cellSize;

        int startX = this.width / 2 - gridWidth / 2;
        int startY = this.height / 2 - gridHeight / 2 - 20;
        
        int panelPadding = 12;
        int panelLeft = startX - panelPadding - 10;
        int panelTop = startY - 28;
        int panelRight = startX + gridWidth + panelPadding + 10;
        int panelBottom = startY + gridHeight + panelPadding;

        drawClassicPanel(panelLeft, panelTop, panelRight - panelLeft, panelBottom - panelTop);

        int maxCols = 0;
        for (Block[] row : blockGrid) {
            if (row.length > maxCols) maxCols = row.length;
        }
        for (int c = 0; c < maxCols; c++) {
            char letter = (char) ('A' + c);
            this.drawString(this.fontRenderer, String.valueOf(letter),
                startX + c * cellSize + 6, startY - 12, 0xFFFFFF);
        }

        for (int r = 0; r < rows; r++) {
            String num = String.valueOf(r + 1);
            this.drawString(this.fontRenderer, num,
                startX - 12, startY + r * cellSize + 6, 0xFFFFFF);
        }

        for (int r = 0; r < blockGrid.length; r++) {
            for (int c = 0; c < blockGrid[r].length; c++) {
                int x = startX + c * cellSize;
                int y = startY + r * cellSize;

                drawRect(x, y, x + cellSize + 1, y + cellSize + 1, 0x88050505);
                drawRect(x, y, x + cellSize, y + cellSize, 0x88000000);

                Block block = blockGrid[r][c];
                if (block != null) drawBlockIcon(block, x + 2, y + 2);
            }
        }

        int boxX = this.width / 2 - 100;
        int boxY = panelBottom + 10;

        drawRect(boxX - 1, boxY - 1, boxX + 200 + 1, boxY + 20 + 1, -6250336);
        drawRect(boxX, boxY, boxX + 200, boxY + 20, -16777216);

        String cursor = (cursorCounter / 6 % 2 == 0) ? "_" : "";
        this.drawString(this.fontRenderer, inputText + cursor, boxX + 4, boxY + 6, 0xE0E0E0);

        super.drawScreen(mx, my, f);
    }
    
    private void drawClassicPanel(int x, int y, int width, int height) {

        int x2 = x + width;
        int y2 = y + height;

        // Dark outer border
        drawGradientRect(x, y, x2, y2, 0xFF000000, 0xFF000000);

        // Light grey interior
        drawGradientRect(x + 1, y + 1, x2 - 1, y2 - 1, 0xFFC6C6C6, 0xFFC6C6C6);

        // White highlight (top/left)
        drawGradientRect(x + 1, y + 1, x2 - 1, y + 2, 0xFFFFFFFF, 0xFFFFFFFF);
        drawGradientRect(x + 1, y + 1, x + 2, y2 - 1, 0xFFFFFFFF, 0xFFFFFFFF);

        // Dark shadow (bottom/right)
        drawGradientRect(x + 1, y2 - 2, x2 - 1, y2 - 1, 0xFF808080, 0xFF808080);
        drawGradientRect(x2 - 2, y + 1, x2 - 1, y2 - 1, 0xFF808080, 0xFF808080);
    }

    private void drawBlockIcon(Block block, int x, int y) {
    	boolean needsNoLight =
                block == Block.torch ||
                block == Block.sapling ||
                block == Block.plantYellow ||
                block == Block.plantRed ||
                block == Block.mushroomBrown ||
                block == Block.mushroomRed ||
                block == Block.redstoneWire ||
                block == Block.blueTorch ||
                block == Block.greenTorch ||
                block == Block.fire;
        
        
        if (!needsNoLight) {
        	ItemStack stack = new ItemStack(block);

            GL11.glPushMatrix();
            

            itemRenderer.renderItemIntoGUI(
                this.fontRenderer,
                this.mc.renderEngine,
                stack,
                x, y
            );

            RenderHelper.disableStandardItemLighting();
            GL11.glPopMatrix();
        } else {
        	this.mc.renderEngine.bindTexture(this.mc.renderEngine.getTexture("/terrain.png"));

            int tex = block.blockIndexInTexture;
            int tx = (tex % 16) * 16;
            int ty = (tex / 16) * 16;

            GL11.glColor4f(1, 1, 1, 1);
            this.drawTexturedModalRecte(x, y, tx, ty, 16, 16);
        }
        
    }
    
    protected void drawTexturedModalRecte(int x, int y, int u, int v, int w, int h) {
        float f = 0.00390625F;
        float f1 = 0.00390625F;
        Tessellator t = Tessellator.instance;
        t.startDrawingQuads();
        t.addVertexWithUV(x, y + h, 0, u * f, (v + h) * f1);
        t.addVertexWithUV(x + w, y + h, 0, (u + w) * f, (v + h) * f1);
        t.addVertexWithUV(x + w, y, 0, (u + w) * f, v * f1);
        t.addVertexWithUV(x, y, 0, u * f, v * f1);
        t.draw();
    }
}
