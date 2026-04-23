package Test1;

import java.util.*;

public class UnblockAStar {
    static int tinhHeuristic(TrangThai tt) {
        Block red = null;

        for (Block b : tt.blocks) {
            if (b.isRed) {
                red = b;
                break;
            }
        }

        if (red == null) return 0;

        int count = 0;

        for (Block b : tt.blocks) {
            if (b == red) continue;
            if (!b.isH && b.col > red.col) {
                if (b.row <= red.row && b.row + b.length > red.row) {
                    count++;
                }
            }
        }

        return count;
    }

    static boolean laDich(TrangThai tt) {
        for (Block b : tt.blocks) {
            if (b.isRed) {
                return b.col + b.length == 6;
            }
        }
        return false;
    }

    static List<TrangThai> layKe(TrangThai tt) {
        List<TrangThai> ds = new ArrayList<>();

        Board board = new Board();
        board.setBlocks(tt.blocks);

        List<Block> currentBlocks = board.getBlocks();

        for (int i = 0; i < currentBlocks.size(); i++) {
            Block b = currentBlocks.get(i);

            for (int step : new int[]{-1, 1}) {

                if (board.canMove(b, step)) {
                    Board newBoard = new Board();
                    newBoard.setBlocks(tt.blocks);

                    Block copy = newBoard.getBlocks().get(i);
                    newBoard.moveBlock(copy, step);

                    ds.add(new TrangThai(newBoard.getBlocks()));
                }
            }
        }

        return ds;
    }

    public static List<TrangThai> giaiQuyet(TrangThai start) {
        PriorityQueue<TrangThai> open = new PriorityQueue<>(Comparator.comparingInt(a -> a.f));
        HashSet<TrangThai> closed = new HashSet<>();

        start.g = 0;
        start.h = tinhHeuristic(start);
        start.f = start.g + start.h;

        open.add(start);

        while (!open.isEmpty()) {
            TrangThai current = open.poll();

            if (laDich(current)) {
                return duongDi(current);
            }

            if (closed.contains(current)) continue;
            closed.add(current);

            for (TrangThai next : layKe(current)) {
                if (closed.contains(next)) continue;

                next.g = current.g + 1;
                next.h = tinhHeuristic(next);
                next.f = next.g + next.h;
                next.cha = current;

                open.add(next);
            }
        }

        return null;
    }

    // truy vết đường đi
    static List<TrangThai> duongDi(TrangThai tt) {
        List<TrangThai> path = new ArrayList<>();

        while (tt != null) {
            path.add(tt);
            tt = tt.cha;
        }

        Collections.reverse(path);
        return path;
    }
}