package Day03;

import java.io.*;
import java.util.*;

public class FoggyForest {

    public static long countSquares(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        long count = 0;

        for (int r1 = 0; r1 < rows; r1++) {
            for (int r2 = r1 + 1; r2 < rows; r2++) {
                int side = r2 - r1;

                for (int c1 = 0; c1 + side < cols; c1++) {
                    int c2 = c1 + side;

                    if (grid[r1][c1] == '#' &&
                        grid[r1][c2] == '#' &&
                        grid[r2][c1] == '#' &&
                        grid[r2][c2] == '#') {
                        count++;
                    }
                }
            }
        }

        return count;
    }

    public static void main(String[] args) throws IOException {
        List<char[]> lines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("Day3/input.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {
                if (!line.isEmpty()) {
                    lines.add(line.toCharArray());
                }
            }
        }

        char[][] grid = lines.toArray(new char[0][]);

        System.out.println(countSquares(grid));
    }
}
