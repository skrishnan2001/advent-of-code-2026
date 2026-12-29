package Day10;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class IcyExpanse {

    private static int minCost(
        int[][] dist,
        int robot,
        boolean[] visited,
        int currentCost,
        int minCost
    ) {
        int n = dist.length;

        if (currentCost >= minCost) {
            return minCost;
        }

        if (robot == n) {
            return currentCost;
        }

        for (int shelter = 0; shelter < n; shelter++) {
            if (visited[shelter] || dist[robot][shelter] == -1) {
                continue;
            }

            visited[shelter] = true;

            minCost = minCost(
                dist,
                robot + 1,
                visited,
                currentCost + dist[robot][shelter],
                minCost
            );

            visited[shelter] = false;
        }

        return minCost;
    }

    private static int[][] bfs(char[][] grid, int sr, int sc) {
        int rows = grid.length;
        int cols = grid[0].length;

        int[][] dist = new int[rows][cols];

        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }

        Queue<int[]> queue = new LinkedList<>();

        queue.add(new int[]{sr, sc});
        dist[sr][sc] = 0;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();

            int r = curr[0];
            int c = curr[1];

            for (int d = 0; d < 4; d++) {
                int nr = r + dr[d];
                int nc = c + dc[d];

                if (nr < 0 || nr >= rows ||
                    nc < 0 || nc >= cols) {
                    continue;
                }

                if (grid[nr][nc] == '#' || dist[nr][nc] != -1) {
                    continue;
                }

                dist[nr][nc] = dist[r][c] + 1;
                queue.add(new int[]{nr, nc});
            }
        }

        return dist;
    }

    private static int solve(String region) {
        String[] lines = region.strip().split("\\R");

        int rows = lines.length;
        int cols = lines[0].length();

        char[][] grid = new char[rows][cols];

        List<int[]> robots = new ArrayList<>();
        List<int[]> shelters = new ArrayList<>();

        for (int r = 0; r < rows; r++) {
            grid[r] = lines[r].toCharArray();

            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '@') {
                    robots.add(new int[]{r, c});
                } else if (grid[r][c] == 'S') {
                    shelters.add(new int[]{r, c});
                }
            }
        }

        int n = robots.size();

        if (n != shelters.size()) {
            throw new IllegalArgumentException(
                "Robots and shelters count mismatch"
            );
        }

        int[][] distances = new int[n][n];

        for (int i = 0; i < n; i++) {
            int[] robot = robots.get(i);

            int[][] bfsDist = bfs(grid, robot[0], robot[1]);

            for (int j = 0; j < n; j++) {
                int[] shelter = shelters.get(j);

                distances[i][j] =
                    bfsDist[shelter[0]][shelter[1]];
            }
        }

        return minCost(
            distances,
            0,
            new boolean[n],
            0,
            Integer.MAX_VALUE
        );
    }

    public static void main(String[] args) throws IOException {
        String input = Files.readString(
            Path.of("Day10/input.txt")
        );

        String[] regions = input.strip().split("\\R\\s*\\R");

        long answer = 1;

        for (int i = 0; i < regions.length; i++) {
            int result = solve(regions[i]);

            System.out.println(
                "Region " + (i + 1) + ": " + result
            );

            answer *= result;
        }

        System.out.println("Answer: " + answer);
    }
}
