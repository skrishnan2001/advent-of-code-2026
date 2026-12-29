package Day03;

import java.io.*;
import java.util.*;

public class FoggyForest2 {

    static class Point {
        int r, c;

        Point(int r, int c) {
            this.r = r;
            this.c = c;
        }
    }

    public static long countSquares(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        List<Point> trees = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '#') {
                    trees.add(new Point(r, c));
                }
            }
        }

        long count = 0;
        int n = trees.size();

        for (int i = 0; i < n; i++) {
            Point a = trees.get(i);

            for (int j = i + 1; j < n; j++) {
                Point c = trees.get(j);

                int dr = c.r - a.r;
                int dc = c.c - a.c;

                int r1 = a.r + c.r + dc;
                int c1 = a.c + c.c - dr;

                int r2 = a.r + c.r - dc;
                int c2 = a.c + c.c + dr;

                if (r1 % 2 != 0 || c1 % 2 != 0 ||
                    r2 % 2 != 0 || c2 % 2 != 0) {
                    continue;
                }

                r1 /= 2;
                c1 /= 2;
                r2 /= 2;
                c2 /= 2;

                if (r1 >= 0 && r1 < rows &&
                    c1 >= 0 && c1 < cols &&
                    r2 >= 0 && r2 < rows &&
                    c2 >= 0 && c2 < cols &&
                    grid[r1][c1] == '#' &&
                    grid[r2][c2] == '#') {
                    count++;
                }
            }
        }

        return count / 2;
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
