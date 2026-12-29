
package Day06;

import java.io.*;
import java.util.*;

public class ObscureAirfield2 {

    private static final int TARGET = 2026;

    private static final int[] REFERENCE_IDS = { 1, 2, 3 };

    private static final int[][] REFERENCE_COORDS = {
            { 47, 30 },
            { 29, 59 },
            { 56, 35 }
    };

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
                new FileReader("Day6/input.txt"));

        List<int[]> edges = new ArrayList<>();
        int maxId = 0;

        String line;

        while ((line = br.readLine()) != null) {
            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split("-");

            int node = Integer.parseInt(parts[0]);
            maxId = Math.max(maxId, node);

            for (String neighbor : parts[1].split(",")) {
                int adj = Integer.parseInt(neighbor);

                maxId = Math.max(maxId, adj);
                edges.add(new int[] { node, adj });
            }
        }

        br.close();

        List<Set<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= maxId; i++) {
            adj.add(new HashSet<>());
        }

        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int[][] distances = new int[3][];

        for (int i = 0; i < 3; i++) {
            distances[i] = bfs(REFERENCE_IDS[i], adj, maxId);
        }

        int d1 = distances[0][TARGET];
        int d2 = distances[1][TARGET];
        int d3 = distances[2][TARGET];

        if (d1 == -1 || d2 == -1 || d3 == -1) {
            throw new IllegalStateException("Graph is disconnected");
        }

        int minX = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxY = Integer.MIN_VALUE;

        for (int[] coord : REFERENCE_COORDS) {
            minX = Math.min(minX, coord[0]);
            maxX = Math.max(maxX, coord[0]);
            minY = Math.min(minY, coord[1]);
            maxY = Math.max(maxY, coord[1]);
        }

        int side = (int) Math.sqrt(maxId);

        for (int x = minX - side; x <= maxX + side; x++) {
            for (int y = minY - side; y <= maxY + side; y++) {

                if (Math.abs(x - 47) + Math.abs(y - 30) != d1) {
                    continue;
                }

                if (Math.abs(x - 29) + Math.abs(y - 59) != d2) {
                    continue;
                }

                if (Math.abs(x - 56) + Math.abs(y - 35) != d3) {
                    continue;
                }

                System.out.println("Coordinates: (" + x + ", " + y + ")");
            }
        }
    }

    private static int[] bfs(int start, List<Set<Integer>> adj, int maxId) {
        int[] dist = new int[maxId + 1];
        Arrays.fill(dist, -1);

        Queue<Integer> queue = new LinkedList<>();
        queue.add(start);
        dist[start] = 0;

        while (!queue.isEmpty()) {
            int node = queue.poll();

            for (int neighbor : adj.get(node)) {
                if (dist[neighbor] == -1) {
                    dist[neighbor] = dist[node] + 1;
                    queue.add(neighbor);
                }
            }
        }

        return dist;
    }
}
