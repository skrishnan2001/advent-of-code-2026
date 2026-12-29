package Day09;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class PeacefulParlour {

    static final char[] SHAPES = {'|', '-', 'F', '7', 'L', 'J'};
    static final int[] COSTS = {2, 3, 5, 7, 11, 13};

    static final int[] DR = {-1, 0, 1, 0};
    static final int[] DC = {0, 1, 0, -1};

    static boolean connects(char ch, int dir) {
        switch (ch) {
            case '|': return dir == 0 || dir == 2;
            case '-': return dir == 1 || dir == 3;
            case 'F': return dir == 1 || dir == 2;
            case '7': return dir == 2 || dir == 3;
            case 'L': return dir == 0 || dir == 1;
            case 'J': return dir == 0 || dir == 3;
        }
        return false;
    }

    static boolean isValid(
        int r, int c, char shape,
        char[][] board, boolean[][][] possible
    ) {

        int rows = board.length;
        int cols = board[0].length;

        for (int d = 0; d < 4; d++) {

            int nr = r + DR[d];
            int nc = c + DC[d];

            boolean currentConnects = connects(shape, d);

            if (nr < 0 || nr >= rows || nc < 0 || nc >= cols) {
                if (currentConnects) return false;
                continue;
            }

            if (board[nr][nc] == '#') {
                if (currentConnects) return false;
                continue;
            }

            boolean found = false;

            for (int k = 0; k < 6; k++) {

                if (!possible[nr][nc][k]) continue;

                char neighbor = SHAPES[k];

                // Opposite direction is (d + 2) % 4
                boolean neighborConnects =
                    connects(neighbor, (d + 2) % 4);

                if (currentConnects == neighborConnects) {
                    found = true;
                    break;
                }
            }

            if (!found) return false;
        }

        return true;
    }

    public static void main(String[] args) throws IOException {

        List<String> lines = Files.readAllLines(
            Path.of(args.length > 0 ? args[0] : "Day9/input.txt")
        );

        List<String> input = new ArrayList<>();

        for (String line : lines) {
            if (!line.isBlank()) {
                input.add(line.trim());
            }
        }

        int rows = input.size();
        int cols = input.get(0).length();

        char[][] board = new char[rows][cols];
        boolean[][][] possible = new boolean[rows][cols][6];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                char ch = input.get(r).charAt(c);
                board[r][c] = ch;

                if (ch == '#') continue;

                for (int k = 0; k < 6; k++) {
                    possible[r][c][k] =
                        ch == '.' || ch == SHAPES[k];
                }
            }
        }

        boolean changed = true;

        while (changed) {

            changed = false;

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {

                    if (board[r][c] == '#') continue;

                    for (int k = 0; k < 6; k++) {

                        if (!possible[r][c][k]) continue;

                        if (!isValid(r, c, SHAPES[k],
                                     board, possible)) {

                            possible[r][c][k] = false;
                            changed = true;
                        }
                    }
                }
            }
        }

        long total = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {

                if (board[r][c] == '#') continue;

                int count = 0;
                int selected = -1;

                for (int k = 0; k < 6; k++) {
                    if (possible[r][c][k]) {
                        count++;
                        selected = k;
                    }
                }

                if (count == 1) {
                    board[r][c] = SHAPES[selected];

                    long factor = 1L + r + 1000L * c;
                    total += COSTS[selected] * factor;
                }
            }
        }

        for (char[] row : board) {
            System.out.println(new String(row));
        }

        System.out.println("Total: " + total);
    }
}
