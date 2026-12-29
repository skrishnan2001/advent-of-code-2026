package Day01;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class LeastKFrequent {

    public static void main(String[] args) throws IOException {
        String content = Files.readString(Path.of("input.txt"));

        int[] nums = Arrays.stream(content.trim().split("\\s+"))
                .mapToInt(Integer::parseInt)
                .toArray();

        Map<Integer, Integer> freq = new HashMap<>();

        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a, b) -> Integer.compare(freq.get(b), freq.get(a))
        );

        for (int num : freq.keySet()) {
            pq.offer(num);

            if (pq.size() > 3) {
                pq.poll();
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!pq.isEmpty()) {
            result.add(pq.poll());
        }

        Collections.reverse(result);

        System.out.println("Top 3 least frequent elements:");

        long product = 1;

        for (int num : result) {
            product *= num;
            System.out.println(num + " -> " + freq.get(num) + " occurrences");
        }

        System.out.println(product);
    }
}
