
package Day10;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class IcyExpense2 {

    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, -1, 1};
    private static final int INF = Integer.MAX_VALUE / 4;

    static class Node {
        String key;
        int distance;
        int priority;

        Node(String key, int distance, int priority) {
            this.key = key;
            this.distance = distance;
            this.priority = priority;
        }
    }

    static class Solver {
        char[][] grid;
        int rows, cols, cells, n;

        int[][] next;
        int[][] shelterDistances;
        boolean[] isShelter;

        Solver(char[][] grid, int[] robots) {
            this.grid = grid;
            rows = grid.length;
            cols = grid[0].length;
            cells = rows * cols;
            n = robots.length;

            buildTransitions();
            buildShelterDistances();
        }

        private void buildTransitions() {
            next = new int[cells][4];

            for (int pos = 0; pos < cells; pos++) {
                Arrays.fill(next[pos], -1);

                int r = pos / cols;
                int c = pos % cols;

                if (grid[r][c] == '#') {
                    continue;
                }

                for (int d = 0; d < 4; d++) {
                    int nr = r + DR[d];
                    int nc = c + DC[d];

                    if (nr >= 0 && nr < rows &&
                        nc >= 0 && nc < cols &&
                        grid[nr][nc] != '#') {

                        next[pos][d] = nr * cols + nc;
                    }
                }
            }
        }

        private void buildShelterDistances() {
            List<Integer> shelters = new ArrayList<>();

            isShelter = new boolean[cells];

            for (int r = 0; r < rows; r++) {
                for (int c = 0; c < cols; c++) {
                    if (grid[r][c] == 'S') {
                        int pos = r * cols + c;
                        shelters.add(pos);
                        isShelter[pos] = true;
                    }
                }
            }

            shelterDistances = new int[n][cells];

            for (int s = 0; s < n; s++) {
                Arrays.fill(shelterDistances[s], INF);

                int start = shelters.get(s);

                int[] queue = new int[cells];
                int head = 0, tail = 0;

                queue[tail++] = start;
                shelterDistances[s][start] = 0;

                while (head < tail) {
                    int pos = queue[head++];

                    for (int d = 0; d < 4; d++) {
                        int neighbor = next[pos][d];

                        if (neighbor == -1 ||
                            shelterDistances[s][neighbor] != INF) {
                            continue;
                        }

                        shelterDistances[s][neighbor] =
                            shelterDistances[s][pos] + 1;

                        queue[tail++] = neighbor;
                    }
                }
            }
        }

        private String encode(int[] positions) {
            Arrays.sort(positions);

            char[] chars = new char[n];

            for (int i = 0; i < n; i++) {
                chars[i] = (char) positions[i];
            }

            return new String(chars);
        }

        private int[] decode(String key) {
            int[] positions = new int[n];

            for (int i = 0; i < n; i++) {
                positions[i] = key.charAt(i);
            }

            return positions;
        }

        private String move(
            int[] positions,
            int direction,
            int[] occupant
        ) {
            Arrays.fill(occupant, -1);

            for (int i = 0; i < n; i++) {
                occupant[positions[i]] = i;
            }

            boolean[] canMove = new boolean[n];

            for (int i = 0; i < n; i++) {
                canMove[i] = next[positions[i]][direction] != -1;
            }

            boolean changed;

            do {
                changed = false;

                for (int i = 0; i < n; i++) {
                    if (!canMove[i]) {
                        continue;
                    }

                    int destination =
                        next[positions[i]][direction];

                    int other = occupant[destination];

                    if (other != -1 && !canMove[other]) {
                        canMove[i] = false;
                        changed = true;
                    }
                }

            } while (changed);

            int[] result = new int[n];

            for (int i = 0; i < n; i++) {
                result[i] = canMove[i]
                    ? next[positions[i]][direction]
                    : positions[i];
            }

            return encode(result);
        }

        private boolean isGoal(int[] positions) {
            for (int pos : positions) {
                if (!isShelter[pos]) {
                    return false;
                }
            }

            return true;
        }

        private boolean canMatch(
            int robot,
            int[] positions,
            int threshold,
            int[] matched,
            boolean[] seen
        ) {
            for (int s = 0; s < n; s++) {
                int distance =
                    shelterDistances[s][positions[robot]];

                if (distance > threshold || seen[s]) {
                    continue;
                }

                seen[s] = true;

                if (matched[s] == -1 ||
                    canMatch(
                        matched[s],
                        positions,
                        threshold,
                        matched,
                        seen
                    )) {

                    matched[s] = robot;
                    return true;
                }
            }

            return false;
        }

        private boolean hasPerfectMatching(
            int[] positions,
            int threshold
        ) {
            int[] matched = new int[n];
            Arrays.fill(matched, -1);

            for (int robot = 0; robot < n; robot++) {
                boolean[] seen = new boolean[n];

                if (!canMatch(
                    robot,
                    positions,
                    threshold,
                    matched,
                    seen
                )) {
                    return false;
                }
            }

            return true;
        }

        private int heuristic(int[] positions) {
            int high = 0;

            for (int robot = 0; robot < n; robot++) {
                int minDistance = INF;

                for (int s = 0; s < n; s++) {
                    minDistance = Math.min(
                        minDistance,
                        shelterDistances[s][positions[robot]]
                    );
                }

                if (minDistance == INF) {
                    return INF;
                }

                high = Math.max(high, minDistance);
            }

            if (!hasPerfectMatching(positions, high)) {
                return INF;
            }

            int low = 0;

            while (low < high) {
                int mid = low + (high - low) / 2;

                if (hasPerfectMatching(positions, mid)) {
                    high = mid;
                } else {
                    low = mid + 1;
                }
            }

            return low;
        }

        int solve(int[] robots) {
            String initial = encode(robots);

            int initialHeuristic = heuristic(decode(initial));

            if (initialHeuristic == INF) {
                return -1;
            }

            PriorityQueue<Node> queue = new PriorityQueue<>(
                Comparator.comparingInt((Node x) -> x.priority)
                    .thenComparing((a, b) ->
                        Integer.compare(b.distance, a.distance))
            );

            Map<String, Integer> bestDistance = new HashMap<>();

            queue.offer(new Node(
                initial,
                0,
                initialHeuristic
            ));

            bestDistance.put(initial, 0);

            int[] occupant = new int[cells];

            while (!queue.isEmpty()) {
                Node curr = queue.poll();

                Integer best = bestDistance.get(curr.key);

                if (best == null || best != curr.distance) {
                    continue;
                }

                int[] positions = decode(curr.key);

                if (isGoal(positions)) {
                    return curr.distance;
                }

                for (int d = 0; d < 4; d++) {
                    String nextKey = move(
                        positions,
                        d,
                        occupant
                    );

                    int nextDistance = curr.distance + 1;

                    Integer previous =
                        bestDistance.get(nextKey);

                    if (previous != null &&
                        previous <= nextDistance) {
                        continue;
                    }

                    int[] nextPositions = decode(nextKey);

                    int h = heuristic(nextPositions);

                    if (h == INF) {
                        continue;
                    }

                    bestDistance.put(nextKey, nextDistance);

                    queue.offer(new Node(
                        nextKey,
                        nextDistance,
                        nextDistance + h
                    ));
                }
            }

            return -1;
        }
    }

    private static int solveRegion(String region) {
        String[] lines = region.strip().split("\\R");

        int rows = lines.length;
        int cols = lines[0].length();

        char[][] grid = new char[rows][cols];

        List<Integer> robots = new ArrayList<>();
        int shelters = 0;

        for (int r = 0; r < rows; r++) {
            grid[r] = lines[r].toCharArray();

            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '@') {
                    robots.add(r * cols + c);
                } else if (grid[r][c] == 'S') {
                    shelters++;
                }
            }
        }

        if (robots.size() != shelters) {
            throw new IllegalArgumentException(
                "Robots and shelters count mismatch"
            );
        }

        int[] positions = robots.stream()
            .mapToInt(Integer::intValue)
            .toArray();

        return new Solver(grid, positions).solve(positions);
    }

    public static void main(String[] args) throws IOException {
        String input = Files.readString(
            Path.of("Day10/input.txt")
        );

        String[] regions = input.strip().split("\\R\\s*\\R");

        long answer = 1;

        for (int i = 0; i < regions.length; i++) {
            long start = System.currentTimeMillis();

            int result = solveRegion(regions[i]);

            System.out.println(
                "Region " + (i + 1) + ": " + result +
                " (" + (System.currentTimeMillis() - start) +
                " ms)"
            );

            if (result == -1) {
                throw new IllegalStateException(
                    "No solution for region " + (i + 1)
                );
            }

            answer *= result;
        }

        System.out.println("Answer: " + answer);
    }
}
