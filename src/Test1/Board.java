package Test1;
import java.util.*;

public class Board {
    int size = 6;
    List<Block> blocks = new ArrayList<>();

    public List<Block> getBlocks() {
        return blocks;
    }

    public void setBlocks(List<Block> blocks) {
        this.blocks = new ArrayList<>();
        for (Block b : blocks) {
            this.blocks.add(new Block(b.col, b.row, b.length, b.isH, b.isRed));
        }
    }

    public int[][] getGrid() {
        int[][] grid = new int[size][size];

        int id = 1; 

        for (Block b : blocks) {
            for (int i = 0; i < b.length; i++) {
                if (b.isH) {
                    grid[b.row][b.col + i] = id;
                } else {
                    grid[b.row + i][b.col] = id;
                }
            }
            id++; 
        }
        return grid;
    }

    public boolean canMove(Block b, int step) {
        int[][] grid = getGrid();

        if (b.isH) {
            if (step == 1) {
                int newCol = b.col + b.length;
                if (b.isRed && newCol == size) return true;
                if (newCol >= size) return false;
                return grid[b.row][newCol] == 0;
            } else {
                int newCol = b.col - 1;
                if (newCol < 0) return false;
                return grid[b.row][newCol] == 0;
            }
        } else {
            if (step == 1) {
                int newRow = b.row + b.length;
                if (newRow >= size) return false;
                return grid[newRow][b.col] == 0;
            } else {
                int newRow = b.row - 1;
                if (newRow < 0) return false;
                return grid[newRow][b.col] == 0;
            }
        }
    }

    public boolean moveBlock(Block b, int direction) {
        if (!canMove(b, direction)) return false;

        if (b.isH) {
            b.col += direction;
        } else {
            b.row += direction;
        }
        return true;
    }

    public Block getRedBlock() {
        for (Block b : blocks) {
            if (b.isRed) {
                return b;
            }
        }
        return null;
    }

    public boolean isWin() {
        Block red = getRedBlock();
        if (red == null) return false;

        return red.col + red.length == size;
    }
}