
package Day06;

import java.io.*;
import java.util.*;

public class ObscureAirfield {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("Day6/input.txt"));

        Map<Integer, Set<Integer>> adj = new HashMap<>();

        String line;

        while ((line = br.readLine()) != null) {
            if (line.isBlank()) {
                continue;
            }

            String[] parts = line.split("-");

            int node = Integer.parseInt(parts[0]);
            adj.putIfAbsent(node, new HashSet<>());

            for (String neighbor : parts[1].split(",")) {
                int next = Integer.parseInt(neighbor);

                adj.putIfAbsent(next, new HashSet<>());

                adj.get(node).add(next);
                adj.get(next).add(node);
            }
        }

        br.close();

        int answer = -1;
        int minMaxDistance = Integer.MAX_VALUE;
        // int totalNodes = adj.size();

        for (int start : adj.keySet()) {
            Map<Integer, Integer> dist = new HashMap<>();

            Queue<Integer> queue = new LinkedList<>();
            queue.add(start);
            dist.put(start, 0);

            int maxDistance = 0;

            while (!queue.isEmpty()) {
                int node = queue.poll();

                for (int neighbor : adj.get(node)) {
                    if (!dist.containsKey(neighbor)) {
                        dist.put(neighbor, dist.get(node) + 1);
                        maxDistance = Math.max(maxDistance, dist.get(neighbor));
                        queue.add(neighbor);
                    }
                }
            }

            // if (dist.size() != totalNodes) {
            //     continue;
            // }

            if (maxDistance < minMaxDistance) {
                minMaxDistance = maxDistance;
                answer = start;
            }
        }

        System.out.println(answer);
    }
}
