package Day07;

import java.io.*;
import java.util.*;

public class LavaFlows {

    static class Point {
        long x, y;

        Point(long x, long y) {
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args) throws IOException {

        List<String> instructions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new FileReader("Day7/input.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {
                if (!line.isBlank()) {
                    instructions.add(line.trim());
                }
            }
        }

        Map<String, Point> locations = new HashMap<>();

        while (true) {

            int previousSize = locations.size();

            for (String instruction : instructions) {

                String[] parts = instruction.split(" ");
                String name = parts[0];

                if (locations.containsKey(name)) {
                    continue;
                }

                if (parts[2].equals("at")) {

                    String[] coordinates = parts[3].split(",");

                    long x = Long.parseLong(coordinates[0]);
                    long y = Long.parseLong(coordinates[1]);

                    locations.put(name, new Point(x, y));

                } else if (parts[2].equals("between")) {

                    String first = parts[3];
                    String second = parts[5];

                    if (locations.containsKey(first)
                            && locations.containsKey(second)) {

                        Point p1 = locations.get(first);
                        Point p2 = locations.get(second);

                        long x = (p1.x + p2.x) / 2;
                        long y = (p1.y + p2.y) / 2;

                        locations.put(name, new Point(x, y));
                    }

                } else {

                    String[] offset = parts[2].split(",");

                    String reference = parts[4];

                    if (locations.containsKey(reference)) {

                        Point p = locations.get(reference);

                        long dx = Long.parseLong(offset[0]);
                        long dy = Long.parseLong(offset[1]);

                        locations.put(name,
                                new Point(p.x + dx, p.y + dy));
                    }
                }
            }

            // No new locations resolved in this iteration.
            if (locations.size() == previousSize) {
                break;
            }

            // SHOVEL is resolved; no need to process unrelated instructions.
            if (locations.containsKey("SHOVEL")) {
                break;
            }
        }

        Point shovel = locations.get("SHOVEL");

        if (shovel == null) {
            System.out.println("SHOVEL could not be resolved");
        } else {
            System.out.println(shovel.x + "," + shovel.y);
        }
    }
}
