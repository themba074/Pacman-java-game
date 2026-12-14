final class MazeMap {
    static final int ROW_COUNT = 21;
    static final int COLUMN_COUNT = 19;
    static final int TILE_SIZE = 32;
    static final int TUNNEL_ROW = 9;
    static final int BOARD_WIDTH = COLUMN_COUNT*TILE_SIZE;
    static final int BOARD_HEIGHT = ROW_COUNT*TILE_SIZE;

    // X = wall, O = skip, P = Pac-Man, Q = power pellet
    // Ghosts: b = blue, o = orange, p = pink, r = red
    private static final String[][] STAGES = {
            {
                    "XXXXXXXXXXXXXXXXXXX",
                    "X        X        X",
                    "X XX XXX X XXX XX X",
                    "XQ               QX",
                    "X XX X XXXXX X XX X",
                    "X    X       X    X",
                    "XXXX XXXX XXXX XXXX",
                    "OOOX X       X XOOO",
                    "XXXX X XXrXX X XXXX",
                    "O      XbpoX      O",
                    "XXXX X XXXXX X XXXX",
                    "OOOX X       X XOOO",
                    "XXXX X XXXXX X XXXX",
                    "X        X        X",
                    "X XX XXX X XXX XX X",
                    "X  X     P     X  X",
                    "XX X X XXXXX X X XX",
                    "X    X   X   X    X",
                    "X XXXXXX X XXXXXX X",
                    "XQ               QX",
                    "XXXXXXXXXXXXXXXXXXX"
            },
            {
                    "XXXXXXXXXXXXXXXXXXX",
                    "XQ      X        QX",
                    "X XXX X X X XXX X X",
                    "X     X   X     X X",
                    "XXX X XXX XXX X XXX",
                    "X   X         X   X",
                    "X X XXXXX XXXXX X X",
                    "X X X         X X X",
                    "X   X  XXrXX X    X",
                    "O      XbpoX      O",
                    "X X X  XXXXX X X  X",
                    "X X X       XXXXXXX",
                    "X X XXXXXXX XXXXX X",
                    "X                 X",
                    "X XXX XX X XX XXX X",
                    "X   X    P    X   X",
                    "XXX X XXXXXXX X XXX",
                    "X     X     X     X",
                    "X XXXXX X X XXXXX X",
                    "XQ              Q X",
                    "XXXXXXXXXXXXXXXXXXX"
            },
            {
                    "XXXXXXXXXXXXXXXXXXX",
                    "XQ   X       X   QX",
                    "X XX X XXXXX X XX X",
                    "X    X   X   X    X",
                    "XXXX XXX X XXX XXXX",
                    "X        X        X",
                    "X XXX XXXXXXX XXX X",
                    "X X             X X",
                    "X X XX XXrXX XX X X",
                    "O      XbpoX      O",
                    "X X XX XXXXX XX X X",
                    "X X             X X",
                    "X XXX XXX XXX XXX X",
                    "X       X X       X",
                    "XXX XXX X X XXX XXX",
                    "X     X  P  X     X",
                    "X XXX XXXXXXX XXX X",
                    "X   X         X   X",
                    "X X X XXXXXXX X X X",
                    "XQX             XQX",
                    "XXXXXXXXXXXXXXXXXXX"
            }
    };

    char tileAt(int row, int column) {
        return tileAt(1, row, column);
    }

    char tileAt(int level, int row, int column) {
        return STAGES[stageIndexForLevel(level)][row].charAt(column);
    }

    int stageNumberForLevel(int level) {
        return stageIndexForLevel(level) + 1;
    }

    int stageCount() {
        return STAGES.length;
    }

    private int stageIndexForLevel(int level) {
        return Math.floorMod(Math.max(1, level) - 1, STAGES.length);
    }
}
