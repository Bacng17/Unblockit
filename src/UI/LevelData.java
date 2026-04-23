package UI;

import Test1.Block;
import java.util.ArrayList;
import java.util.List;
import java.util.HashSet;
import java.util.Set;

public class LevelData {

    private static Set<String> unlockedLevels = new HashSet<>();
    static {
        unlockedLevels.add("EASY_1");
        unlockedLevels.add("MEDIUM_1");
        unlockedLevels.add("HARD_1");
        unlockedLevels.add("VERY_HARD_1");
    }

    public static boolean isUnlocked(String pack, int level) {
        return unlockedLevels.contains(pack + "_" + level);
    }

    public static void unlock(String pack, int level) {
        unlockedLevels.add(pack + "_" + level);
    }

    public static List<Block> getLevel(String pack, int levelNumber) {
        List<Block> blocks = new ArrayList<>();

        switch(pack) {
            case "EASY":
                switch (levelNumber) {
                    case 1: 
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(2, 0, 3, false, false));
                        blocks.add(new Block(3, 0, 3, false, false));
                        blocks.add(new Block(4, 0, 2, true, false));
                        blocks.add(new Block(4, 1, 2, false, false));
                        blocks.add(new Block(1, 3, 2, false, false));
                        blocks.add(new Block(2, 4, 2, true, false));
                        blocks.add(new Block(4, 3, 2, false, false));
                        break;

                    case 2:
                        blocks.add(new Block(1, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 2, false, false));
                        blocks.add(new Block(1, 1, 3, true, false));
                        blocks.add(new Block(0, 3, 2, true, false));
                        blocks.add(new Block(3, 2, 2, false, false));
                        blocks.add(new Block(2, 3, 3, false, false));
                        blocks.add(new Block(3, 4, 3, true, false));
                        blocks.add(new Block(3, 5, 3, true, false));
                        break;

                    case 3:
                        blocks.add(new Block(3, 2, 2, true, true));
                        blocks.add(new Block(0, 1, 2, false, false));
                        blocks.add(new Block(2, 0, 3, false, false));
                        blocks.add(new Block(0, 3, 3, true, false));
                        blocks.add(new Block(3, 3, 2, false, false));
                        blocks.add(new Block(5, 1, 3, false, false));
                        blocks.add(new Block(4, 4, 2, true, false));
                        break;

                    case 4:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(2, 1, 3, false, false));
                        blocks.add(new Block(4, 1, 3, false, false));
                        blocks.add(new Block(5, 0, 3, false, false));
                        blocks.add(new Block(0, 3, 2, true, false));
                        blocks.add(new Block(0, 4, 2, false, false));
                        blocks.add(new Block(1, 4, 2, false, false));
                        blocks.add(new Block(2, 4, 2, true, false));
                        break;

                    case 5:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 3, 2, true, false));
                        blocks.add(new Block(1, 4, 2, false, false));
                        blocks.add(new Block(2, 4, 2, true, false));
                        blocks.add(new Block(2, 5, 2, true, false));
                        blocks.add(new Block(3, 1, 3, false, false));
                        blocks.add(new Block(4, 1, 3, false, false));
                        blocks.add(new Block(5, 1, 2, false, false));
                        break;

                    case 6:
                        blocks.add(new Block(1, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 3, false, false));
                        blocks.add(new Block(2, 0, 2, false, false));
                        blocks.add(new Block(3, 0, 2, true, false));
                        blocks.add(new Block(4, 1, 3, false, false));
                        blocks.add(new Block(0, 3, 3, true, false));
                        blocks.add(new Block(2, 4, 2, false, false));
                        blocks.add(new Block(3, 5, 2, true, false));
                        break;

                    case 7:
                        blocks.add(new Block(0, 0, 3, true, false));
                        blocks.add(new Block(3, 0, 3, false, false));
                        blocks.add(new Block(5, 0, 3, false, false));
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(2, 1, 2, false, false));
                        blocks.add(new Block(1, 4, 2, false, false));
                        blocks.add(new Block(2, 4, 2, true, false));
                        blocks.add(new Block(2, 5, 2, true, false));
                        break;

                    case 8:
                        blocks.add(new Block(2, 2, 2, true, true));
                        blocks.add(new Block(0, 1, 2, true, false));
                        blocks.add(new Block(2, 0, 2, false, false));
                        blocks.add(new Block(3, 0, 3, true, false));
                        blocks.add(new Block(4, 1, 2, false, false));
                        blocks.add(new Block(1, 2, 2, false, false));
                        blocks.add(new Block(2, 3, 2, false, false));
                        blocks.add(new Block(3, 4, 2, true, false));
                        break;

                    case 9:
                        blocks.add(new Block(1, 2, 2, true, true));
                        blocks.add(new Block(3, 0, 3, false, false));
                        blocks.add(new Block(4, 0, 2, true, false));
                        blocks.add(new Block(4, 1, 2, false, false));
                        blocks.add(new Block(5, 1, 2, false, false));
                        blocks.add(new Block(0, 3, 3, true, false));
                        blocks.add(new Block(2, 4, 2, false, false));
                        blocks.add(new Block(3, 5, 3, true, false));
                        break;
                }
                break;
            case "MEDIUM":
                switch(levelNumber){
                    case 1: 
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 1, 3, true, false));
                        blocks.add(new Block(2, 2, 2, false, false));
                        blocks.add(new Block(0, 3, 2, false, false));
                        blocks.add(new Block(1, 4, 3, true, false));
                        blocks.add(new Block(4, 0, 3, false, false));
                        blocks.add(new Block(5, 1, 2, false, false));
                        blocks.add(new Block(4, 3, 2, true, false));
                        blocks.add(new Block(5, 4, 2, false, false));
                        break;

                    case 2:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 3, true, false));
                        blocks.add(new Block(3, 0, 2, false, false));
                        blocks.add(new Block(4, 0, 2, false, false));
                        blocks.add(new Block(2, 1, 2, false, false));
                        blocks.add(new Block(0, 3, 3, false, false));
                        blocks.add(new Block(1, 3, 2, true, false));
                        blocks.add(new Block(3, 2, 2, false, false));
                        blocks.add(new Block(2, 5, 3, true, false));
                        break;

                    case 3:
                        blocks.add(new Block(2, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 3, true, false));
                        blocks.add(new Block(3, 0, 2, false, false));
                        blocks.add(new Block(0, 1, 2, false, false));
                        blocks.add(new Block(4, 1, 3, false, false));
                        blocks.add(new Block(0, 3, 3, true, false));
                        blocks.add(new Block(0, 4, 2, true, false));
                        blocks.add(new Block(2, 4, 2, false, false));
                        blocks.add(new Block(3, 5, 3, true, false));
                        break;

                    case 4:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(4, 0, 3, false, false));
                        blocks.add(new Block(5, 0, 2, false, false));
                        blocks.add(new Block(0, 1, 3, true, false));
                        blocks.add(new Block(2, 2, 2, false, false));
                        blocks.add(new Block(5, 2, 2, false, false));
                        blocks.add(new Block(1, 3, 2, false, false));
                        blocks.add(new Block(3, 3, 2, true, false));
                        blocks.add(new Block(2, 4, 2, true, false));
                        break;

                    case 5:
                        blocks.add(new Block(2, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 3, false, false));
                        blocks.add(new Block(1, 0, 2, true, false));
                        blocks.add(new Block(3, 0, 3, true, false));
                        blocks.add(new Block(5, 0, 2, false, false));
                        blocks.add(new Block(1, 1, 3, false, false));
                        blocks.add(new Block(2, 1, 2, true, false));
                        blocks.add(new Block(0, 3, 2, false, false));
                        blocks.add(new Block(1, 4, 2, true, false));
                        blocks.add(new Block(2, 3, 2, false, false));
                        blocks.add(new Block(3, 3, 3, false, false));
                        blocks.add(new Block(4, 2, 3, false, false));
                        blocks.add(new Block(5, 3, 3, false, false));
                        blocks.add(new Block(0, 5, 2, true, false));
                        break;

                    case 6:
                        blocks.add(new Block(1, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 3, false, false));
                        blocks.add(new Block(1, 0, 3, true, false));
                        blocks.add(new Block(1, 1, 2, true, false));
                        blocks.add(new Block(3, 1, 2, true, false));
                        blocks.add(new Block(5, 0, 2, false, false));
                        blocks.add(new Block(0, 3, 2, true, false));
                        blocks.add(new Block(2, 3, 2, false, false));
                        blocks.add(new Block(5, 2, 2, false, false));
                        blocks.add(new Block(1, 5, 2, true, false));
                        blocks.add(new Block(3, 4, 2, false, false));
                        blocks.add(new Block(4, 4, 2, true, false));
                        break;

                    case 7:
                        blocks.add(new Block(2, 2, 2, true, true)); 
                        blocks.add(new Block(1, 0, 3, false, false));
                        blocks.add(new Block(2, 0, 2, true,false));
                        blocks.add(new Block(4, 0, 2, true, false));
                        blocks.add(new Block(5, 1, 3, false, false));
                        blocks.add(new Block(3, 3, 2, false, false));
                        blocks.add(new Block(0, 3, 2, true, false));
                        blocks.add(new Block(0, 5, 2, true, false));
                        blocks.add(new Block(2, 5, 2, true, false));
                        blocks.add(new Block(4, 4, 2, true, false));
                        break;

                    case 8:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 2, false, false));
                        blocks.add(new Block(1, 0, 2, false, false));
                        blocks.add(new Block(2, 0, 2, true, false));
                        blocks.add(new Block(4, 0, 2, true, false));
                        blocks.add(new Block(2, 1, 2, true, false));
                        blocks.add(new Block(4, 1, 3, false, false));
                        blocks.add(new Block(5, 1, 3, false, false));
                        blocks.add(new Block(0, 3, 3, true, false));
                        blocks.add(new Block(2, 4, 2, false, false));
                        blocks.add(new Block(3, 4, 2, true, false));
                        blocks.add(new Block(0, 5, 2, true, false));
                        break;

                    case 9:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 3, true, false));
                        blocks.add(new Block(0, 1, 3, true, false));
                        blocks.add(new Block(3, 0, 3, false, false));
                        blocks.add(new Block(4, 0, 3, false, false));
                        blocks.add(new Block(5, 0, 2, false, false));
                        blocks.add(new Block(2, 2, 2, false, false));
                        blocks.add(new Block(5, 2, 2, false, false));
                        blocks.add(new Block(0, 4, 2, false, false));
                        blocks.add(new Block(1, 4, 2, false, false));
                        blocks.add(new Block(2, 4, 2, false, false));
                        blocks.add(new Block(4, 5, 2, true, false));
                        break;

                }
                break;
            case "HARD":
                switch(levelNumber){
                    case 1:
                        blocks.add(new Block(1, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 3, false, false));
                        blocks.add(new Block(2, 0, 2, false, false));
                        blocks.add(new Block(3, 0, 3, true, false));
                        blocks.add(new Block(3, 1, 2, false, false));
                        blocks.add(new Block(5, 1, 2, false, false));
                        blocks.add(new Block(4, 2, 3, false, false));
                        blocks.add(new Block(1, 3, 2, false, false));
                        blocks.add(new Block(2, 4, 2, true, false));
                        blocks.add(new Block(5, 3, 2, false, false));
                        blocks.add(new Block(0, 5, 2, true, false));
                        blocks.add(new Block(2, 5, 2, true, false));
                        break;

                    case 2:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 3, 2, true, false));
                        blocks.add(new Block(0, 4, 2, false, false));
                        blocks.add(new Block(1, 4, 3, true, false));
                        blocks.add(new Block(1, 5, 3, true, false));
                        blocks.add(new Block(2, 1, 2, false, false));
                        blocks.add(new Block(3, 0, 3, false, false));
                        blocks.add(new Block(4, 2, 2, false, false));
                        blocks.add(new Block(4, 1, 2, true, false));
                        blocks.add(new Block(4, 4, 2, false, false));
                        break;

                    case 3:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 2, false, false));
                        blocks.add(new Block(1, 0, 2, true, false));
                        blocks.add(new Block(3, 0, 2, true, false));
                        blocks.add(new Block(3, 1, 2, true, false));
                        blocks.add(new Block(2, 1, 2, false, false));
                        blocks.add(new Block(3, 2, 2, false, false));
                        blocks.add(new Block(4, 3, 2, true, false));
                        blocks.add(new Block(3, 4, 2, false, false));
                        blocks.add(new Block(4, 4, 2, false, false));
                        blocks.add(new Block(0, 4, 3, true, false));
                        blocks.add(new Block(0, 5, 2, true, false));
                        blocks.add(new Block(5, 0, 2, false, false));
                        break;

                    case 4:
                        blocks.add(new Block(2, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 2, false, false));
                        blocks.add(new Block(1, 0, 3, true, false));
                        blocks.add(new Block(2, 1, 2, true, false));
                        blocks.add(new Block(5, 0, 2, false, false));
                        blocks.add(new Block(0, 2, 2, false, false));
                        blocks.add(new Block(1, 3, 2, true, false));
                        blocks.add(new Block(4, 2, 2, false, false));
                        blocks.add(new Block(5, 2, 2, false, false));
                        blocks.add(new Block(3, 3, 3, false, false));
                        blocks.add(new Block(4, 4, 2, true, false));
                        blocks.add(new Block(0, 5, 2, true, false));
                        blocks.add(new Block(2, 4, 2, false, false));    
                        break;

                    case 5:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(1, 0, 3, true, false));
                        blocks.add(new Block(2, 1, 2, false, false));
                        blocks.add(new Block(3, 1, 2, false, false));
                        blocks.add(new Block(4, 0, 3, false, false));
                        blocks.add(new Block(5, 0, 2, false, false));
                        blocks.add(new Block(0, 3, 2, false, false));
                        blocks.add(new Block(1, 3, 3, true, false));
                        blocks.add(new Block(5, 2, 2, false, false));
                        blocks.add(new Block(4, 4, 2, true, false));
                        blocks.add(new Block(3, 4, 2, false, false));
                        blocks.add(new Block(0, 5, 2, true, false));
                        break;

                    case 6:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 2, false, false));
                        blocks.add(new Block(1, 0, 2, true, false));
                        blocks.add(new Block(1, 1, 2, true, false));
                        blocks.add(new Block(3, 0, 2, false, false));
                        blocks.add(new Block(4, 0, 2, true, false));
                        blocks.add(new Block(2, 2, 3, false, false));
                        blocks.add(new Block(3, 2, 2, false, false));
                        blocks.add(new Block(4, 3, 2, true, false));
                        blocks.add(new Block(3, 4, 2, true, false));
                        blocks.add(new Block(5, 4, 2, false, false));
                        break;

                    case 7:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(0, 0, 2, false, false));
                        blocks.add(new Block(1, 0, 3, true, false));
                        blocks.add(new Block(1, 1, 3, true, false));
                        blocks.add(new Block(4, 0, 2, false, false));
                        blocks.add(new Block(5, 0, 2, false, false));
                        blocks.add(new Block(5, 2, 2, false, false));
                        blocks.add(new Block(0, 3, 2, true, false));
                        blocks.add(new Block(2, 2, 2, false, false));
                        blocks.add(new Block(3, 2, 2, false, false));
                        blocks.add(new Block(4, 2, 2, false, false));
                        blocks.add(new Block(3, 4, 2, false, false));
                        blocks.add(new Block(4, 4, 2, true, false));
                        break;

                    case 8:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(1, 0, 2, false, false));
                        blocks.add(new Block(2, 0, 2, true, false));
                        blocks.add(new Block(4, 0, 2, true, false));
                        blocks.add(new Block(3, 1, 2, false, false));
                        blocks.add(new Block(4, 1, 3, false, false));
                        blocks.add(new Block(0, 3, 3, false, false));
                        blocks.add(new Block(1, 3, 3, true, false));
                        blocks.add(new Block(2, 4, 2, false, false));
                        blocks.add(new Block(3, 5, 2, true, false));
                        break;

                    case 9:
                        blocks.add(new Block(0, 2, 2, true, true));
                        blocks.add(new Block(1, 0, 2, false, false));
                        blocks.add(new Block(2, 0, 2, true, false));
                        blocks.add(new Block(4, 0, 2, true, false));
                        blocks.add(new Block(3, 1, 3, true, false));
                        blocks.add(new Block(2, 1, 3, false, false));
                        blocks.add(new Block(5, 2, 2, false, false));
                        blocks.add(new Block(0, 3, 2, false, false));
                        blocks.add(new Block(1, 4, 2, true, false));
                        blocks.add(new Block(3, 3, 2, false, false));
                        blocks.add(new Block(4, 3, 2, false, false));
                        blocks.add(new Block(0, 5, 3, true, false));
                        blocks.add(new Block(5, 4, 2, false, false));
                        break;
                }
                break;
        }
        return blocks;
    }

    public static int getTargetMoves(int levelNumber) {
        switch (levelNumber) {
            case 1: return 8;
            case 2: return 10;
            case 3: return 12;
            case 4: return 14;
            case 5: return 16;
            case 6: return 18;
            case 7: return 20;
            case 8: return 23;
            case 9: return 26;
            default: return 20;
        }
    }
}
