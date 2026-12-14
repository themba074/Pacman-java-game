import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Queue;
import java.util.Set;
import org.junit.jupiter.api.Test;

class MazeMapTest {
    @Test
    void exposesExpectedDimensionsAndKeyTiles() {
        MazeMap map = new MazeMap();

        assertEquals(21, MazeMap.ROW_COUNT);
        assertEquals(19, MazeMap.COLUMN_COUNT);
        assertEquals(32, MazeMap.TILE_SIZE);
        assertEquals(608, MazeMap.BOARD_WIDTH);
        assertEquals(672, MazeMap.BOARD_HEIGHT);
        assertEquals('P', map.tileAt(15, 9));
        assertEquals('X', map.tileAt(16, 9));
        assertEquals('Q', map.tileAt(3, 1));
    }

    @Test
    void selectsAndCyclesThreeStagesByLevel() {
        MazeMap map = new MazeMap();

        assertEquals(3, map.stageCount());
        assertEquals(1, map.stageNumberForLevel(1));
        assertEquals(2, map.stageNumberForLevel(2));
        assertEquals(3, map.stageNumberForLevel(3));
        assertEquals(1, map.stageNumberForLevel(4));
        assertEquals(3, map.stageNumberForLevel(6));
        assertEquals(1, map.stageNumberForLevel(0));
    }

    @Test
    void everyStageHasRequiredEntitiesTunnelsAndReachablePaths() {
        MazeMap map = new MazeMap();

        for (int stage = 1; stage <= map.stageCount(); stage += 1) {
            assertStageStructure(map, stage);
            assertAllOpenTilesReachable(map, stage);
        }
    }

    private void assertStageStructure(MazeMap map, int level) {
        int pacmanCount = 0;
        int ghostCount = 0;
        int powerPelletCount = 0;
        int regularPelletCount = 0;
        for (int row = 0; row < MazeMap.ROW_COUNT; row += 1) {
            for (int column = 0; column < MazeMap.COLUMN_COUNT; column += 1) {
                char tile = map.tileAt(level, row, column);
                if (tile == 'P') pacmanCount += 1;
                if (tile == 'b' || tile == 'o' || tile == 'p' || tile == 'r') ghostCount += 1;
                if (tile == 'Q') powerPelletCount += 1;
                if (tile == ' ') regularPelletCount += 1;
                if (row == 0 || row == MazeMap.ROW_COUNT - 1) {
                    assertEquals('X', tile, "top and bottom borders must be walls");
                }
            }
        }

        assertEquals('O', map.tileAt(level, MazeMap.TUNNEL_ROW, 0));
        assertEquals('O', map.tileAt(level, MazeMap.TUNNEL_ROW, MazeMap.COLUMN_COUNT - 1));
        assertEquals(1, pacmanCount);
        assertEquals(4, ghostCount);
        assertEquals(4, powerPelletCount);
        assertTrue(regularPelletCount >= 170, "both cherry thresholds must remain reachable");
    }

    private void assertAllOpenTilesReachable(MazeMap map, int level) {
        Queue<int[]> positions = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        int openTileCount = 0;

        for (int row = 0; row < MazeMap.ROW_COUNT; row += 1) {
            for (int column = 0; column < MazeMap.COLUMN_COUNT; column += 1) {
                char tile = map.tileAt(level, row, column);
                if (isTraversable(tile, row)) {
                    openTileCount += 1;
                }
                if (tile == 'P') {
                    positions.add(new int[] {row, column});
                    visited.add(key(row, column));
                }
            }
        }

        int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        while (!positions.isEmpty()) {
            int[] position = positions.remove();
            for (int[] direction : directions) {
                int row = position[0] + direction[0];
                int column = position[1] + direction[1];
                if (row == MazeMap.TUNNEL_ROW && column < 0) column = MazeMap.COLUMN_COUNT - 1;
                if (row == MazeMap.TUNNEL_ROW && column >= MazeMap.COLUMN_COUNT) column = 0;
                if (row < 0 || row >= MazeMap.ROW_COUNT ||
                        column < 0 || column >= MazeMap.COLUMN_COUNT ||
                        !isTraversable(map.tileAt(level, row, column), row)) {
                    continue;
                }
                if (visited.add(key(row, column))) {
                    positions.add(new int[] {row, column});
                }
            }
        }

        assertEquals(openTileCount, visited.size(), "all traversable stage tiles must connect");
    }

    private String key(int row, int column) {
        return row + "," + column;
    }

    private boolean isTraversable(char tile, int row) {
        return tile != 'X' && (tile != 'O' || row == MazeMap.TUNNEL_ROW);
    }
}
