package Test1;

import java.util.ArrayList;
import java.util.List;
public class TrangThai {
    public List<Block> blocks;
    int g, h, f;
    TrangThai cha;

    public List<Block> getBlocks() {
        return blocks;
    }

    public TrangThai(List<Block> blocks) {
        this.blocks = new ArrayList<>();
        for (Block b : blocks) {
            this.blocks.add(new Block(b.col, b.row, b.length, b.isH, b.isRed));
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof TrangThai)) return false;
        TrangThai other = (TrangThai) o;

        for (int i = 0; i < blocks.size(); i++) {
            Block a = blocks.get(i);
            Block b = other.blocks.get(i);

            if (a.col != b.col || a.row != b.row) return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return blocks.stream()
                .map(b -> b.col + "," + b.row)
                .reduce("", String::concat)
                .hashCode();
    }
}