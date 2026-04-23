package Test1;
public class Block {
    public int col;        
    public int row;          
    public int length;      
    public boolean isH;      
    public boolean isRed;    

    public Block(int col, int row, int length, boolean isH, boolean isRed) {
        this.col = col;
        this.row = row;
        this.length = length;
        this.isH = isH;
        this.isRed = isRed;
    }
}