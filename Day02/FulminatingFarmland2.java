
package Day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FulminatingFarmland2 {

    public static final String pattern = "roygbv";

    public static void main(String args[]) throws IOException {
        String program = Files.readString(Path.of("Day2/input.txt")).trim();

        int m = pattern.length();
        int[] count = new int[m];

        for (char c : program.toCharArray()) {
            count[pattern.indexOf(c)]++;
        }

        String order = "rvbgyo";

        int distance = 0;
        int i = 0;

        for (char target : order.toCharArray()) {
            int idx = pattern.indexOf(target);

            while (count[idx] > 0) {
                i++;

                while (pattern.charAt(i % m) != target) {
                    i++;
                }

                count[idx]--;
            }
        }

        distance = i;

        System.out.println("Distance = " + distance);
    }
}
